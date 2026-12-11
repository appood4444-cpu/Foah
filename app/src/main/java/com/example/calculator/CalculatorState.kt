package com.example.calculator

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

data class CalculatorUiState(
    val currentReadingInput: String = "",
    val previousReadingInput: String = "",
    val cyclesCountInput: String = "",
    val cycleLimitInput: String = "",
    val consumedQuantityText: String = "0.00",
    val averageConsumptionText: String = "",
    val accumulationQuantityText: String = "",
    val adjustedPreviousText: String = "0.00",
)

object WaterCalculatorEngine {

    private val numberFormat: DecimalFormat
        get() = DecimalFormat("#,##0.00", DecimalFormatSymbols(Locale.US))

    fun sanitizeDecimalInput(raw: String): String {
        val normalized = buildString {
            var hasDot = false
            for (ch in raw) {
                val mapped = when (ch) {
                    in '٠'..'٩' -> ('0'.code + (ch.code - '٠'.code)).toChar()
                    in '۰'..'۹' -> ('0'.code + (ch.code - '۰'.code)).toChar()
                    '٫', ',' -> '.'
                    else -> ch
                }
                if (mapped in '0'..'9') {
                    append(mapped)
                } else if (mapped == '.' && !hasDot) {
                    if (isEmpty()) append('0')
                    append('.')
                    hasDot = true
                }
            }
        }
        return normalized
    }

    fun calculate(
        currentReadingInput: String,
        previousReadingInput: String,
        cyclesCountInput: String,
        cycleLimitInput: String,
    ): CalculatorUiState {
        val current = parseOrZero(currentReadingInput)
        val previous = parseOrZero(previousReadingInput)
        val cycles = parseOrNull(cyclesCountInput)
        val limit = parseOrZero(cycleLimitInput)

        val consumed = current.subtract(previous)
        val adjustedPrevious = current.subtract(limit)

        val hasValidCycles = cycles != null && cycles.compareTo(BigDecimal.ZERO) > 0

        val averageText: String
        val accumulationText: String

        if (!hasValidCycles) {
            averageText = ""
            accumulationText = ""
        } else {
            val average = consumed.divide(cycles, 10, RoundingMode.HALF_UP)
            averageText = formatValue(average)

            val accumulation = if (average.compareTo(limit) > 0) {
                consumed.subtract(cycles.multiply(limit, MathContext.DECIMAL64))
            } else {
                BigDecimal.ZERO
            }
            accumulationText = formatValue(accumulation)
        }

        return CalculatorUiState(
            currentReadingInput = currentReadingInput,
            previousReadingInput = previousReadingInput,
            cyclesCountInput = cyclesCountInput,
            cycleLimitInput = cycleLimitInput,
            consumedQuantityText = formatValue(consumed),
            averageConsumptionText = averageText,
            accumulationQuantityText = accumulationText,
            adjustedPreviousText = formatValue(adjustedPrevious),
        )
    }

    private fun parseOrNull(text: String): BigDecimal? {
        val trimmed = text.trim()
        if (trimmed.isEmpty() || trimmed == ".") return null
        return trimmed.toBigDecimalOrNull()
    }

    private fun parseOrZero(text: String): BigDecimal {
        return parseOrNull(text) ?: BigDecimal.ZERO
    }

    private fun formatValue(value: BigDecimal): String {
        val scaled = value.setScale(2, RoundingMode.HALF_UP)
        val normalized = if (scaled.compareTo(BigDecimal.ZERO) == 0) BigDecimal.ZERO else scaled
        return numberFormat.format(normalized)
    }
}

class CalculatorViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState: StateFlow<CalculatorUiState> = _uiState.asStateFlow()

    fun onCurrentReadingChanged(raw: String) {
        updateState(current = WaterCalculatorEngine.sanitizeDecimalInput(raw))
    }

    fun onPreviousReadingChanged(raw: String) {
        updateState(previous = WaterCalculatorEngine.sanitizeDecimalInput(raw))
    }

    fun onCyclesCountChanged(raw: String) {
        updateState(cycles = WaterCalculatorEngine.sanitizeDecimalInput(raw))
    }

    fun onCycleLimitChanged(raw: String) {
        updateState(limit = WaterCalculatorEngine.sanitizeDecimalInput(raw))
    }

    private fun updateState(
        current: String? = null,
        previous: String? = null,
        cycles: String? = null,
        limit: String? = null,
    ) {
        _uiState.update { state ->
            WaterCalculatorEngine.calculate(
                currentReadingInput = current ?: state.currentReadingInput,
                previousReadingInput = previous ?: state.previousReadingInput,
                cyclesCountInput = cycles ?: state.cyclesCountInput,
                cycleLimitInput = limit ?: state.cycleLimitInput,
            )
        }
    }
}
