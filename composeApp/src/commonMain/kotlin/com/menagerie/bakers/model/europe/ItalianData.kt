package com.menagerie.bakers.model.europe

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Pesto
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources._10_strawberries
import bakersmenagerie.composeapp.generated.resources.assassins_pasta
import bakersmenagerie.composeapp.generated.resources.cacciatore
import bakersmenagerie.composeapp.generated.resources.chicken_parmesan
import com.menagerie.bakers.model.TTT
import kotlin.time.Duration

val italianList = listOf<Recipe>(
//    Recipe(
//        title = "Pesto Sauce",
//        description = "Italian Sauce of Fresh Basil, Mozzarella, Garlic, and Spices.",
//        prepTime = Duration.parse("15m"),
//        cookTime = Duration.ZERO,
//        servings = "1 Batch",
//        ingredients = listOf(
//            "1 Bunch of Fresh Basil",
//            "0.5 Cups Mozzarella Cheese, hand shredded",
//            "0.25 Cups Garlic, Minced",
//            "0.5 Tsp Smoked Paprika",
//            "0.25 Tsp Cayenne Powder",
//            "Salt to taste",
//            "Garlic Olive Oil [as needed for consistency]",
//            "2 Tbsp White Wine, Semi-Sweet",
//            "2 Tsp of Lemon Juice",
//            ),
//        instructions = listOf(
//            "Shred Basil [1 Bunch] in a blender, slowly adding Garlic Oil until it blends smooth",
//            "Add Wine [2 Tbsp] and Mozzarella [0.5 Cups] and blend again.",
//            "Add in Garlic [0.25 Cups], Paprika [0.5 Tsp], Cayenne [0.25 Tsp], and Lemon Juice [2 Tbsp], blend, adding more Oil as needed."
//        ),
//        tags = mapOf(
//            "Italian" to TagType.CUISINE,
//            "Sauce" to TagType.TECHNIQUE,
//            "Blended" to TagType.TECHNIQUE,
//            "Vegetarian" to TagType.PROTEIN,
//            "Tangy" to TagType.FLAVOUR,
//        ),
//        image = Res.drawable.Pesto,
//        ttt = TTT.TRUE,
//    ),
//
//    Recipe(
//        title = "Chicken Parmesan",
//        description = "Chicken Breaded and Pan Fried, slathered in Marinara and Cheese and Baked.",
//        prepTime = Duration.parse("20m"),
//        cookTime = Duration.parse("40m"),
//        servings = "Makes 4 Cutlets",
//        ingredients = listOf(
//            "2 Large Chicken Breasts",
//
//            "HEADER-Breading",
//            "0.5 Cups Flour",
//            "1 Tsp Salt",
//            "0.5 Tsp Pepper",
//            "2 Eggs, Beaten",
//            "0.5 Cups Panko",
//            "0.5 Cups Parmesan, grated",
//
//            "HEADER-Finishing",
//            "2 Tbsp Olive Oil",
//            "24 Oz Marinara Sauce",
//            "1.5 Cups Shredded Mozzarella Cheese",
//            "1 Tbsp Fresh Basil Leaves, Chopped",
//        ),
//        instructions = listOf(
//            "Heat the Oven to 425F",
//            "Slice the Chicken Breasts [2] in half lengthwise to make [4] Cutlets",
//            "Stir together Flour [0.5 Cups], Salt [1 Tsp], Pepper [0.5 Tsp]. In another bowl, Stir together Panko [0.5 Cups] and Parmesan [0.5 Cups]",
//            "Coat Chicken in Flour Mixture, then Beaten Eggs, then Panko-Parm Mixture. Heat Olive Oil [2 Tbsp] in a shallow pan and saute the Chicken 3-4 min" +
//                    " per side, until Golden Brown",
//            "Pour Half the Marinara [12 Oz] into a 9x13 Casserole Dish. Arrange Cutlets in a single layer. Slather each with the rest of the Marinara [12 Oz] then" +
//                    " cover with Shredded Mozzarella [1.5 Cups]. Bake for 15 minutes, then Garnish with Basil [1 Tbsp] and Serve.",
//        ),
//        tags = mapOf(
//            "Italian" to TagType.CUISINE,
//            "Savory" to TagType.FLAVOUR,
//            "Carnivorous" to TagType.PROTEIN,
//            "Entree" to TagType.COURSE,
//            "Baked" to TagType.TECHNIQUE,
//            "Pan Fried" to TagType.TECHNIQUE,
//            "Creamy" to TagType.FLAVOUR
//        ),
//        image = Res.drawable.chicken_parmesan,
//        ttt = TTT.TESTED,
//    ),
//    
//    Recipe(
//        title = "Spaghetti all'Assassina | Assassin's Spaghetti",
//        description = "Burnt and Spicy Spaghetti in a Rich Tomato Sauce.",
//        prepTime = Duration.parse("10m"),
//        cookTime = Duration.parse("20m"),
//        servings = "Serves 4",
//        ingredients = listOf(
//            "4 Cups Water",
//            "28 oz Tomato Puree",
//            "2 Tbsp Tomato Paste",
//            "1 Tsp Salt",
//            "2 Tbsp Olive Oil",
//            "3 Cloves Garlic",
//            "1 Tsp Red Pepper Flakes",
//            "16 oz Spaghetti",
//        ),
//        instructions = listOf(
//            "Add Water [4 Cups] to a medium saucepan and bring to a boil. Add about 1/3rd of the Tomato Puree [9 oz] and the Tomato Paste [2 Tbsp]. " +
//                    "Season with Salt [1 Tsp] and reduce heat to low. Keep hot, Set Aside.",
//            "In a pan large enough to lay the Spaghetti [16 Oz] in a flat layer, heat Oil [2 Tbsp].",
//            "Add Garlic [3 Cloves], Pepper Flakes [1 Tsp], and cook until fragrant, about 30 seconds.",
//            "Add the rest of the Tomato Puree [18 oz] and season with Salt.",
//            "Add the Pasta [16 oz] and spread out into a flat layer. Add Broth as needed to cover the Pasta.",
//            "Cook the Pasta, undisturbed, for about 5 minutes. The Sauce should look pretty dry.",
//            "Once the Pasta has burnt on the bottom, flip, scraping the burnt bits and covering with more Broth.",
//            "Repeat until all the Broth has been absorbed by the Pasta.",
//        ),
//        tags = mapOf(
//            "Vegan" to TagType.PROTEIN,
//            "Italian" to TagType.CUISINE,
//            "Spicy" to TagType.FLAVOUR,
//            "Savory" to TagType.FLAVOUR,
//            "Entree" to TagType.COURSE,
//            "Pan Fried" to TagType.TECHNIQUE,
//            "Burnt" to TagType.FLAVOUR,
//        ),
//        image = Res.drawable.assassins_pasta,
//        ttt = TTT.TESTED,
//    ),
//    Recipe(
//        title = "Cacio e Pepe",
//        description = "A simple yet flavorful Italian pasta dish with Pecorino Romano Cheese and Black Pepper.",
//        prepTime = Duration.parse("5m"),
//        cookTime = Duration.parse("20m"),
//        servings = "Serves 4",
//        ingredients = listOf(
//            "8 ounces Spaghetti (may sub Bucatini)",
//            "1 Tsp Salt (for pasta water)",
//            "3 Tbsp Unsalted Butter",
//            "1 Tbsp Extra Virgin Olive Oil",
//            "1 Tsp Freshly-Cracked Coarse Black Pepper (about 50 turns)",
//            "1.5 cups Finely Freshly-Grated Pecorino Romano (NOT Parmesan)",
//            "8 cups Water"
//        ),
//        instructions = listOf(
//            "Add Water [8 cups] to a Dutch oven (or stockpot wide enough to fit Spaghetti). The water will be very shallow because we want it to be very starchy. Cover and bring to a boil. Uncover and stir in Salt [1 Tsp] then add Spaghetti. Cook pasta until barely al dente (usually a few minutes less than package directions), stirring often so the Spaghetti doesn’t stick. See next step to complete while pasta is cooking.",
//            "While the pasta is cooking, melt Butter [3 Tbsp] with Olive Oil [1 Tbsp] in a large skillet over medium heat. Add Pepper [1 Tsp], then cook for one minute. Set aside until pasta is done cooking.",
//            "Once pasta is al dente, reserve Pasta Water [.75 Cups], then drain pasta in a colander and set aside.",
//            "Slowly whisk in [.5 Cups] reserved Pasta Water into the Butter off heat. Let stand 3 minutes.",
//            "Gradually whisk Cheese [1.5 cups] into Butter water a little at a time until combined. Turn heat to LOW and whisk constantly until Cheese is completely melted and smooth.",
//            "Add half of the Pasta to the skillet and stir to coat. Add remaining Pasta and toss until evenly combined, adding additional pasta water if needed to loosen pasta.",
//            "Taste, and season with extra Salt and Pepper if desired. Serve warm."
//        ),
//        tags = mapOf(
//            "Italian" to TagType.CUISINE,
//            "Entree" to TagType.COURSE,
//            "Savory" to TagType.FLAVOUR,
//            "Spicy" to TagType.FLAVOUR,
//            "Creamy" to TagType.FLAVOUR,
//            "Vegetarian" to TagType.PROTEIN,
//            "Simmered" to TagType.TECHNIQUE,
//            "Tossed" to TagType.TECHNIQUE,
//        ),
//        image = Res.drawable._10_strawberries, // Replace with your image resource
//        ttt = TTT.TRIED
//    ),
//    Recipe(
//        title = "Chicken Cacciatore",
//        description = "A hearty Italian stew with bone-in Chicken Thighs, Mushrooms, Onions, and Bell Peppers in a rich Tomato and Wine sauce.",
//        prepTime = Duration.parse("20m"),
//        cookTime = Duration.parse("45m"),
//        servings = "Serves 4-6",
//        ingredients = listOf(
//            "3 lbs Bone-in, Skin-on Chicken Thighs (about 8)",
//            "1 Tbsp Olive Oil",
//            "Salt",
//            "Pepper",
//            "1 Large Onion, finely chopped",
//            "8 Ounces Fresh Mushrooms, sliced",
//            "3 Cloves Garlic, minced",
//            "0.5 Tsp Crushed Red Pepper Flakes (optional - more or less to taste)",
//            "2 Tbsp All-Purpose Flour",
//            "1 Cup Dry White Wine",
//            "14.5 Ounce Canned Diced Tomatoes (do not drain)",
//            "2 Tbsp Tomato Paste",
//            "3 Bay Leaves",
//            "1 Small Parmesan Rind",
//            "1 Tbsp Fresh Thyme Leaves or 1 Tsp Dried Thyme",
//            "1 Tsp Dried Oregano",
//            "1 Large Red Bell Pepper, ribs and seeds removed, chopped"
//        ),
//        instructions = listOf(
//            "Heat a large Dutch oven or skillet over medium heat. Add the Olive Oil [1 Tbsp].",
//            "Season the Chicken pieces with Salt and Pepper. Add half the Chicken and Cook, skin side down, until crisp and browned.",
//            "Turn the pieces over and Cook another 5 minutes. Remove to a plate and continue Browning in small batches until all Chicken is browned. Reserve [1 Tbsp] of the drippings in the pan.",
//            "Add the Onions [1 Large], Mushrooms [8 Ounces] and a pinch of Salt to the pan with the reserved drippings. Cook over medium-high heat until the vegetables begin to brown and the moisture evaporates.",
//            "Add the Garlic [3 Cloves] and Red Pepper Flakes [0.5 Tsp] to the pan and sauté until fragrant, about 30 seconds. Stir in the Flour [2 Tbsp] and continuing Cooking and stirring for 1 more minute.",
//            "Add the Wine [1 Cup], Tomatoes [14.5 Ounce], Tomato Paste [2 Tbsp], Bay Leaves [3], Parmesan Rind [1], Thyme [1 Tbsp or 1 Tsp], Oregano [1 Tsp] and Red Bell Pepper [1 Large].",
//            "Remove the skin from the Chicken and discard. Add the skinless Chicken pieces to the pan, pressing them down into the sauce so they are covered. ",
//            "Bring to a boil, cover and reduce the heat to low. Simmer until the Chicken is tender, about 40-45 minutes. Halfway through cooking, move the Chicken pieces around and/or turn them over to ensure even cooking.",
//            "Remove the Bay Leaves [3] and Parmesan Rind [1] and discard. Check seasoning and add Salt and Pepper if needed. Garnish with fresh chopped Parsley leaves. Serve over hot cooked Spaghetti or Polenta."
//        ),
//        tags = mapOf(
//            "Italian" to TagType.CUISINE,
//            "Entree" to TagType.COURSE,
//            "Stew" to TagType.TECHNIQUE,
//            "Savory" to TagType.FLAVOUR,
//            "Herby" to TagType.FLAVOUR,
//            "Carnivorous" to TagType.PROTEIN,
//        ),
//        image = Res.drawable.cacciatore,
//        ttt = TTT.TRIED,
//    )
)