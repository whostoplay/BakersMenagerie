package com.menagerie.bakers.model.americas

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources._10_strawberries
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration


val everythingSeasoning = listOf<Recipe>(
    Recipe(
        title = "Everything Seasoning",
        description = "5 Spice Bagel Blend.",
        prepTime = Duration.parse("5m"),
        cookTime = Duration.ZERO,
        servings = "Makes Enough for 8 Bagels",
        ingredients = mapOf(
            "poppy" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Poppy Seeds"),
            "sesame" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Sesame Seeds"),
            "onion" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Onion Powder"),
            "garlic" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Garlic Powder"),
            "salt" to Ingredient(DataWithUnit(0.5, Unit.TABLESPOON), "Coarse Salt"),
        ),
        instructions = listOf(
            "Mix to Combine."
        ),
        tags = mapOf(
            "American" to TagType.CUISINE,
            "Vegan" to TagType.PROTEIN,
            "Ingredient" to TagType.COURSE,
            "Blended" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
        ),
        image = Res.drawable._10_strawberries,
        ttt = TTT.TESTED
    )
)
