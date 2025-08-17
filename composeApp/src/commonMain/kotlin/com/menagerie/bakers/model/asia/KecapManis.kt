package com.menagerie.bakers.model.asia

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.kecap_manis
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val kecapManis = Recipe(
    title = "Kecap Manis",
    description = "A Sweet, Sticky, Dark Soy Soy Sauce, used often in SEA cooking.",
    prepTime = Duration.parse("5h"),
    cookTime = Duration.parse("15m"),
    ingredients = mapOf(
        "soy sauce" to Ingredient(DataWithUnit(1.0, Unit.CUP), "Soy Sauce"),
        "coconut sugar" to Ingredient(DataWithUnit(1.25, Unit.CUP), "Coconut Sugar"),
        "molasses" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Molasses"),
        "garlic" to Ingredient(6.0, "Garlic Cloves"),
        "ginger" to Ingredient(2.0, "Inch Piece Fresh Ginger"),
        "anise" to Ingredient(2.0, "Whole Star Anise"),
        "cloves" to Ingredient(2.0, "Whole Cloves"),
    ),
    instructions = listOf(
        "Place all ingredients in a small saucepan and bring to a boil. Reduce the heat to medium-low and simmer uncovered, stirring frequently, until the Sugar is dissolved and Sauce begins to thicken, 10-15 minutes.",
        "Turn off the heat, cover and let cool completely with the spices, garlic and ginger still in it so they can continue to release their flavors.  Once cool, strain into an airtight jar and store in the fridge.  It will keep for several weeks.",
    ),
    tags = mapOf(
        "SEA" to TagType.CUISINE,
        "Savory" to TagType.FLAVOUR,
        "Sweet" to TagType.FLAVOUR,
        "Vegan" to TagType.PROTEIN,
        "Simmered" to TagType.TECHNIQUE,
        "Reduced" to TagType.TECHNIQUE,
        "Garlic" to TagType.FLAVOUR,
        "Ginger" to TagType.FLAVOUR,
        "Sauce" to TagType.TECHNIQUE,
        "Condiment" to TagType.COURSE
    ),
    servings = "About 1 Cup",
    image = Res.drawable.kecap_manis,
    ttt = TTT.TRUE
)
