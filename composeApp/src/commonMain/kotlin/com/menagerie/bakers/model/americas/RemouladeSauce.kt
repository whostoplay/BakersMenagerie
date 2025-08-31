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

val remouladeSauce = Recipe(
    title = "Remoulade Sauce",
    description = "Tangy, Chilled Mayo based Sauce, perfect for Seafood,",
    prepTime = Duration.parse("5m"),
    cookTime = Duration.ZERO,
    servings = "Makes about 1 Cup",
    ingredients = mapOf(
        "mayo" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Mayonnaise"),
        "yellow mustard" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Yellow Mustard", "Ground"),
        "milk" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Milk"),
        "grain mustard" to Ingredient(DataWithUnit(1.25, Unit.TABLESPOON), "Grain Mustard"),
        "celery" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Celery", "Diced"),
        "onion" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Yellow Onion", "Diced"),
        "bell pepper" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Green Bell Pepper", "Diced"),
        "parsley" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Parsley"),
        "vinegar" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Red Wine Vinegar"),
        "paprika" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Paprika"),
        "pepper" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Black Pepper"),
        "cayenne" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Cayenne pepper"),
        "salt" to Ingredient(DataWithUnit(1.0/3.0, Unit.TEASPOON), "Salt"),
    ),
    instructions = listOf(
        "Combine in a Food Processor and Serve Cold.",
    ),
    tags = mapOf(
        "American" to TagType.CUISINE,
        "Sauce" to TagType.TECHNIQUE,
        "Tangy" to TagType.FLAVOUR,
        "Vegetarian" to TagType.PROTEIN,
        "Savory" to TagType.FLAVOUR,
        "Spicy" to TagType.FLAVOUR,
        "Blended" to TagType.TECHNIQUE,
        "Condiment" to TagType.COURSE
    ),
    image = Res.drawable._10_strawberries,
    ttt = TTT.TESTED,
)
