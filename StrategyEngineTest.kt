package com.botvelas.app

import org.junit.Assert.assertTrue
import org.junit.Test

class StrategyEngineTest {
    @Test fun insufficientCandlesDoNotSignal() {
        val candles = (0 until 20).map {
            Candle(1.0, 1.1, 0.9, 1.0 + it * 0.001, it * 60_000L)
        }
        assertTrue(StrategyEngine.evaluate(candles) == null)
    }
}
