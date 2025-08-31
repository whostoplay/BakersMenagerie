package com.menagerie.bakers.model.asia

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Buldak
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources._10_strawberries
import bakersmenagerie.composeapp.generated.resources.dakkochi
import bakersmenagerie.composeapp.generated.resources.oi_muchim
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val koreanList = listOf<Recipe>(
    Recipe(
        title = "Oi Muchim | Spicy Cucumber Salad",
        description = "Cucumbers tossed in Vinegar and Chili Spices.",
        ingredients = mapOf(

            "brine header" to Ingredient("HEADER-Brine"),
            "cucumber" to Ingredient(1.0, "Cucumbers"),
            "salt" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Salt"),

            "seasoning header" to Ingredient("HEADER-Seasonings"),
            "gochugaru" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Gochugaru"),
            "scallions" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Scallions", "chopped"),
            "garlic" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Garlic", "minced"),
            "vinegar" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Vinegar"),
            "sugar" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Sugar"),
            "sesame seeds" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Sesame Seeds"),
            "sesame oil" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Sesame Oil"),
        ),
        instructions = listOf(
        ),
        tags = mapOf(
            "Korean" to TagType.CUISINE,
            "Appetizer" to TagType.COURSE,
            "Spicy" to TagType.FLAVOUR,
            "Vegan" to TagType.PROTEIN,
            "Garlic" to TagType.FLAVOUR,
            "Tangy" to TagType.FLAVOUR,
            "Sweet" to TagType.FLAVOUR,
            "Nutty" to TagType.FLAVOUR,
            "Tossed" to TagType.TECHNIQUE
        ),
        ttt = TTT.TRUE,
        image = Res.drawable.oi_muchim,
        cookTime = Duration.ZERO,
        prepTime = Duration.parse("30m"),
        servings = "Makes about 3 Servings",
    ).also { r -> 
        r.instructions = listOf(
            "Thinly slice the [${r.getIngr("cucumber")}]. Sprinkle with [${r.getIngr("salt")}] and rest for 20 minutes.",
            "Drain liquid from Cucumbers, then toss in remaining ingredients.",
        )
    },

    Recipe(
        title = "Korean Stir Fry Sauce",
        description = "Sweet and Spicy Korean Stir Fry Sauce.",
        ingredients = mapOf(
            "gochujang" to Ingredient(DataWithUnit(1.5, Unit.TABLESPOON), "Gochujang"),
            "gochugaru" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Gochugaru"),
            "garlic" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Garlic", "minced"),
            "ginger" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Ginger", "grated"),
            "honey" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Honey"),
            "soy sauce" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Soy sauce"),
            "mirin" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Mirin"),
            "brown sugar" to Ingredient(DataWithUnit(1.5, Unit.TEASPOON), "Brown Sugar"),
            "lime" to Ingredient(1.0, "Lime", "juiced")
        ),
        instructions = listOf(
            "Combine ingredients",
        ),
        tags = mapOf(
            "Korean" to TagType.CUISINE,
            "Spicy" to TagType.FLAVOUR,
            "Sweet" to TagType.FLAVOUR,
            "Vegetarian" to TagType.PROTEIN,
            "Garlic" to TagType.FLAVOUR,
            "Ginger" to TagType.FLAVOUR,
            "Tangy" to TagType.FLAVOUR,
            "Savory" to TagType.FLAVOUR,
            "Mixed" to TagType.TECHNIQUE,
            "Sauce" to TagType.TECHNIQUE,
            "Condiment" to TagType.COURSE
        ),
        image = Res.drawable._10_strawberries,
        ttt = TTT.TESTED,
        cookTime = Duration.ZERO,
        prepTime = Duration.parse("10m")
    ),

    Recipe(
        title = "Bulgolgi",
        description = "Delicious Savory and Spicy (like all Korean food) Korean barbecue",
        ingredients = mapOf(
            "scallion" to Ingredient(2.0, "Scallion"),
            "onion" to Ingredient(1.0, "Onion", "large"), 
            "protein" to Ingredient(DataWithUnit(1.0, Unit.POUND), "Protein of choice"),
            "gochujang" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Gochujang"),
            "gochugaru" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Gochugaru"),
            "soy sauce" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Soy sauce"),
            "mirin" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Mirin"),
            "sugar" to Ingredient(DataWithUnit(1.5, Unit.TABLESPOON), "Sugar"),
            "sesame oil" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Sesame Oil"),
            "garlic" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Garlic", "minced"),
            "ginger" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Ginger", "grated"),
            "pepper" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Black Pepper")
        ),
        instructions = listOf(
            "Mix all ingredients except Scallions together. Marinate 1h, up to overnight",
            "Stir Fry until onions are done, protein is finished cooking, etc...",
            "Garnish with Scallions and serve"
        ),
        tags = mapOf(
            "Korean" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Spicy" to TagType.FLAVOUR,
            "Savory" to TagType.FLAVOUR,
            "Stir Fried" to TagType.TECHNIQUE,
            "Adaptable" to TagType.PROTEIN,
            "Garlic" to TagType.FLAVOUR,
            "Ginger" to TagType.FLAVOUR,
            "Sweet" to TagType.FLAVOUR,
            "Nutty" to TagType.FLAVOUR
        ),
        image = Res.drawable._10_strawberries,
        ttt = TTT.TRUE,
        cookTime = Duration.parse("30m"),
        prepTime = Duration.parse("8h")
    ),

    Recipe(
        title = "Buldak | Fire Chicken",
        description = "Spicy Korean Barbecued Chicken",
        ingredients = mapOf(
            "protein header" to Ingredient("HEADER-Barbecue"),
            "protein" to Ingredient(DataWithUnit(1.0, Unit.POUND), "Protein of Choice", "Originally Chicken"),
            "soy sauce" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Soy sauce"),
            "sugar" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Sugar"),
            "honey" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Honey"),
            "rice wine" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Rice Wine"),
            "pepper" to Ingredient("Black Pepper"),
            "sesame seeds" to Ingredient("Sesame Seeds"),
            "scallions" to Ingredient(1.0, "Scallions"),

            "fire sauce header" to Ingredient("HEADER-Fire Sauce"),
            "sauce gochugaru" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Gochugaru"),
            "sauce jalapenos" to Ingredient(2.0, "Jalapenos"),
            "sauce korean pear" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Korean Pear"),
            "sauce onions" to Ingredient(0.25, "White Onions"),
            "sauce garlic" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Garlic", "minced"),
            "sauce soy sauce" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Soy Sauce"),
            "sauce mustard" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Spicy Yellow Mustard"),
            "sauce sesame oil" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Sesame Oil"),
            "sauce honey" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Honey"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Korean" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Savory" to TagType.FLAVOUR,
            "Spicy" to TagType.FLAVOUR,
            "Barbecue" to TagType.TECHNIQUE,
            "Adaptable" to TagType.PROTEIN,
            "Garlic" to TagType.FLAVOUR,
            "Sweet" to TagType.FLAVOUR,
            "Nutty" to TagType.FLAVOUR,
            "Stir Fried" to TagType.TECHNIQUE
        ),
        prepTime = Duration.parse("40m"),
        cookTime = Duration.parse("15m"),
        image = Res.drawable.Buldak,
        ttt = TTT.TESTED,
        servings = "Serves 2-3",
    ).also{ r -> 
        r.instructions = listOf(
            "Cut the Protein into Bite-sized pieces.",
            "In a bowl, mix [${r.getIngr("soy sauce")}], [${r.getIngr("sugar")}], [${r.getIngr("honey")}], [${r.getIngr("rice wine")}], and [${r.getIngr("pepper")}]. Toss the Protein in this mixture; marinate for 30m.",
            "Puree all the Fire Sauce ingredients together in a blender. Set Aside.",
            "Heat a wok over medium heat, cooking Protein to just underdone in batches as needed.",
            "Pull the Protein, leaving as much of everything else in the wok as you can. Toss in the Fire Sauce and return all to the wok.",
            "Cook another 3-4 minutes until all are warmed through."
        )
    },

    Recipe(
        title = "Dakkochi | Korean Chicken Skewers",
        description = "Sweet, spicy, and savory Korean Chicken skewers with Green Onions, grilled and basted with a Gochujang sauce.",
        prepTime = Duration.parse("45m"), // 30 mins soak + 15 mins prep
        cookTime = Duration.parse("15m"),
        servings = "Serves 6",
        ingredients = mapOf(
            "protein" to Ingredient(DataWithUnit(900.0, Unit.GRAM), "Chicken Breast", "bite sized"),
            "green onion" to Ingredient(DataWithUnit(290.0, Unit.GRAM), "Green Onion", "long slices"),
            "rice wine" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Rice Wine"),
            "salt" to Ingredient("Fine Sea Salt"),
            "oil" to Ingredient("Cooking Oil Spray"),

            "sauce header" to Ingredient("HEADER-Spicy Gochujang Sauce"),
            "siracha" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Sriracha Ketchup"),
            "gochujang" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Gochujang"),
            "honey" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Honey"),
            "brown sugar" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Dark Brown Sugar"),
            "soy sauce" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Soy Sauce"),
            "sesame oil" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Sesame Oil"),
            "garlic" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Garlic", "Minced")
        ),
        instructions = listOf(
        ),
        tags = mapOf(
            "Korean" to TagType.CUISINE,
            "Appetizer" to TagType.COURSE,
            "Entree" to TagType.COURSE,
            "Grilled" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
            "Spicy" to TagType.FLAVOUR,
            "Sweet" to TagType.FLAVOUR,
            "Carnivorous" to TagType.PROTEIN,
        ),
        image = Res.drawable.dakkochi,
        ttt = TTT.TESTED,
    ).also{ r -> 
        r.instructions = listOf(
            "HEADER-Prepare Skewers",
            "Immerse wooden skewers in water for 30 minutes.",
            "Place [${r.getIngr("protein")}] in a bowl. Add [${r.getIngr("rice wine")}] and [${r.getIngr("salt")}]. Mix well. Set aside until skewers are ready.",
            "Remove skewers from water and wipe dry. Thread [${r.getIngr("protein")}] and [${r.getIngr("green onion")}] pieces onto skewers, alternating. Pack tightly.",

            "HEADER-Make Gochujang Sauce",
            "Combine [${r.getIngr("siracha")}], [${r.getIngr("gochujang")}], [${r.getIngr("honey")}], [${r.getIngr("brown sugar")}], [${r.getIngr("soy sauce")}], [${r.getIngr("sesame oil")}], and [${r.getIngr("garlic")}] in a bowl. Mix well.",

            "HEADER-Cook Skewers",
            "Prep a grill. Place skewers and cook over medium-high heat. After 3 minutes, turn skewers and brush with Gochujang Sauce.",
            "After 2 minutes, reduce heat to medium, turn skewers, and brush with sauce again. Reduce heat to low.",
            "Continue turning and brushing skewers until Chicken is cooked through and charred to your liking. Serve immediately."
        )
    }
)
