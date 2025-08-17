package com.menagerie.bakers.model.europe

import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.greek_chicken
import bakersmenagerie.composeapp.generated.resources.gyros
import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import com.menagerie.bakers.model.TagType
import kotlin.time.Duration

val greekList = listOf<Recipe>(
    Recipe(
        title = "Perfect Street Gyros",
        description = "Straight from a food truck, these gyros work with anything from falafal, tofu, shwarma, or our own Balsamic Glazed Chicken. Try it with chips on the side, or inside! Perfect for a couple's date.",
        ingredients = mapOf(
            "gyro header" to Ingredient("HEADER-Gyros"),
            "pita" to Ingredient("2 Pieces of Pita Bread"),
            "protein" to Ingredient("12 oz Protein of Choice"),
            "arugula" to Ingredient("3 oz Arugula"),
            "tomatoes" to Ingredient("1 Plum Tomatoes, sliced"),
            "spices" to Ingredient("Salt & Pepper to Taste"),

            "tahini header" to Ingredient("HEADER-Tahini Sauce"),
            "sour cream" to Ingredient("2 oz Sour Cream"),
            "tahini" to Ingredient("2 oz Tahini"),
            "lemons" to Ingredient("1 Lemons"),
            "garlic" to Ingredient("1 Tbsp Garlic, Minced"),

            "shallots header" to Ingredient("HEADER-Pickled Shallots"),
            "shallots" to Ingredient("2 Shallots, sliced"),
            "vinegar" to Ingredient("2 Tbsp Vinegar"),
            "sugar" to Ingredient("1 Tsp Sugar"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Greek" to TagType.CUISINE,
            "Street Food" to TagType.CUISINE,
            "Savory" to TagType.FLAVOUR,
            "Tangy" to TagType.FLAVOUR,
            "Entree" to TagType.COURSE,
            "Adaptable" to TagType.PROTEIN,
            "Assembled" to TagType.TECHNIQUE,
            "Nutty" to TagType.FLAVOUR,
            "Garlic" to TagType.FLAVOUR,
        ),
        servings = "Makes 2 Gyros",
        prepTime = Duration.parse("30m"),
        cookTime = Duration.parse("30m"),
        image = Res.drawable.gyros,
        ttt = TTT.TRUE,
    ).also { r -> 
        r.instructions = listOf(
            "Toss Shallots in Vinegar and Sugar, Set Aside",
            "Cook Protein as needed.",
            "Mix Lemon Juice [2 Tbsp], Sour Cream [2 Oz], Tahini [2 Oz], and Garlic [1 Tbsp]. Add up to [1.5 Tbsp] of water as needed for consistency.",
            "Heat Pitas and Assemble"
        )
    },

    Recipe(
        title = "Greek Balsamic Glazed Chicken",
        description = "Strips of Chicken Breast grilled with a rich and tangy Balsamic glaze.",
        ingredients = mapOf(
            "chicken" to Ingredient(2.0, "Chicken Breasts"),
            "oil" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Olive Oil"),
            "balsamic" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Golden Balsamic vinegar"),
            "garlic mustard" to Ingredient(DataWithUnit(0.125, Unit.CUP), "Garlic-Mustard"),
            "balsamic glaze" to Ingredient(DataWithUnit(1.5, Unit.TABLESPOON), "Balsamic Glaze"),
            "garlic" to Ingredient(3.0, "Cloves Garlic, Minced"),
            "lemon juice" to Ingredient(1.0, "lemon", "juiced", "lemon juiced"),
            "spices" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "EACH Tarragon, Rosemary, Thyme, Chopped"),
            "salt" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Salt"),
            "pepper" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Black Pepper")
        ),
        instructions = listOf(
            "Mix all ingredients together. Marinate for 4hs, up to overnight.",
            "Pull Chicken from Marinade and Grill"
        ),
        tags = mapOf(
            "Greek" to TagType.CUISINE,
            "Carnivorous" to TagType.PROTEIN,
            "Grilled" to TagType.TECHNIQUE,
            "Tangy" to TagType.FLAVOUR,
            "Savory" to TagType.FLAVOUR,
            "Entree" to TagType.COURSE,
            "Garlic" to TagType.FLAVOUR,
            "Herby" to TagType.FLAVOUR,
            "Sweet" to TagType.FLAVOUR
        ),
        servings = "Serves 3 to 4",
        cookTime = Duration.parse("20m"),
        prepTime = Duration.parse("4h"),
        image = Res.drawable.greek_chicken,
        ttt = TTT.TRUE,
    )
)
