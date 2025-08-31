package com.menagerie.bakers.util

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle


//Scales ingredient amounts in instructions (only works for values in square brackets [2 Tbsp]
fun scaleRecipeServingsInstructions(input: String, value: Float): AnnotatedString {
    val regex = Regex("""\[([+-]?([0-9]*[.])?[0-9]+)([^]]*)]""")

    return buildAnnotatedString {
        var currentIndex = 0
        regex.findAll(input).forEach { matchResult ->
            val numberString = matchResult.groups[1]?.value

            val textAfterNumberInBrackets: String
            if (matchResult.groups.size > 3) {
                textAfterNumberInBrackets = matchResult.groups[3]?.value ?: ""
            } else {
                textAfterNumberInBrackets = ""
            }

            if (matchResult.range.first > currentIndex) {
                append(input.substring(currentIndex, matchResult.range.first))
            }

            if (numberString != null) {
                try {
                    val number = numberString.toFloat()
                    val scaledNumberString = removeTrailingZeros(number * value)

                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                        append(scaledNumberString)
                        append(" ")
                        append(textAfterNumberInBrackets.trim())
                    }

                    if (textAfterNumberInBrackets.trim().isNotEmpty() ||
                        (matchResult.range.last + 1 < input.length && input[matchResult.range.last + 1] != ' ' && input[matchResult.range.last + 1] != '.' && input[matchResult.range.last + 1] != ',' )) {
                        val nextCharIndex = matchResult.range.last + 1
                        if (nextCharIndex < input.length && !input[nextCharIndex].isWhitespace() && input[nextCharIndex] != '.' && input[nextCharIndex] != ',') {
                            if (textAfterNumberInBrackets.trim().isNotBlank()) append(" ")
                        } else if (textAfterNumberInBrackets.trim().isBlank() && scaledNumberString.isNotBlank()) {
                            if (nextCharIndex < input.length && !input[nextCharIndex].isWhitespace() && input[nextCharIndex] != '.' && input[nextCharIndex] != ',') {
                                append(" ")
                            }
                        }
                    }
                } catch (e: NumberFormatException) {
                    append(matchResult.value)
                }
            } else {
                append(matchResult.value)
            }
            currentIndex = matchResult.range.last + 1
        }

        if (currentIndex < input.length) {
            append(input.substring(currentIndex))
        }
    }
}


//Scales all numbers in ingredients items (or any string), regardless of format
fun scaleRecipeServings(input: String, value: Float): String {
    val regex = Regex("[+-]?([0-9]*[.])?[0-9]+")
    return regex.replace(input) { matchResult ->
        val number = matchResult.value.toFloat()
        removeTrailingZeros(number * value)
    }
}

//removes trailing zeroes from floats
fun removeTrailingZeros(number: Float): String {
    return if(number.toInt().toFloat() == number)
        number.toInt().toString()
    else
        number.toString()
}

