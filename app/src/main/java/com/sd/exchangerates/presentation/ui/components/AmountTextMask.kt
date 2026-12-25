package com.sd.exchangerates.presentation.ui.components

import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldBuffer

class AmountOutputTransformation : OutputTransformation {
    override fun TextFieldBuffer.transformOutput() {
        val digits = asCharSequence().filter { it.isDigit() }
        if (digits.isEmpty()) return

        val formatted = buildString {
            digits.reversed().forEachIndexed { index, char ->
                if (index > 0 && index % 3 == 0) append(' ')
                append(char)
            }
        }.reversed()

        replace(0, length, formatted)
    }
}

class AmountInputTransformation : InputTransformation {
    override fun TextFieldBuffer.transformInput() {
        val filtered = asCharSequence().filter { it.isDigit() }.take(12)
        if (filtered != asCharSequence()) {
            replace(0, length, filtered)
        }
    }
}