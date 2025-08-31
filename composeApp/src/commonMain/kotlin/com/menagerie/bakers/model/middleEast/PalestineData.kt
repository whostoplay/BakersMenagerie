package com.menagerie.bakers.model.middleEast

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.mussakhan
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val palestineList = listOf<Recipe>(
    Recipe(
        title = "Musakhan",
        description = "Chicken and Onions on a Flatbread drenched in Oil, Sumac, and Almonds.",
        ingredients = mapOf(
            "header boil" to Ingredient("HEADER-Chicken Boil"),
            "chicken" to Ingredient(1.0, "Whole Large Chickens", "precut into ~6 pieces"),
            "cardamom" to Ingredient(5.0, "Cardamom Pods"),
            "salt" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Salt"),

            "header onions" to Ingredient("HEADER-Onions"),
            "olive oil" to Ingredient(DataWithUnit(600.0, Unit.MILLILITER), "Olive Oil"),
            "onions" to Ingredient(12.0, 14.0, "Onions", "Chopped"),
            "cumin" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Cumin", "ground"),
            "spices" to Ingredient("Black Pepper and Cinnamon", "to taste"),

            "header to serve" to Ingredient("HEADER-To Serve"),
            "sumac" to Ingredient(DataWithUnit(150.0, Unit.GRAM), "Sumac"),
            "flatbread" to Ingredient(6.0, "Flatbreads"),
            "pine nuts" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Pine Nuts"),
            "almonds" to Ingredient(DataWithUnit(0.75, Unit.CUP), "Almonds", "sliced"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Palestine" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Baked" to TagType.TECHNIQUE,
            "Boiled" to TagType.TECHNIQUE,
            "Sauteed" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
            "Carnivorous" to TagType.PROTEIN,
            "Tangy" to TagType.FLAVOUR,
            "Nutty" to TagType.FLAVOUR,
            "Warm" to TagType.FLAVOUR,
        ),
        prepTime = Duration.parse("20m"),
        cookTime = Duration.parse("1h 15m"),
        servings = "Serves 6 to 8 People",
        image = Res.drawable.mussakhan,
        ttt = TTT.TRUE
    ).also { r -> 
        r.instructions = listOf(
            "Boil the Chicken in water with [${r.getIngr("cardamom")}] and [${r.getIngr("salt")}].",
            "Heat Olive Oil in a large pan and saute [${r.getIngr("onions")}] with [${r.getIngr("cumin")}] [${r.getIngr("salt")}],[${r.getIngr("spices")}].",
            "Preheat oven to 475\u00b0F/240\u00b0C",
            "Arrange Chicken on a baking tray. Cover with some Onion, sprinkle with Sumac, and bake for 5 minutes or until browned.",
            "To Serve, slather Flatbreads with Onions, scatter the rest of the Sumac along with all the [${r.getIngr("pine nuts")}] and [${r.getIngr("almonds")}].",
            "Eat with your hands."
        )
    }
)
