package com.menagerie.bakers.model

val tipsTricksAndHelpers = listOf(
    "REMINDER-All Protein Cook Times and Marinade Times refer to their Original Protein (usually Chicken).",
    "REMINDER-When Marinading Tofu or Paneer, be sure not to leave them for too long, or they will fall apart in the marinade. (Overnight Marinades are not recommended).",
    "TIP-Long Term Marinades can be done overnight, but most can also be done the morning of!",
    "REMINDER-Your Settings can be cleared at any time in the menu.",
    "TIP-Making a shopping list? Try clicking the Chef Hat to copy straight to your clipboard instead of highlighting!",
    "TIP-A mesh strainer or colander can help with shaking off access coatings.",
    "TIP-Parsley is a great substitute for Cilantro!",
    "TRICK-Use Tongs to transfer long Pasta straight from the pot to the sauce; the extra pasta water will help the sauce stick!",
)


//TODO : TABLE
//TODO : If anyone feels up to a *really* fun regex challenge, you can totally pull Pair.firsts as your lookup
// and whenever a % 0 version of the first shows up, replace it with a % 0 version of the second (so you're going to combine this with the multiplier regex, essentially)
// Loop through find and replace recipeScale(pair.first), recipeScale(pair.second)

val commonConversions = listOf(
    "3 Tsp" to "1 Tbsp",
)

//Volume only
//TODO : Metric Regex
// uses a lookahead to find digits with the correct suffix (pair.first.removePrefix(regex(recipeScalerFindButDon'tReplace?)), maybe? )
val imperialToMetric = listOf(
    "1 Tsp" to "5 ml",
)

//TODO : Regex for converting F to C and replacing in text, just needs a direction and the formula °C = (°F − 32) × 5/9 or °F = (°C × 9/5) + 32
// uses a lookahead to find numbers in the instructions set with F or C as a suffix, replace with formula output and alternate suffix

//Temperature
//fun fToC() {}

//fun cToF() {}


