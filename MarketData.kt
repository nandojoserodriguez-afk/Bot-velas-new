package com.botvelas.app

data class Candle(
    val open: Double,
    val high: Double,
    val low: Double,
    val close: Double,
    val closeTimeMillis: Long
)

enum class Direction { CALL, PUT }

data class Signal(
    val direction: Direction,
    val candleCloseTimeMillis: Long,
    val close: Double,
    val sma10: Double,
    val rsi14: Double
)
