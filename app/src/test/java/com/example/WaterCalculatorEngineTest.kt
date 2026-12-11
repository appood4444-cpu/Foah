package com.example

import com.example.calculator.WaterCalculatorEngine
import org.junit.Assert.assertEquals
import org.junit.Test

class WaterCalculatorEngineTest {

    @Test
    fun emptyInputs_showDefaultOutputs() {
        val state = WaterCalculatorEngine.calculate("", "", "", "")
        assertEquals("0.00", state.consumedQuantityText)
        assertEquals("", state.averageConsumptionText)
        assertEquals("", state.accumulationQuantityText)
        assertEquals("0.00", state.adjustedPreviousText)
    }

    @Test
    fun promptExample_producesExactExpectedResults() {
        val state = WaterCalculatorEngine.calculate(
            currentReadingInput = "1500",
            previousReadingInput = "1000",
            cyclesCountInput = "5",
            cycleLimitInput = "60",
        )
        assertEquals("500.00", state.consumedQuantityText)
        assertEquals("100.00", state.averageConsumptionText)
        assertEquals("200.00", state.accumulationQuantityText)
        assertEquals("1,440.00", state.adjustedPreviousText)
    }

    @Test
    fun zeroCycles_leavesAverageAndAccumulationBlank() {
        val state = WaterCalculatorEngine.calculate(
            currentReadingInput = "1500",
            previousReadingInput = "1000",
            cyclesCountInput = "0",
            cycleLimitInput = "60",
        )
        assertEquals("500.00", state.consumedQuantityText)
        assertEquals("", state.averageConsumptionText)
        assertEquals("", state.accumulationQuantityText)
        assertEquals("1,440.00", state.adjustedPreviousText)
    }

    @Test
    fun averageLessOrEqualLimit_producesZeroAccumulation() {
        val state = WaterCalculatorEngine.calculate(
            currentReadingInput = "1300",
            previousReadingInput = "1000",
            cyclesCountInput = "5",
            cycleLimitInput = "60",
        )
        assertEquals("300.00", state.consumedQuantityText)
        assertEquals("60.00", state.averageConsumptionText)
        assertEquals("0.00", state.accumulationQuantityText)
        assertEquals("1,240.00", state.adjustedPreviousText)
    }

    @Test
    fun sanitizeInput_rejectsNegativesAndNormalizesArabicDigits() {
        assertEquals("123.45", WaterCalculatorEngine.sanitizeDecimalInput("-123.4.5abc"))
        assertEquals("1500.5", WaterCalculatorEngine.sanitizeDecimalInput("١٥٠٠٫٥"))
        assertEquals("0.", WaterCalculatorEngine.sanitizeDecimalInput("."))
    }
}
