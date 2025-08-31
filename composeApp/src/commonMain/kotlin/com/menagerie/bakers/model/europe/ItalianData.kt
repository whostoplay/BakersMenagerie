package com.menagerie.bakers.model.europe

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Pesto
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources._10_strawberries
import bakersmenagerie.composeapp.generated.resources.assassins_pasta
import bakersmenagerie.composeapp.generated.resources.cacciatore
import bakersmenagerie.composeapp.generated.resources.chicken_parmesan
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val italianList = listOf<Recipe>(
    Recipe(
        title = "Pesto Sauce",
        description = "Italian Sauce of Fresh Basil, Mozzarella, Garlic, and Spices.",
        prepTime = Duration.parse("15m"),
        cookTime = Duration.ZERO,
        servings = "1 Batch",
        ingredients = mapOf(
            "basil" to Ingredient(1.0, "bunch of fresh basil"),
            "mozzarella" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Mozzarella Cheese", "hand shredded"),
            "garlic" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Garlic", "Minced"),
            "paprika" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Smoked Paprika"),
            "cayenne" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Cayenne Powder"),
            "salt" to Ingredient("Salt to taste"),
            "oil" to Ingredient("Garlic Olive Oil [as needed for consistency]"),
            "wine" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "White Wine", "Semi-Sweet"),
            "lemon juice" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Lemon Juice"),
            ),
        instructions = listOf(),
        tags = mapOf(
            "Italian" to TagType.CUISINE,
            "Sauce" to TagType.TECHNIQUE,
            "Blended" to TagType.TECHNIQUE,
            "Vegetarian" to TagType.PROTEIN,
            "Tangy" to TagType.FLAVOUR,
        ),
        image = Res.drawable.Pesto,
        ttt = TTT.TRUE,
    ).also { r -> 
        r.instructions = listOf(
            "Shred [${r.getIngr("basil")}] in a blender, slowly adding [${r.getIngr("oil")}] until it blends smooth",
            "Add [${r.getIngr("wine")}] and [${r.getIngr("mozarrella")}] and blend again.",
            "Add in [${r.getIngr("garlic")}], [${r.getIngr("paprika")}], [${r.getIngr("cayenne")}], and [${r.getIngr("lemon juice")}], blend, adding more oil as needed."
        )
    },

    Recipe(
        title = "Chicken Parmesan",
        description = "Chicken Breaded and Pan Fried, slathered in Marinara and Cheese and Baked.",
        prepTime = Duration.parse("20m"),
        cookTime = Duration.parse("40m"),
        servings = "Makes 4 Cutlets",
        ingredients = mapOf(
            "chicken" to Ingredient(2.0, "Large Chicken Breasts"),

            "breading header" to Ingredient("HEADER-Breading"),
            "flour" to Ingredient(DataWithUnit(0.5, Unit.CUP), "flour"),
            "salt" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "salt"),
            "pepper" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Pepper"),
            "eggs" to Ingredient(2.0, "Eggs", "Beaten"),
            "panko" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Panko"),
            "parmesan" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Parmesan", "grated"),

            "finishing header" to Ingredient("HEADER-Finishing"),
            "oil" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Olive Oil"),
            "marinara" to Ingredient(DataWithUnit(24.0, Unit.FLUID_OUNCE), "Marinara Sauce"),
            "mozzarella" to Ingredient(DataWithUnit(1.5, Unit.CUP), "Mozzarella Cheese", "shredded"),
            "basil" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Fresh Basil Leaves", "chopped"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Italian" to TagType.CUISINE,
            "Savory" to TagType.FLAVOUR,
            "Carnivorous" to TagType.PROTEIN,
            "Entree" to TagType.COURSE,
            "Baked" to TagType.TECHNIQUE,
            "Pan Fried" to TagType.TECHNIQUE,
            "Creamy" to TagType.FLAVOUR
        ),
        image = Res.drawable.chicken_parmesan,
        ttt = TTT.TESTED,
    ).also { r ->
        r.instructions = listOf(
            "Heat the Oven to 425F",
            "Slice the [${r.getIngr("chicken")}] in half lengthwise.",
            "Stir together [${r.getIngr("flour")}], [${r.getIngr("salt")}], [${r.getIngr("pepper")}]. In another bowl, Stir together [${r.getIngr("panko")}] and [${r.getIngr("parmesan")}].",
            "Coat Chicken in Flour Mixture, then Beaten Eggs, then Panko-Parm Mixture. Heat [${r.getIngr("oil")}] in a shallow pan and saute the Chicken 3-4 min per side, until Golden Brown",
            "Pour Half the [${r.getIngr("marinara")}] into a 9x13 Casserole Dish. Arrange Cutlets in a single layer. Slather each with the rest of the [${r.getIngr("marinara")}] then cover with [${r.getIngr("mozzarella")}]. Bake for 15 minutes, then Garnish with [${r.getIngr("basil")}] and Serve.",
        )
    },
    
    Recipe(
        title = "Spaghetti all'Assassina | Assassin's Spaghetti",
        description = "Burnt and Spicy Spaghetti in a Rich Tomato Sauce.",
        prepTime = Duration.parse("10m"),
        cookTime = Duration.parse("20m"),
        servings = "Serves 4",
        ingredients = mapOf(
            "water" to Ingredient(DataWithUnit(4.0, Unit.CUP), "water"),
            "tomato puree" to Ingredient(DataWithUnit(28.0, Unit.FLUID_OUNCE), "tomato puree"),
            "tomato paste" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "tomato paste"),
            "salt" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Salt"),
            "oil" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "olive oil"),
            "garlic" to Ingredient(3.0, "garlic cloves"),
            "red pepper flakes" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Red Pepper Flakes"),
            "pasta" to Ingredient(DataWithUnit(16.0, Unit.OUNCE), "Spaghetti"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Vegan" to TagType.PROTEIN,
            "Italian" to TagType.CUISINE,
            "Spicy" to TagType.FLAVOUR,
            "Savory" to TagType.FLAVOUR,
            "Entree" to TagType.COURSE,
            "Pan Fried" to TagType.TECHNIQUE,
            "Burnt" to TagType.FLAVOUR,
        ),
        image = Res.drawable.assassins_pasta,
        ttt = TTT.TESTED,
    ).also { r -> 
        r.instructions = listOf(
            "Add [${r.getIngr("water")}] to a medium saucepan and bring to a boil. Add about 1/3 of the ${r.getIngr("tomato puree") } and all of the [${r.getIngr("tomato paste")}]. " +
                    "Season with [${r.getIngr("salt")}] and reduce heat to low. Keep hot, Set Aside.",
            "In a pan large enough to lay the [${r.getIngr("pasta")}] in a flat layer, heat [${r.getIngr("oil")}].",
            "Add [${r.getIngr("garlic")}], [${r.getIngr("red pepper flakes")}], and cook until fragrant, about 30 seconds.",
            "Add the rest of the [${r.getIngr("tomato puree")}] and season with Salt.",
            "Add the [${r.getIngr("pasta")}] and spread out into a flat layer. Add water as needed to cover the Pasta.",
            "Cook the Pasta, undisturbed, for about 5 minutes. The Sauce should look pretty dry.",
            "Once the Pasta has burnt on the bottom, flip, scraping the burnt bits and covering with more Broth.",
            "Repeat until all the Broth has been absorbed by the Pasta.",
        )
    },
    Recipe(
        title = "Cacio e Pepe",
        description = "A simple yet flavorful Italian pasta dish with Pecorino Romano Cheese and Black Pepper.",
        prepTime = Duration.parse("5m"),
        cookTime = Duration.parse("20m"),
        servings = "Serves 4",
        ingredients = mapOf(
            "pasta" to Ingredient(DataWithUnit(8.0, Unit.OUNCE), "Spaghetti", "may sub Bucatini"),
            "salt" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "salt", "for pasta water"),
            "butter" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Unsalted Butter"),
            "oil" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Extra Virgin Olive Oil"),
            "pepper" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Freshly-Cracked Coarse Black Pepper"),
            "pecorino" to Ingredient(DataWithUnit(1.5, Unit.CUP), "Pecorino Romano", "Finely Freshly-Grated (NOT Parmesan)"),
            "water" to Ingredient(DataWithUnit(8.0, Unit.CUP), "water"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Italian" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Savory" to TagType.FLAVOUR,
            "Spicy" to TagType.FLAVOUR,
            "Creamy" to TagType.FLAVOUR,
            "Vegetarian" to TagType.PROTEIN,
            "Simmered" to TagType.TECHNIQUE,
            "Tossed" to TagType.TECHNIQUE,
        ),
        image = Res.drawable._10_strawberries, // Replace with your image resource
        ttt = TTT.TRIED
    ).also { r -> 
        r.instructions = listOf(
            "Add [${r.getIngr("water")}] to a Dutch oven (or stockpot wide enough to fit Spaghetti). The water will be very shallow because we want it to be very starchy. Cover and bring to a boil. Uncover and stir in [${r.getIngr("salt")}] then add [${r.getIngr("pasta")}]. Cook pasta until barely al dente (usually a few minutes less than package directions), stirring often so the pasta doesn’t stick. See next step to complete while pasta is cooking.",
            "While the pasta is cooking, melt [${r.getIngr("butter")}] with [${r.getIngr("oil")}] in a large skillet over medium heat. Add [${r.getIngr("pepper")}], then cook for one minute. Set aside until pasta is done cooking.",
            "Once pasta is al dente, reserve Pasta Water [.75 Cups], then drain pasta in a colander and set aside.",
            "Slowly whisk in [.5 Cups] reserved Pasta Water into the Butter off heat. Let stand 3 minutes.",
            "Gradually whisk [${r.getIngr("pecorino")}] into Butter water a little at a time until combined. Turn heat to LOW and whisk constantly until Cheese is completely melted and smooth.",
            "Add half of the Pasta to the skillet and stir to coat. Add remaining Pasta and toss until evenly combined, adding additional pasta water if needed to loosen pasta.",
            "Taste, and season with extra Salt and Pepper if desired. Serve warm."
        )
    },
    Recipe(
        title = "Chicken Cacciatore",
        description = "A hearty Italian stew with bone-in Chicken Thighs, Mushrooms, Onions, and Bell Peppers in a rich Tomato and Wine sauce.",
        prepTime = Duration.parse("20m"),
        cookTime = Duration.parse("45m"),
        servings = "Serves 4-6",
        ingredients = mapOf(
            "chicken" to Ingredient(DataWithUnit(3.0, Unit.POUND), "Bone-in, Skin-on Chicken Thighs", "about 8"),
            "oil" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Olive Oil"),
            "salt" to Ingredient("Salt"),
            "pepper" to Ingredient("Pepper"),
            "onion" to Ingredient(1.0, "Large Onion", "finely chopped"),
            "mushrooms" to Ingredient(DataWithUnit(8.0, Unit.OUNCE), "Fresh Mushrooms", "sliced"),
            "garlic" to Ingredient("3 Cloves Garlic, minced"),
            "pepper flakes" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Crushed Red Pepper Flakes", "optional - more or less to taste"),
            "flour" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "All-Purpose Flour"),
            "wine" to Ingredient(DataWithUnit(1.0, Unit.CUP), "Dry White Wine"),
            "tomatoes" to Ingredient(DataWithUnit(14.5, Unit.FLUID_OUNCE), "Canned Diced Tomatoes", "do not drain"),
            "tomato paste" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Tomato Paste"),
            "bay leaf" to Ingredient(3.0, "Bay Leaves"),
            "parmesan" to Ingredient(1.0, "Small Parmesan Rind"),
            "thyme" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Dried Thyme"),
            "oregano" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Dried Oregano"),
            "bell pepper" to Ingredient(1.0, "Large Red Bell Pepper", "ribs and seeds removed, chopped")
        ),
        instructions = listOf(),
        tags = mapOf(
            "Italian" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Stew" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
            "Herby" to TagType.FLAVOUR,
            "Carnivorous" to TagType.PROTEIN,
        ),
        image = Res.drawable.cacciatore,
        ttt = TTT.TRIED,
    ).also { r -> 
        r.instructions = listOf(
            "Heat a large Dutch oven or skillet over medium heat. Add the [${r.getIngr("oil")}].",
            "Season the Chicken pieces with salt and pepper. Add half the Chicken and Cook, skin side down, until crisp and browned.",
            "Turn the pieces over and Cook another 5 minutes. Remove to a plate and continue Browning in small batches until all Chicken is browned. Reserve [1 Tbsp] of the drippings in the pan.",
            "Add the [${r.getIngr("onion")}], [${r.getIngr("mushrooms")}] and a pinch of Salt to the pan with the reserved drippings. Cook over medium-high heat until the vegetables begin to brown and the moisture evaporates.",
            "Add the [${r.getIngr("garlic")}] and [${r.getIngr("pepper flakes")}] to the pan and sauté until fragrant, about 30 seconds. Stir in the [${r.getIngr("flour")}] and continuing Cooking and stirring for 1 more minute.",
            "Add the [${r.getIngr("wine")}], [${r.getIngr("tomatoes")}], [${r.getIngr("tomato paste")}], [${r.getIngr("bay leaf")}], [${r.getIngr("parmesan")}], [${r.getIngr("thyme")}], [${r.getIngr("oregano")}] and [${r.getIngr("bell pepper")}].",
            "Remove the skin from the Chicken and discard. Add the skinless Chicken pieces to the pan, pressing them down into the sauce so they are covered. ",
            "Bring to a boil, cover and reduce the heat to low. Simmer until the Chicken is tender, about 40-45 minutes. Halfway through cooking, move the Chicken pieces around and/or turn them over to ensure even cooking.",
            "Remove the bay leaves and parmesan rind and discard. Check seasoning and add Salt and Pepper if needed. Garnish with fresh chopped Parsley leaves. Serve over hot cooked Spaghetti or Polenta."
        )
    }
)
