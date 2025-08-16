package com.menagerie.bakers.util


//Scales ingredient amounts in instructions (only works for values in square brackets [2 Tbsp]
fun scaleRecipeServingsInstructions(input: String, value: Float): String {
    val regex = Regex("\\[[+-]?([0-9]*[.])?[0-9]+")
    return regex.replace(input) { matchResult ->
        val number = matchResult.value.removePrefix("[").toFloat()
        "[".plus(removeTrailingZeros(number * value))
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

