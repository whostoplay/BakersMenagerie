package com.menagerie.bakers.model.africa

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.yassa
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import com.menagerie.bakers.model.TTT
import kotlin.time.Duration

val sengaleseList = listOf<Recipe>(
    Recipe(
        title = "Chicken Yassa",
        description = "Spicy Sengalese Chicken with a heavy Onion Sauce with Lemon, Baked.",
        prepTime = Duration.parse("8h"),
        cookTime = Duration.parse("1h"),
        servings = "Serves 4",
        ingredients = mapOf(
            "marinade header" to Ingredient("HEADER-Marinade"),
            //"2 Onions, Rough Chopped",
            "marinade onion" to Ingredient(2.0, "onions", "rough chopped"),
            //"5 Cloves Garlic, Minced",
            "garlic" to Ingredient(5.0, "garlic cloves", "minced"),
            //"1 Scallion, Rough Chopped",
            "scallion" to Ingredient(1.0, "scallion", "rough chopped"),
            //".5 Green Chili, Rough Chopped",
            "green chili" to Ingredient(0.5, "green chili", "rough chopped"),
            //"15g Ginger, Grated",
            "ginger" to Ingredient(DataWithUnit(15.0, Unit.GRAM), "ginger", "grated"),
            //"1 Scotch Bonnet",
            "bonnet" to Ingredient(1.0, "scotch bonnet"),
            //".25 Cups Parsley",
            "parsley" to Ingredient(DataWithUnit(1.0/4.0, Unit.CUP), "parsley"),
            //"3 Tbsp Lemon Juice",
            "lemon juice" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "lemon juice"),
            //"1 Tbsp Dijon Mustard",
            "mustard" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "dijon mustard"),
            //"1.5 lbs Protein of Choice (Originally Chicken)",
            "protein" to Ingredient(DataWithUnit(1.5, Unit.POUND), "protein of choice", "originally chicken"),

            //"HEADER-Curry",
            //"2 Onions, Thin Sliced",
            "curry onion" to Ingredient(2.0, "onions", "thinly sliced"),
            //"3 Tbsp Oil",
            "oil" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "neutral oil"),
            //"2 Tbsp Red Wine Vinegar",
            "vinegar" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "red wine vinegar"),
            //"1 Bay Leaf",
            "bay leaf" to Ingredient(1.0, "bay leaves"),
            "side" to Ingredient("Rice or couscous"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Senegal" to TagType.CUISINE,
            "Savory" to TagType.FLAVOUR,
            "Adaptable" to TagType.PROTEIN,
            "Tangy" to TagType.FLAVOUR,
            "Entree" to TagType.COURSE,
            "Baked" to TagType.TECHNIQUE,
            "Curry" to TagType.TECHNIQUE,
            "Spicy" to TagType.FLAVOUR
        ),
        image = Res.drawable.yassa,
        ttt = TTT.TRUE
    ).also { r -> 
        r.instructions = listOf(
            "HEADER-Marinade and Bake",
            "Add all the Marinade Ingredients except the Protein to a Blender. Pulse until smooth, and season with Salt as needed.",
            "Marinade the Protein overnight.",
            "Heat an Oven to 400F. Shake off the Protein, reserving the Marinade, and Bake for about 45 minutes (or until cooked through and Golden Brown).",

            "HEADER-Curry",
            "Heat [${r.getIngr("oil")}] in a wide pan. Add [${r.getIngr("curry onion")}] and the Marinade and cook for a about a minute.",
            "Add [${r.getIngr("vinegar")}], [${r.getIngr("bay leaf")}], Salt and Pepper as needed, and cook over medium-high until the Sauce is thick and the Onions are carmelised.",
            "Add more Lemon Juice as needed, then add the cooked protein, cover and let combine for about 5 minutes.",
            "Serve over Rice or Couscous.",
        )
    })

