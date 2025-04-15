package com.menagerie.bakers.model.asia

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Buldak
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources._10_strawberries
import bakersmenagerie.composeapp.generated.resources.dakkochi
import bakersmenagerie.composeapp.generated.resources.oi_muchim
import com.menagerie.bakers.model.TTT
import kotlin.time.Duration

val koreanList = listOf<Recipe>(
//    Recipe(
//        title = "Oi Muchim | Spicy Cucumber Salad",
//        description = "Cucumbers tossed in Vinegar and Chili Spices.",
//        ingredients = listOf(
//
//            "HEADER-Brine",
//            "1 Cucumbers",
//            "1 Tsp Salt",
//
//            "HEADER-Season",
//            "1 Tbsp Gochugaru",
//            "1 Tbsp Scallions, chopped",
//            "1 Tsp Garlic, minced",
//            "1 Tsp Vinegar",
//            "0.5 Tsp Sugar",
//            "1 Tsp Sesame Seeds",
//            "1 Tsp Sesame Oil",
//        ),
//        instructions = listOf(
//            "Thinly slice the Cucumber. Sprinkle with Salt [1 Tsp] and rest for 20 minutes.",
//            "Drain liquid from Cucumbers, then toss in remaining ingredients.",
//        ),
//        tags = mapOf(
//            "Korean" to TagType.CUISINE,
//            "Appetizer" to TagType.COURSE,
//            "Spicy" to TagType.FLAVOUR,
//            "Vegan" to TagType.PROTEIN,
//            "Garlic" to TagType.FLAVOUR,
//            "Tangy" to TagType.FLAVOUR,
//            "Sweet" to TagType.FLAVOUR,
//            "Nutty" to TagType.FLAVOUR,
//            "Tossed" to TagType.TECHNIQUE
//        ),
//        ttt = TTT.TRUE,
//        image = Res.drawable.oi_muchim,
//        cookTime = Duration.ZERO,
//        prepTime = Duration.parse("30m"),
//        servings = "Makes about 3 Servings",
//    ),
//
//    Recipe(
//        title = "Korean Stir Fry Sauce",
//        description = "Sweet and Spicy Korean Stir Fry Sauce.",
//        ingredients = listOf(
//            "1.5 Tbsp Gochujang",
//            "2 Tsp Gochugaru",
//            "1 Tbsp Garlic, minced",
//            "1 Tsp Ginger, grated",
//            "2 Tsp Honey",
//            "1 Tbsp Soy",
//            "1 Tbsp Mirin",
//            "1.5 Tsp Brown Sugar",
//            "Juice of 1 Lime",
//        ),
//        instructions = listOf(
//            "Combine ingredients",
//        ),
//        tags = mapOf(
//            "Korean" to TagType.CUISINE,
//            "Spicy" to TagType.FLAVOUR,
//            "Sweet" to TagType.FLAVOUR,
//            "Vegetarian" to TagType.PROTEIN,
//            "Garlic" to TagType.FLAVOUR,
//            "Ginger" to TagType.FLAVOUR,
//            "Tangy" to TagType.FLAVOUR,
//            "Savory" to TagType.FLAVOUR,
//            "Mixed" to TagType.TECHNIQUE,
//            "Sauce" to TagType.TECHNIQUE,
//            "Condiment" to TagType.COURSE
//        ),
//        image = Res.drawable._10_strawberries,
//        ttt = TTT.TESTED,
//        cookTime = Duration.ZERO,
//        prepTime = Duration.parse("10m")
//    ),
//
//    Recipe(
//        title = "Bulgolgi",
//        description = "Delicious Savory and Spicy (like all Korean food) Korean barbecue",
//        ingredients = listOf(
//            "2 Scallion",
//            "1 Large Onion",
//            "1 lb Protein of choice",
//            "3 Tbsp Gochujang",
//            "1 tsp Gochugaru",
//            "2 Tbsp Soy",
//            "2 Tbsp Mirin",
//            "1.5 Tbsp Sugar",
//            "1 Tbsp Sesame Oil",
//            "1 Tbsp Garlic, minced",
//            "1 Tbsp Ginger, grated",
//            ".25 Tsp Black Pepper"
//        ),
//        instructions = listOf(
//            "Mix all ingredients except Scallions together. Marinate 1h, up to overnight",
//            "Stir Fry until onions are done, protein is finished cooking, etc...",
//            "Garnish with Scallions and serve"
//        ),
//        tags = mapOf(
//            "Korean" to TagType.CUISINE,
//            "Entree" to TagType.COURSE,
//            "Spicy" to TagType.FLAVOUR,
//            "Savory" to TagType.FLAVOUR,
//            "Stir Fried" to TagType.TECHNIQUE,
//            "Adaptable" to TagType.PROTEIN,
//            "Garlic" to TagType.FLAVOUR,
//            "Ginger" to TagType.FLAVOUR,
//            "Sweet" to TagType.FLAVOUR,
//            "Nutty" to TagType.FLAVOUR
//        ),
//        image = Res.drawable._10_strawberries,
//        ttt = TTT.TRUE,
//        cookTime = Duration.parse("30m"),
//        prepTime = Duration.parse("8h")
//    ),
//
//    Recipe(
//        title = "Buldak | Fire Chicken",
//        description = "Spicy Korean Barbecued Chicken",
//        ingredients = listOf(
//
//            "HEADER-Barbecue",
//            "1 lb Protein of Choice (Originally Chicken)",
//            "2 Tbsp Soy",
//            "1 Tbsp Sugar",
//            "1 Tbsp Honey",
//            "2 Tbsp Rice Wine",
//            "Black Pepper",
//            "Sesame Seeds",
//            "1 Scallion",
//
//            "HEADER-Fire Sauce",
//            "3 Tbsp Gochugaru",
//            "2 Jalapenos",
//            ".5 Cups Korean Pear",
//            ".25 White Onions",
//            "3 Tbsp Garlic, minced",
//            "2 Tbsp Soy Sauce",
//            "1 Tsp Spicy Yellow Mustard",
//            "1 Tbsp Sesame Oil",
//            "1 Tbsp Honey",
//        ),
//        instructions = listOf(
//            "Cut the Protein into Bite-sized pieces.",
//            "In a bowl, mix Soy [2 Tbsp], Sugar [1 Tbsp], Honey [1 Tbsp], Rice Wine [2 Tbsp], and Black Pepper. Toss the Protein in this mixture; marinate for 30m.",
//            "Puree all the Fire Sauce ingredients together in a blender. Set Aside.",
//            "Heat a wok over medium heat, cooking Protein to just underdone in batches as needed.",
//            "Pull the Protein, leaving as much of everything else in the wok as you can. Toss in the Fire Sauce and return all to the wok.",
//            "Cook another 3-4 minutes until all are warmed through."
//        ),
//        tags = mapOf(
//            "Korean" to TagType.CUISINE,
//            "Entree" to TagType.COURSE,
//            "Savory" to TagType.FLAVOUR,
//            "Spicy" to TagType.FLAVOUR,
//            "Barbecue" to TagType.TECHNIQUE,
//            "Adaptable" to TagType.PROTEIN,
//            "Garlic" to TagType.FLAVOUR,
//            "Sweet" to TagType.FLAVOUR,
//            "Nutty" to TagType.FLAVOUR,
//            "Stir Fried" to TagType.TECHNIQUE
//        ),
//        prepTime = Duration.parse("40m"),
//        cookTime = Duration.parse("15m"),
//        image = Res.drawable.Buldak,
//        ttt = TTT.TESTED,
//        servings = "Serves 2-3",
//    ),
//
//    Recipe(
//        title = "Dakkochi | Korean Chicken Skewers",
//        description = "Sweet, spicy, and savory Korean Chicken skewers with Green Onions, grilled and basted with a Gochujang sauce.",
//        prepTime = Duration.parse("45m"), // 30 mins soak + 15 mins prep
//        cookTime = Duration.parse("15m"),
//        servings = "Serves 6",
//        ingredients = listOf(
//            "900 g Chicken Breast, bite sized",
//            "290 g Green Onion, long slices",
//            "2 Tbsp Rice Wine",
//            "Fine Sea Salt",
//            "Cooking Oil Spray",
//
//            "HEADER-Spicy Gochujang Sauce",
//            "0.25 Cups Sriracha Ketchup",
//            "2 Tbsp Gochujang",
//            "2 Tbsp Honey",
//            "2 Tbsp Dark Brown Sugar",
//            "1 Tbsp Soy Sauce",
//            "2 Tsp Sesame Oil",
//            "0.5 Tsp Garlic, Minced"
//        ),
//        instructions = listOf(
//            "HEADER-Prepare Skewers",
//            "Immerse wooden skewers in water for 30 minutes.",
//            "Place Chicken pieces [900 g] in a bowl. Add Rice Wine [2 Tbsp] and Salt. Mix well. Set aside until skewers are ready.",
//            "Remove skewers from water and wipe dry. Thread Chicken and Green Onion [290 g] pieces onto skewers, alternating. Pack tightly.",
//
//            "HEADER-Make Gochujang Sauce",
//            "Combine Sriracha Ketchup [0.25 cup], Gochujang [2 Tbsp], Honey [2 Tbsp], Brown Sugar [2 Tbsp], Soy Sauce [1 Tbsp], Sesame Oil [2 Tsp], and Garlic [0.5 Tsp] in a bowl. Mix well.",
//
//            "HEADER-Cook Skewers",
//            "Prep a grill. Place skewers and cook over medium-high heat. After 3 minutes, turn skewers and brush with Gochujang Sauce.",
//            "After 2 minutes, reduce heat to medium, turn skewers, and brush with sauce again. Reduce heat to low.",
//            "Continue turning and brushing skewers until Chicken is cooked through and charred to your liking. Serve immediately."
//        ),
//        tags = mapOf(
//            "Korean" to TagType.CUISINE,
//            "Appetizer" to TagType.COURSE,
//            "Entree" to TagType.COURSE,
//            "Grilled" to TagType.TECHNIQUE,
//            "Savory" to TagType.FLAVOUR,
//            "Spicy" to TagType.FLAVOUR,
//            "Sweet" to TagType.FLAVOUR,
//            "Carnivorous" to TagType.PROTEIN,
//        ),
//        image = Res.drawable.dakkochi,
//        ttt = TTT.TESTED,
//    )
)