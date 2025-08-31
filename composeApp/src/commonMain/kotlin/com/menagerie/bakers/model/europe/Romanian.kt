package com.menagerie.bakers.model.europe

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.ostropel
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val romanianList = listOf<Recipe>(
    Recipe(
        title = "Ostropel | Romanian Chicken Stew",
        description = "A traditional Romanian chicken stew with tender chicken legs in a flavorful garlic and tomato sauce.",
        prepTime = Duration.parse("20m"),
        cookTime = Duration.parse("45m"),
        servings = "Serves 4-6",
        ingredients = mapOf(
            "chicken" to Ingredient(DataWithUnit(1.0, Unit.KILOGRAM), "Chicken Legs", "skin-on, bone-in, or mix with boneless"),
            "onion" to Ingredient(1.0, "onions", "medium"),
            "garlic" to Ingredient(1.0, "head garlic"),
            "oil" to Ingredient(DataWithUnit(2.5, Unit.TABLESPOON), "neutral oil"),
            "salt" to Ingredient("salt"),
            "pepper" to Ingredient("pepper"),
            "wine" to Ingredient(DataWithUnit(100.0, Unit.MILLILITER), "dry white wine"),
            "tomatoes" to Ingredient(DataWithUnit(400.0, Unit.GRAM), "canned tomatoes", "cubed"),
            "water" to Ingredient(DataWithUnit(200.0, Unit.MILLILITER), "hot water"),
            "parsley" to Ingredient("Green Parsley", "chopped")
        ),
        instructions = listOf(),
        tags = mapOf(
            "Romanian" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Stew" to TagType.COURSE,
            "Simmered" to TagType.TECHNIQUE,
            "Pan Fried" to TagType.TECHNIQUE,
            "Garlic" to TagType.FLAVOUR,
            "Savory" to TagType.FLAVOUR,
            "Tangy" to TagType.FLAVOUR,
            "Carnivorous" to TagType.PROTEIN,
            "Herby" to TagType.FLAVOUR,
        ),
        image = Res.drawable.ostropel,
        ttt = TTT.TRIED,
    ).also { r -> 
        r.instructions = listOf(
            "Prepare the Ingredients: Chop the [${r.getIngr("onion")}] and roughly chop half of the [${r.getIngr("garlic")}]. Slice the remaining garlic.",
            "Fry the Chicken: In a large pan, heat [${r.getIngr("oil")}] over high heat. Season [${r.getIngr("chicken")}] with Salt and Pepper. Fry the chicken until golden brown on both sides, about 8-10 minutes. Do not overcrowd the pan.",
            "Sauté Onions and Garlic: Do not remove the Chicken. Add chopped [${r.getIngr("onion")}] and half of the chopped garlic to the pan. Season with a pinch of Salt. Reduce heat to medium-low and sauté until the Onion is translucent, about 5 minutes.",
            "Deglaze with Wine: Pour [${r.getIngr("wine")}] into the pan and cook for 2-3 minutes until the alcohol evaporates.",
            "Add Tomatoes: Add [${r.getIngr("tomatoes")}] and [${r.getIngr("water")}] to the pan. If the sauce is too acidic, add a pinch of Sugar.",
            "Simmer the Stew: Cover the pan and simmer over low heat for 20-30 minutes, or until the chicken is tender. Check for doneness with a fork.",
            "Add Remaining Garlic: Before removing from heat, add sliced garlic to the stew and let it simmer for 1 minute.",
            "Garnish and Serve: Sprinkle chopped [${r.getIngr("parsley")}] over the stew. Serve warm, optionally with a side of sour cream."
        )
    }
)
