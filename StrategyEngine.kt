package com.botvelas.app

/**
 * Strategy SMA10 + RSI14 (Wilder), evaluated only on fully closed M1 candles.
 * Input must be chronological and contain only closed candles.
 */
object StrategyEngine {
    fun evaluate(candles: List<Candle>): Signal? {
        if (candles.size < 25) return null
        val i = candles.lastIndex
        val current = candles[i]
        val previous = candles[i - 1]

        val smaCurrent = averageClose(candles, i - 9, i) ?: return null
        val smaPrevious = averageClose(candles, i - 10, i - 1) ?: return null
        val rsi = wilderRsi(candles, 14, i) ?: return null

        val priorBodies = (i - 10 until i).map { kotlin.math.abs(candles[it].close - candles[it].open) }
        val avgBody = priorBodies.average()
        if (avgBody <= 0.0) return null

        val currentBody = kotlin.math.abs(current.close - current.open)
        if (currentBody > 2.0 * avgBody) return null

        val avgSmaDistance = (i - 10 until i).map {
            val sma = averageClose(candles, it - 9, it) ?: return null
            kotlin.math.abs(candles[it].close - sma)
        }.average()
        if (avgSmaDistance <= 0.0) return null
        if (kotlin.math.abs(current.close - smaCurrent) > 1.5 * avgSmaDistance) return null

        if (rsi >= 70.0 || rsi <= 30.0) return null

        val direction = when {
            previous.close <= smaPrevious && current.close > smaCurrent -> Direction.CALL
            previous.close >= smaPrevious && current.close < smaCurrent -> Direction.PUT
            else -> return null
        }
        return Signal(direction, current.closeTimeMillis, current.close, smaCurrent, rsi)
    }

    private fun averageClose(c: List<Candle>, from: Int, to: Int): Double? {
        if (from < 0 || to >= c.size || from > to) return null
        return (from..to).map { c[it].close }.average()
    }

    private fun wilderRsi(c: List<Candle>, period: Int, end: Int): Double? {
        if (end < period) return null
        var gain = 0.0
        var loss = 0.0
        for (k in 1..period) {
            val change = c[k].close - c[k - 1].close
            if (change > 0) gain += change else loss -= change
        }
        var avgGain = gain / period
        var avgLoss = loss / period
        for (k in period + 1..end) {
            val change = c[k].close - c[k - 1].close
            val g = if (change > 0) change else 0.0
            val l = if (change < 0) -change else 0.0
            avgGain = ((avgGain * (period - 1)) + g) / period
            avgLoss = ((avgLoss * (period - 1)) + l) / period
        }
        if (avgLoss == 0.0) return if (avgGain == 0.0) 50.0 else 100.0
        val rs = avgGain / avgLoss
        return 100.0 - (100.0 / (1.0 + rs))
    }
}
