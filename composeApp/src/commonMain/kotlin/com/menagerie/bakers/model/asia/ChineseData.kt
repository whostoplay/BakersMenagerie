package com.menagerie.bakers.model.asia

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources._10_strawberries
import bakersmenagerie.composeapp.generated.resources.almond_chicken
import bakersmenagerie.composeapp.generated.resources.burnt_garlic_chicken
import bakersmenagerie.composeapp.generated.resources.chilli_chicken
import bakersmenagerie.composeapp.generated.resources.kung_pao
import bakersmenagerie.composeapp.generated.resources.orange_chicken
import bakersmenagerie.composeapp.generated.resources.san_bei_ji
import bakersmenagerie.composeapp.generated.resources.sesame
import bakersmenagerie.composeapp.generated.resources.taiwanese_popcorn_chicken
import bakersmenagerie.composeapp.generated.resources.tso
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val chineseList = listOf<Recipe>(
    Recipe(
        title = "Sweet & Sour Noodle Bowl",
        description = "Chinese Stir Fried Noodle Bowl with a Spicy Sweet & Sour Sauce.",
        prepTime = Duration.parse("10m"),
        cookTime = Duration.parse("15m"),
        servings = "3 Noodle Bowls",
        ingredients = mapOf(
            "pasta" to Ingredient(DataWithUnit(1.0, Unit.POUND), "Wheat Noodles", "cooked and drained"),
            "vinegar" to Ingredient(DataWithUnit(0.75, Unit.CUP), "Rice Wine Vinegar"),
            "honey" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Honey"),
            "soy sauce" to Ingredient(DataWithUnit(1.0/3.0, Unit.CUP), "Soy Sauce"),
            "sauce sesame oil" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Sesame Oil", "sauce"),
            "pepper cooking sesame oil" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Sesame Oil", "for cooking peppers"),
            "lime juice" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Lime Juice"),
            "chili-garlic sauce" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Chili-Garlic Sauce"),
            "ground ginger" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), DataWithUnit(2.0, Unit.TEASPOON), "Ground Ginger", "to taste"),
            "bell pepper" to Ingredient(1.0, "large Red Bell Pepper", "trimmed, seeded, and sliced into thin strips"),
            "scallions" to Ingredient(DataWithUnit(1.0/3.0, Unit.CUP), "Scallions", "about 4, trimmed and sliced into thin rounds, plus more for garnishing"),
            "cilantro" to Ingredient(DataWithUnit(0.25, Unit.CUP), "fresh Cilantro Leaves", "finely minced"),
            "sesame seeds" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Sesame Seeds", "toasted if desired, optional for garnishing"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Chinese" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Stir Fried" to TagType.TECHNIQUE,
            "Spicy" to TagType.FLAVOUR,
            "Sweet" to TagType.FLAVOUR,
            "Sour" to TagType.FLAVOUR,
            "Savory" to TagType.FLAVOUR,
            "Vegetarian" to TagType.PROTEIN
        ),
        image = Res.drawable._10_strawberries,
        ttt = TTT.TESTED
    ).also { r ->
        r.instructions = listOf(
            "Cook Wheat Noodles. Drain and set aside.",
            "Add [${r.getIngr("vinegar")}], [${r.getIngr("honey")}], [${r.getIngr("soy sauce")}], [${r.getIngr("sesame oil")}], [${r.getIngr("lime juice")}], ${r.getIngr("chili-garlic sauce")}, and [${r.getIngr("ginger")}] to a bowl and whisk to combine. Set aside.",
            "In a skillet, add [${r.getIngr("pepper cooking sesame oil")}], [${r.getIngr("bell pepper")}], and cook until peppers are soft, about 5 minutes.",
            "Add the cooked Noodles, Sauce, and cook for about 2 minutes or warmed through. Toss Often until most of the sauce is absorbed.",
            "Garnish with Cilantro, Sesame Seeds, Scallions. Serve",
        )
    },

    Recipe(
        title = "General Tso's",
        description = "Chinese Crispy, Spicy, and Savory fried and sauced Chicken",
        prepTime = Duration.parse("15m"),
        cookTime = Duration.parse("15m"),
        servings = "Serves 4",
        ingredients = mapOf(
            "sauce header" to Ingredient("HEADER-Sauce/Marinade"),
            "soy sauce" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Soy Sauce"),
            "hoisin" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Hoisin"),
            "rice vinegar" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Rice Vinegar"),
            "chili paste" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Chili Paste"),
            "sesame oil" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Sesame Oil"),
            "brown sugar" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Brown Sugar"),
            "sauce cornstarch" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Cornstarch"),
            "broth" to Ingredient(DataWithUnit(0.75, Unit.CUP), "Chicken Broth"),

            "protein header" to Ingredient("HEADER-Protein"),
            "protein" to Ingredient(DataWithUnit(600.0, Unit.GRAM), "Protein", "cut into bite sized pieces"),
            "ginger" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Ginger"),
            "garlic" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Garlic"),
            "protein cornstarch" to Ingredient(DataWithUnit(1.0, Unit.CUP), "Cornstarch"),
            "fry oil" to Ingredient(DataWithUnit(1.5, Unit.CUP), "Oil", "for frying"),

            "stirfry header" to Ingredient("HEADER-Stir Fry Sauce"),
            "stirfry oil" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Oil"),
            "stirfry ginger" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Ginger"),
            "stirfry garlic" to Ingredient(2.0, "Cloves Garlic"),
            "stirfry chili flakes" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Red Chili Flakes"),

            "garnish header" to Ingredient("HEADER-Garnishes"),
            "sesame seeds" to Ingredient("Sesame Seeds"),
            "scallions" to Ingredient("Scallions"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Chinese" to TagType.CUISINE,
            "Stir Fried" to TagType.TECHNIQUE,
            "Entree" to TagType.COURSE,
            "Savory" to TagType.FLAVOUR,
            "Spicy" to TagType.FLAVOUR,
            "Adaptable" to TagType.PROTEIN,
            "Deep Fried" to TagType.TECHNIQUE,
        ),
        image = Res.drawable.tso,
        ttt = TTT.TRIED,
    ).also { r -> 
        r.instructions = listOf(
            "HEADER-Marinade and Sauce",
            "Mix [${r.getIngr("soy sauce")}], [${r.getIngr("hoisin")}], [${r.getIngr("rice vinegar")}], [${r.getIngr("chili paste")}], and [${r.getIngr("sesame oil")}].",
            "Take [2 Tbsp] of the Marinade to mix with the Protein. Add the [${r.getIngr("ginger")}] and [${r.getIngr("garlic")}] and Marinate for 30 minutes.",
            "For the rest of the Sauce, add [${r.getIngr("brown sugar")}] and [${r.getIngr("sauce cornstarch")}]. Mix, and then add [${r.getIngr("broth")}]",

            "HEADER-Protein Fry",
            "Add [${r.getIngr("protein cornstarch")}] into the Marinade and toss to coat. Make sure to separate and fully coat each piece." +
                    " Shake off the excess.",
            "Heat Oil to 350F",
            "Fry Protein until cooked through, and golden brown on the outside",

            "HEADER-Stir Fry",
            "Heat [${r.getIngr("stirfry oil")}] in a wok. Add [${r.getIngr("stirfry ginger")}], [${r.getIngr("stirfry garlic")}], and [${r.getIngr("stirfry chili flakes")}].",
            "Add Sauce and bring to a simmer. Stir until it thickens slightly, then add Protein and toss to coat.",
        )
    },

    Recipe(
        title = "Sesame Chicken",
        description = "Chinese Deep Fried and Sauce Coated Savory Chicken with lots of Sesame.",
        prepTime = Duration.parse("10m"),
        cookTime = Duration.parse("20m"),
        servings = "Serves 5",
        ingredients = mapOf(
            "marinade" to Ingredient("HEADER-Marinade"),
            "egg whites" to Ingredient(1.0, "Egg Whites"),
            "dark soy" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Dark Soy"),
            "shaoxing" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Shaoxing"),
            "vodka" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Eighty Proof Vodka"),
            "baking soda" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Baking Soda"),
            "cornstarch" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Cornstarch"),
            "protein" to Ingredient(DataWithUnit(1.0, Unit.POUND), "Protein of Choice", "cut into bite sized pieces"),

            "coating heading" to Ingredient("HEADER-Coating"),
            "flour" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Flour"),
            "coating cornstarch" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Cornstarch"),
            "baking powder" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Baking Powder"),
            "salt" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Salt"),

            "sauce header" to Ingredient("HEADER-Sauce"),
            "sauce dark soy" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Dark Soy"),
            "sauce shaoxing" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Shaoxing"),
            "sauce vinegar" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Rice Vinegar"),
            "stock" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Stock"),
            "sugar" to Ingredient(DataWithUnit(5.0, Unit.TABLESPOON), "Sugar"),
            "sesame oil" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Sesame Oil"),
            "sauce cornstarch" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Cornstarch"),
            "sauce oil" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Oil"),
            "sauce garlic" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Garlic", "Minced"),
            "sauce ginger" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Ginger", "Minced"),
            "sauce scallions" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Scallion", "Minced"),
            "sauce sesame seeds" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Sesame Seeds"),

            "finish header" to Ingredient("HEADER-Finishing"),
            "finish oil" to Ingredient("Oil", "for deep frying"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Savory" to TagType.FLAVOUR,
            "Chinese" to TagType.CUISINE,
            "Stir Fried" to TagType.TECHNIQUE,
            "Entree" to TagType.COURSE,
            "Deep Fried" to TagType.TECHNIQUE,
            "Adaptable" to TagType.PROTEIN,
            "Sweet" to TagType.FLAVOUR,
            "Garlic" to TagType.FLAVOUR,
            "Ginger" to TagType.FLAVOUR,
            "Nutty" to TagType.FLAVOUR
        ),
        image = Res.drawable.sesame,
        ttt = TTT.TRIED
    ).also { r ->
        r.instructions = listOf(
            "HEADER-Marinade",
            "In a medium bowl, beat [${r.getIngr("egg whites")}] until foamy. Add [${r.getIngr("dark soy")}], [${r.getIngr("shaoxing")}], and [${r.getIngr("vodka")}].",
            "Reserve Half of this Mixture.",
            "To the other half, add [${r.getIngr("baking soda")}] and [${r.getIngr("cornstarch")}]. Add [${r.getIngr("protein")}] and coat thoroughly. Cover and Set Aside.",

            "HEADER-Coating",
            "Combine [${r.getIngr("flour")}], [${r.getIngr("coating cornstarch")}], [${r.getIngr("baking powder")}], and [${r.getIngr("salt")}]. Add the reserved Half of the Marinade." +
                    " Expect Coarse, Mealy clumps.",
            "At this point, begin Heating the Deep Frying Oil, about 350F.",

            "HEADER-Sauce",
            "Combine [${r.getIngr("sauce dark soy")}], [${r.getIngr("sauce shaoxing")}], [${r.getIngr("sauce vinegar")}], [${r.getIngr("stock")}], [${r.getIngr("sugar")}], [${r.getIngr("sesame oil")}], and [${r.getIngr("sauce cornstarch")}]." +
                    " Set Aside.",
            "Combine [${r.getIngr("sauce oil")}], [${r.getIngr("sauce garlic")}], [${r.getIngr("sauce ginger")}], and [${r.getIngr("sauce scallions")}] in a Wok over medium. Cook for about 3 minutes.",
            "Add the Sauce, Stirring until it begins to thicken, about 1 minute, then remove from heat.",

            "HEADER-Fry",
            "Once the Oil is heated, begin coating the Protein. One at a time, toss thoroughly to coat in the Dry Mixture.",
            "Deep Fry in Batches until cooked through and golden brown.",
            "Once all the Protein has finished, add it to the Wok and return the heat. Toss everything and heat.",
        )
    },

    Recipe(
        title = "Kung Pao Chicken",
        description = "Spicy Chinese stir fry Chicken with Peanuts and Sichuan Peppercorns.",
        prepTime = Duration.parse("8h"),
        cookTime = Duration.parse("20m"),
        ingredients = mapOf(
            "sauce header" to Ingredient("HEADER-Sauce"),
            "sugar" to Ingredient(DataWithUnit(2.5, Unit.TABLESPOON), "Sugar"),
            "cornstarch" to Ingredient(DataWithUnit(1.5, Unit.TEASPOON), "Corn Starch"),
            "soy sauce" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Soy Sauce"),
            "dark soy sauce" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Dark Soy Sauce"),
            "black vinegar" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Chinese Black Vinegar"),
            "stock" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Stock"),
            "water" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Water"),
            "shaoxing" to Ingredient(DataWithUnit(2.5, Unit.TABLESPOON), "Shaoxing Wine"),

            "marinade header" to Ingredient("HEADER-Marinade"),
            "protein" to Ingredient(DataWithUnit(2.0, Unit.POUND), "Protein of Choice", "bite sized (Originally Chicken)"),
            "protein cornstarch" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Corn Starch"),
            "white pepper" to Ingredient(DataWithUnit(0.125, Unit.TEASPOON), "White Pepper"),
            "protein soy sauce" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Soy Sauce"),
            "protein shaoxing" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Shaoxing Wine"),

            "stirfry header" to Ingredient("HEADER-Stir Fry"),
            "stirfry oil" to Ingredient(DataWithUnit(3.5, Unit.TABLESPOON), "Vegetable Oil"),
            "peanuts" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Raw Peanuts"),
            "chiles" to Ingredient(8.0, "Chilies", "dried"),
            "scallions" to Ingredient(3.0, "Scallions"),
            "ginger" to Ingredient(1.0, "inch knob Ginger", "Minced"),
            "garlic" to Ingredient(8.0, "Cloves Garlic", "Minced"),
            "pepper" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Sichuan Peppercorn", "Ground"),

            "garnish header" to Ingredient("HEADER-Garnish"),
            "garnish scallions" to Ingredient("Additional Sliced Scallion"),
            "garnish peanuts" to Ingredient("Additional Peanuts, Crushed"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Chinese" to TagType.CUISINE,
            "Entree" to TagType.CUISINE,
            "Spicy" to TagType.FLAVOUR,
            "Nutty" to TagType.FLAVOUR,
            "Stir Fried" to TagType.TECHNIQUE,
            "Adaptable" to TagType.PROTEIN,
            "Savory" to TagType.FLAVOUR,
        ),
        image = Res.drawable.kung_pao,
        servings = "Serves 4",
        ttt = TTT.TESTED
    ).also{ r -> 
        r.instructions = listOf(
            "HEADER-Sauce",
            "Combine all ingredients in a bowl and Set Aside.",

            "HEADER-Stir Fry",
            "Combine [${r.getIngr("protein")}] with [${r.getIngr("protein cornstarch")}], [${r.getIngr("white pepper")}], and toss to coat. Add [${r.getIngr("protein soy sauce")}], [${r.getIngr("protein shaoxing")}], mix and let Marinate overnight.",
            "Heat [${r.getIngr("stirfry oil")}] in a Wok. Add Peanuts, Stir Frying until Golden, about 40 seconds. Remove and Set Aside.",
            "Add [${r.getIngr("chiles")}] to the Wok, Fry until crispy, about 30 seconds. Remove and Set Aside.",
            "Fry the Protein in Batches until Golden Brown and cooked through, about 3 minutes per batch. Remove and Set Aside.",
            "Add [${r.getIngr("scallions")}], frying for about 20 seconds. Add [${r.getIngr("ginger")}], then [${r.getIngr("garlic")}], then [${r.getIngr("pepper")}]. Return other ingredients" +
                    " and fry for about 30 seconds.",
            "Add the Sauce and cook until thickened. Serve with Crushed Peanuts and Scallions.",
        )
    },

    Recipe(
        title = "Orange Chicken",
        description = "Another American-Chinese dish. This time, bits of battered and fried Chicken are served with a Orange-Soy glaze.",
        prepTime = Duration.parse("15m"),
        cookTime = Duration.parse("20m"),
        servings = "Serves 5",
        ingredients = mapOf(
            "protein header" to Ingredient("HEADER-Protein"),
            "protein" to Ingredient(DataWithUnit(2.0, Unit.POUND), "Protein", "bite-sized"),
            "eggs" to Ingredient(3.0, "Eggs", "whisked"),
            "cornstarch" to Ingredient(DataWithUnit(1.0/3.0, Unit.CUP), "Cornstarch"),
            "flour" to Ingredient(DataWithUnit(1.0/3.0, Unit.CUP), "Flour"),
            "salt" to Ingredient("Salt"),
            "frying oil" to Ingredient("Oil For Frying"),

            "orange sauce header" to Ingredient("HEADER-Orange Sauce"),
            "orange juice" to Ingredient(DataWithUnit(1.0, Unit.CUP), "Orange Juice"),
            "sugar" to Ingredient(DataWithUnit(1.0/3.0, Unit.CUP), "Sugar"),
            "rice vinegar" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Rice Vinegar"),
            "soy sauce" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Soy Sauce"),
            "orange zest" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Orange Zest", "grated"),
            "chili flakes" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Red Chili Flakes"),
            "garlic powder" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Garlic Powder"),
            "ginger" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Ginger"),
            "sauce cornstarch" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Cornstarch"),
            "water" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "water"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "American" to TagType.CUISINE,
            "Adaptable" to TagType.PROTEIN,
            "Chinese" to TagType.CUISINE,
            "Stir Fried" to TagType.TECHNIQUE,
            "Deep Fried" to TagType.TECHNIQUE,
            "Sweet" to TagType.FLAVOUR,
            "Savory" to TagType.FLAVOUR,
        ),
        image = Res.drawable.orange_chicken,
        ttt = TTT.TRIED
    ).also{ r -> 
        r.instructions = listOf(
            "HEADER-Orange Sauce",
            "Add [${r.getIngr("orange juice")}], [${r.getIngr("sugar")}], [${r.getIngr("rice vinegar")}], [${r.getIngr("soy sauce")}], [${r.getIngr("ginger")}], [${r.getIngr("garlic powder")}], and [${r.getIngr("chili flakes")}] to a pot." +
                    " Heat over medium for about 3 minutes",
            "Combine [${r.getIngr("sauce cornstarch")}] with [${r.getIngr("water")}] to form a paste. Add to Sauce and stir until it thickens. Remove from heat and add [${r.getIngr("orange zest")}].",

            "HEADER-Stir Fry",
            "Heat Oil to 350\u00b0F",
            "Mix [${r.getIngr("flour")}] and [${r.getIngr("cornstarch")}] in a shallow bowl with Salt.",
            "Dredge Protein in Eggs, then Flour Mixture.",
            "Fry Protein in Batches until Golden Brown and Cooked through",
            "Toss Protein in Orange Sauce and Serve",
        )
    },

    Recipe(
        title = "San Bei Ji | Three Cup Chicken",
        description = "Chinese Chicken dish cooked in a 3 Cup Mixture of Soy, Kecap, Shaoxing Wine, and Basil.",
        prepTime = Duration.parse("10m"),
        cookTime = Duration.parse("15m"),
        servings = "Serves 3",
        ingredients = mapOf(
            "protein" to Ingredient(DataWithUnit(1.0, Unit.POUND), "Protein of Choice"),
            "baking soda" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Baking Soda"),
            "sesame oil" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Toasted Sesame Oil"),
            "ginger" to Ingredient(2.0, "inch Piece of Ginger", "Grated"),
            "garlic" to Ingredient(6.0, "Cloves Garlic"),
            "soy sauce" to Ingredient(DataWithUnit(1.5, Unit.TABLESPOON), "Soy Sauce"),
            "kecap manis" to Ingredient(DataWithUnit(1.5, Unit.TABLESPOON), "Kecap Manis"),
            "shaoxing" to Ingredient(DataWithUnit(1.5, Unit.TABLESPOON), "Shaoxing Wine"),
            "basil" to Ingredient(1.0, "Bunch Thai Basil"),
        ),
        instructions = listOf(
        ),
        tags = mapOf(
            "Chinese" to TagType.CUISINE,
            "Stir Fried" to TagType.TECHNIQUE,
            "Entree" to TagType.COURSE,
            "Savory" to TagType.FLAVOUR,
            "Adaptable" to TagType.PROTEIN,
        ),
        image = Res.drawable.san_bei_ji,
        ttt = TTT.TESTED,
        linkedRecipes = listOf(
            kecapManis //Kecap
        ),
    ).also{ r ->
        r.instructions = listOf(
            "Cut the Protein into Bite Sized Pieces. Rub with [${r.getIngr("baking soda")}] and Set aside for 10 minutes.",
            "Heat a opt on High with the [${r.getIngr("sesame oil")}]. Add the [${r.getIngr("ginger")}], [${r.getIngr("garlic")}], and fry until Aromatic.",
            "Add in the Protein and toss.",
            "Add the [${r.getIngr("soy sauce")}], [${r.getIngr("kecap manis")}], [${r.getIngr("shaoxing")}] and stir. Cover and lower the heat. Simmer for 5-10 minutes or cooked through.",
            "Toss with the [${r.getIngr("basil")}] and Serve.",
        )
    },

    Recipe(
        title = "Taiwanese Fried Chicken",
        description = "Crispy and flavorful Taiwanese fried chicken, marinated in aromatic spices and fried to golden perfection.",
        prepTime = Duration.parse("2h 15m"), // 2 hours marinade + 15 mins prep
        cookTime = Duration.parse("15m"),
        servings = "Serves 4",
        ingredients = mapOf(
            "chicken header" to Ingredient("HEADER-Chicken & Marinade"),
            "chicken" to Ingredient(DataWithUnit(1.0, Unit.POUND), "Chicken Thighs", "boneless, skinless; cut into 1-inch/2.5cm pieces"),
            "garlic" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Garlic", "minced"),
            "soy sauce" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Light Soy Sauce"),
            "shaoxing" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Shaoxing Wine"),
            "sugar" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Sugar"),
            "five spice" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Five Spice Powder"),
            "white pepper" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "White Pepper"),
            "salt" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Salt"),

            "batter header" to Ingredient("HEADER-Batter"),
            "flour" to Ingredient(DataWithUnit(0.25, Unit.CUP), "All Purpose Flour"),
            "water" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Water"),
            "starch" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Sweet Potato Starch"),
            "baking powder" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Baking Powder"),
            "batter salt" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Salt"),
            "batter pepper" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "White Pepper"),

            "finishing header" to Ingredient("HEADER-Finishing"),
            "basil" to Ingredient(20.0, 25.0, "Thai Basil Leaves", "optional"),
            "oil" to Ingredient("Vegetable Oil", "can substitute canola oil, peanut oil, or any other frying oil of choice"),
            "finishing starch" to Ingredient(DataWithUnit(1.0, Unit.CUP), "Sweet Potato Starch"),
            "finishing pepper" to Ingredient("Salt and White Pepper", "to taste")
        ),
        instructions = listOf(),
        tags = mapOf(
            "Taiwanese" to TagType.CUISINE,
            "Chinese" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Deep Fried" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
            "Spicy" to TagType.FLAVOUR,
            "Garlic" to TagType.FLAVOUR,
            "Carnivorous" to TagType.PROTEIN,
            "Herby" to TagType.FLAVOUR,
        ),
        image = Res.drawable.taiwanese_popcorn_chicken,
        ttt = TTT.TRIED
    ).also{ r -> 
        r.instructions = listOf(
            "HEADER-Marinade",
            "In a medium bowl, combine the [${r.getIngr("chicken")}] with the [${r.getIngr("garlic")}], [${r.getIngr("soy sauce")}], [${r.getIngr("shaoxing")}], [${r.getIngr("sugar")}], [${r.getIngr("five spice")}], [${r.getIngr("white pepper")}], and $[${r.getIngr("salt")}]. Cover and marinate in the refrigerator for at least 2 hours, or ideally overnight.",

            "HEADER-Batter",
            "Make the batter just before frying. In a medium bowl, combine the [${r.getIngr("flour")}], [${r.getIngr("water")}], [${r.getIngr("starch")}], [${r.getIngr("baking powder")}], [${r.getIngr("batter salt")}], and [${r.getIngr("batter pepper")}]. Toss this batter mixture into the marinated Chicken.",

            "HEADER-Basil (Optional)",
            "If using, wash the [${r.getIngr("basil")}], and run them through a salad spinner to dry them. Thoroughly pat them dry on a kitchen towel to get rid of any lingering moisture (or it may cause splattering in the frying oil). Set aside.",

            "HEADER-First Fry",
            "Add 2 inches of Vegetable Oil to a medium pot, and bring it to 350°F/175°C over medium heat. You may need to adjust the heat to keep the oil temperature at 350°F/175°C during frying.",
            "First, fry the Basil Leaves until they turn a dark green color. Strain them out and set aside. ",
            "Coat each piece of battered Chicken in [${r.getIngr("finishing starch")}], and immediately lower it into the 350°F/175°C oil in batches (about a quarter to a third of the Chicken per batch). Do not coat the Chicken ahead of time, or the coating will become soggy. Fry for 1 minute. Remove the Chicken from the oil, set aside, and continue frying subsequent batches, for 1 minute for each batch.",

            "HEADER-Second Fry",
            "Now it’s time for the second fry. With the temperature still at 350°F/175°C, fry the batches again (in the same order you initially fried them in)—this time, for 2 minutes, until the pieces float to the surface and are crispy.",

            "HEADER-Finish & Serve",
            "Once the second fry is done, sprinkle with [${r.getIngr("finishing pepper")}] to taste, and serve with the Thai Basil Leaves, if using."
        )
    },

    Recipe(
        title = "Schezwan Burnt Garlic Chicken",
        description = "Crispy Chicken pieces tossed in a spicy Schezwan burnt Garlic sauce with colorful Bell Peppers and Scallions.",
        prepTime = Duration.parse("2h 15m"), // 1-2 hours marinade + 15 mins prep
        cookTime = Duration.parse("20m"),
        servings = "Serves 3",
        ingredients = mapOf(
            "protein header" to Ingredient("HEADER-Protein & Marination"),
            "protein" to Ingredient(DataWithUnit(250.0, Unit.GRAM), "Protein of Choice", "originally boneless chicken"),
            "soy sauce" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), DataWithUnit(3.0, Unit.TABLESPOON), "Soy Sauce", "for marination"),
            "chili sauce" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Green Chilli Sauce", "for marination"),
            "pepper" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Black Pepper", "for marination"),
            "salt" to Ingredient("Salt", "for marination"),
            "egg" to Ingredient(1.0, "Eggs"),
            "cornstarch" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Cornstarch"),
            "flour" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Flour"),

            "garlic oil header" to Ingredient("HEADER-Garlic Oil"),
            "garlic" to Ingredient(5.0, "cloves Garlic"),
            "chiles" to Ingredient(4.0, "Red Whole Chilies"),
            "oil" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "High Heat Oil"),

            "sauce header" to Ingredient("HEADER-Sauce"),
            "sauce garlic" to Ingredient(10.0, "Cloves Garlic", ",finely chopped"),
            "onions" to Ingredient(1.0, "Onions", "chopped"),
            "ginger" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Ginger", "finely chopped"),
            "sauce chiles" to Ingredient(1.0, "Green Chile"),
            "chutney" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Schezwan Chutney"),
            "sauce soy sauce" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Soy Sauce"),
            "vinegar" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Vinegar"),
            "sugar" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Sugar"),
            "cornflour" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Cornflour"),
            "water" to Ingredient(DataWithUnit(1.0, Unit.CUP), "water"),
            "red chili sauce" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Red Chili Sauce"),
            "green chili sauce" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Green Chili Sauce"),

            "stirfry header" to Ingredient("HEADER-Stir Fry"),
            "scallions" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Scallions", "greens"),
            "scallion bulbs" to Ingredient("Scallions", "bulbs, halved"),
            "red bell pepper" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Red Bell Pepper", "cubed"),
            "green bell pepper" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Green Bell Pepper", "cubed"),
            "yellow bell pepper" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Yellow Bell Pepper", "cubed"),
            "stirfry pepper" to Ingredient(DataWithUnit(0.125, Unit.TEASPOON), "Black Pepper"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Chinese" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Deep Fried" to TagType.TECHNIQUE,
            "Stir Fried" to TagType.TECHNIQUE,
            "Spicy" to TagType.FLAVOUR,
            "Garlic" to TagType.FLAVOUR,
            "Savory" to TagType.FLAVOUR,
            "Adaptable" to TagType.PROTEIN,
        ),
        image = Res.drawable.burnt_garlic_chicken,
        ttt = TTT.TRIED,
    ).also{ r -> 
        r.instructions = listOf(
            "HEADER-Marination",
            "Chop [${r.getIngr("protein")}] into thick pieces and marinate with [${r.getIngr("soy sauce")}], [${r.getIngr("chili sauce")}], [${r.getIngr("pepper")}], and [${r.getIngr("salt")}] for 1-2 hours.",

            "HEADER-Fry Protein",
            "In a kadhai, heat sufficient Oil for deep frying.",
            "In the marinated Protein, add beaten [${r.getIngr("egg")}], [${r.getIngr("cornstarch")}], and [${r.getIngr("flour")}]. Mix well.",
            "Drop few Protein pieces in hot Oil and deep fry them in batches until they turn golden brown in color.",
            "Drain on an absorbent paper and keep aside.",

            "HEADER-Burnt Garlic Oil",
            "In a wok, add Oil, and [${r.getIngr("garlic")}] and [${r.getIngr("chiles")}].",
            "Once the Garlic and Chilies turn dark in color, off the gas. Drain and discard the Chilies and Garlic.",

            "HEADER-Make Sauce",
            "Now in the same wok or nonstick deep pan, add chopped [${r.getIngr("ginger")}] and [${r.getIngr("sauce garlic")}] in the prepared Garlic Chile Oil.",
            "Fry for a minute or two, add [${r.getIngr("onions")}] and fry for a minute again until translucent.",
            "Now add [${r.getIngr("chutney")}], salt, [${r.getIngr("stirfry pepper")}], [${r.getIngr("vinegar")}], [${r.getIngr("sauce soy sauce")}], [${r.getIngr("red chili sauce")}], [${r.getIngr("green chili sauce")}], and [${r.getIngr("sugar")}].",
            "In a small bowl, dilute [${r.getIngr("cornflour")}] in [${r.getIngr("water")}] and add to the gravy.",
            "Once the gravy thickens, add Protein, scallion bulbs, [${r.getIngr("sauce chiles")}], [${r.getIngr("red bell pepper")}], [${r.getIngr("green bell pepper")}], and [${r.getIngr("yellow bell pepper")}]. Adjust the seasonings like Salt and Pepper and adjust the sauces too if needed.",

            "HEADER-Finish & Serve",
            "Garnish with chopped [${r.getIngr("scallions")}]. Transfer to serving dish or bowl, serve hot immediately."
        )
    },

    Recipe(
        title = "Chilli Chicken",
        description = "Crispy fried Chicken pieces coated in a spicy and tangy sauce with Green Peppers and Onions.",
        prepTime = Duration.parse("1h 30m"), // Includes marinade time
        cookTime = Duration.parse("20m"),
        servings = "Serves 4",
        ingredients = mapOf(
            "chicken" to Ingredient(DataWithUnit(1.5, Unit.POUND), "Boneless Chicken Thighs"),
            "pepper" to Ingredient(0.5, "Green Pepper"),
            "onion" to Ingredient(0.5, "Onions"),
            "veg mix" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Garlic-Ginger-Onion Mix", "reserved from marinade"),

            "marinade header" to Ingredient("HEADER-Chicken Marinade"),
            "marinade onion" to Ingredient(0.5, "Onions"),
            "ginger" to Ingredient(4.0, "Ginger slices"),
            "garlic" to Ingredient(3.0, "Garlic cloves"),
            "black pepper" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Black Pepper"),
            "chili powder" to Ingredient(DataWithUnit(0.5, Unit.TABLESPOON), "Chili Powder"),
            "soy sauce" to Ingredient(DataWithUnit(1.5, Unit.TABLESPOON), "Soy Sauce"),
            "water" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), DataWithUnit(4.0, Unit.TABLESPOON), "Water"),
            "cornstarch" to Ingredient(DataWithUnit(6.0, Unit.TABLESPOON), DataWithUnit(7.0, Unit.TABLESPOON), "Corn Starch", "mix this in with the Chicken after marinating, right before deep frying"),

            "sauce header" to Ingredient("HEADER-Sauce"),
            "green chiles" to Ingredient(6.0, "Thai Green Chilis"),
            "kecap manis" to Ingredient(DataWithUnit(1.5, Unit.TABLESPOON), "Kecap Manis"),
            "sauce soy sauce" to Ingredient(DataWithUnit(2.5, Unit.TABLESPOON), "Soy Sauce"),
            "rice vinegar" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Rice Vinegar"),
            "honey" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Honey"),
            "sauce cornstarch" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Corn Starch"),
            "sauce cornstarch water" to Ingredient(DataWithUnit(4.0, Unit.TEASPOON), "water"),
            "sauce chili powder" to Ingredient(DataWithUnit(1.5, Unit.TEASPOON), "Chili Powder"),
            "sauce water" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Water")
        ),
        instructions = listOf(),
        tags = mapOf(
            "Chinese-Indian" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Fried" to TagType.TECHNIQUE,
            "Spicy" to TagType.FLAVOUR,
            "Savory" to TagType.FLAVOUR,
            "Carnivorous" to TagType.PROTEIN,
        ),
        image = Res.drawable.chilli_chicken,
        linkedRecipes = listOf(
            kecapManis
        ),
        ttt = TTT.TRUE
    ).also{ r -> 
        r.instructions = listOf(
            "HEADER-Prep",
            "With a food processor, Blitz the [${r.getIngr("ginger")}], [${r.getIngr("garlic")}] and [${r.getIngr("marinade onion")}] until it is a fine paste. Reserve 2 tablespoons of this for Browning the [${r.getIngr("onion")}] and [${r.getIngr("pepper")}] later.",
            "Cut up the [${r.getIngr("chicken")}] into small bite-sized 1 inch pieces and Marinate it in a bowl with the Ginger-Garlic-Onion paste, [${r.getIngr("kecap manis")}], [${r.getIngr("chili powder")}], [${r.getIngr("black pepper")}], and $[${r.getIngr("water")}]. (Do not add the Corn Starch yet. We will add that right before we deep fry the Chicken.) Marinate in the fridge for 1 hour.",
            "Chop the [${r.getIngr("pepper")}] and remaining [${r.getIngr("onion")}] into bite-sized pieces and set aside.",

            "HEADER-Sauce",
            "Chop up the [${r.getIngr("green chiles")}] in the slices (keep the seeds) and add it to a small bowl.",
            "Add in the rest of the ingredients in the sauce ingredient list except the [${r.getIngr("sauce cornstarch")}].",
            "In a small bowl, mix [${r.getIngr("sauce cornstarch")}] with [${r.getIngr("sauce cornstarch water")}], then add it to the sauce and stir to combine.",
            "Set the sauce aside.",

            "HEADER-Deep Fry",
            "Add [${r.getIngr("cornstarch")}] to the Chicken and mix until combined and Chicken is coated lightly.",
            "In a wok, frying pan or deep fryer set the oil to 350\u00b0F (177\u00b0C).",
            "When the oil is hot, add the Chicken into the oil to Cook in batches.",
            "Cook the Chicken for about 5-6 minutes and set aside on a plate with paper towel.",

            "HEADER-Stir Fry",
            "In a wok, set the stove medium high heat and add 2 tablespoons of oil.",
            "When the oil is hot, add in the [${r.getIngr("veg mix")}] that was reserved from preparation and Cook it until it is toasty and brown. Approximately 1-2 minutes.",
            "Add in the [${r.getIngr("onion")}] and [${r.getIngr("pepper")}] chunks and Cook it for about 2 minutes. We want to keep the veggies somewhat crisp still, so do not overcook the Peppers.",
            "Give the sauce a quick stir (the Corn Starch likes to settle at the bottom) and add it to the pan.",
            "Keep stirring the sauce until it thickens and becomes thick.",
            "Once the sauce has thickened, turn off the heat.",
            "Add in Chicken and mix everything together until the Chicken is coated with the sauce.",
        )
    },

    Recipe(
        title = "Almond Chicken",
        description = "Crispy, golden Chicken, coated in Almond Flour and rice cereal, fried to perfection and tossed in a savory Garlic, Ginger, and Soy sauce. Garnished with toasted Almonds and Green Onions.",
        prepTime = Duration.parse("45m"),
        cookTime = Duration.parse("20m"),
        servings = "Serves 4",
        ingredients = mapOf(
            "egg" to Ingredient(1.0, "Egg"),
            "soy sauce" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Soy Sauce"),
            "baking soda" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Baking Soda"),
            "chicken" to Ingredient(DataWithUnit(1.5, Unit.POUND), "Boneless Skinless Chicken Breast", "cut into 2 inch pieces"),
            "almond flour" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Almond Flour"),
            "flour" to Ingredient(DataWithUnit(0.25, Unit.CUP), "All Purpose Flour"),
            "rice cereal" to Ingredient(DataWithUnit(1.5, Unit.CUP), "Crispy Rice Cereal"),
            "spices" to Ingredient("Salt and Pepper"),
            "oil" to Ingredient("Frying Oil"),

            "sauce header" to Ingredient("HEADER-Sauce"),
            "garlic" to Ingredient(2.0, 3.0, "cloves Garlic", "minced"),
            "ginger" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Ginger", "minced"),
            "sauce soy sauce" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Soy Sauce"),
            "oyster sauce" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Oyster Sauce"),
            "sugar" to Ingredient(DataWithUnit(1.5, Unit.TABLESPOON), "White Granulated Sugar"),
            "constarch" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Corn Starch"),
            "broth" to Ingredient(DataWithUnit(1.0/3.0, Unit.CUP), "Chicken Broth"),
            "almonds" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Sliced Almonds"),
            "green onion" to Ingredient(1.0, 2.0, "Green Onion thinly sliced", "for garnish"),
        ),
        instructions = listOf(
        ),
        tags = mapOf(
            "Asian Fusion" to TagType.CUISINE,
            "Fried" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
            "Entree" to TagType.COURSE,
            "Carnivorous" to TagType.PROTEIN
        ),
        image = Res.drawable.almond_chicken,
        ttt = TTT.TRIED,
    ).also{ r -> 
        r.instructions = listOf(
            "HEADER-Marinade",
            "In a large bowl, whisk together [${r.getIngr("egg")}], [${r.getIngr("soy sauce")}], [${r.getIngr("baking soda")}], [${r.getIngr("spices")}].",
            "Add [${r.getIngr("chicken")}], mix together, and let marinade for at least 30 minutes, up to overnight.",

            "HEADER-Dredge",
            "In another large bowl, combine [${r.getIngr("almond flour")}], [${r.getIngr("flour")}], [${r.getIngr("rice cereal")}], [${r.getIngr("spices")}]. Mix together.",
            "Once Chicken is done marinating, take a piece and let excess Marinade drip off. Roll and press into Cereal Mixture, then place onto a plate or baking sheet. Repeat until all Chicken is dredged.",

            "HEADER-Fry Chicken",
            "Pour 1-2 inches of Frying Oil into a large heavy-bottomed pot and heat to 350°F.",
            "Add a couple pieces of Chicken, making sure to not overcrowd the pan. Bubbling is normal but adjust the heat as needed to maintain a frying temperature of 315-350°F.",
            "Fry for 3-4 minutes or until deeply golden brown with an internal temperature of 155°F.",
            "Transfer Chicken to a cooling rack and option to lightly salt. Repeat with the rest of the Chicken, frying in small batches.",

            "HEADER-Toast Almonds",
            "Add [${r.getIngr("almonds")}] to a skillet or wok over medium heat. Toast for 5 minutes, stirring often, until lightly golden and fragrant.",
            "Transfer to a clean bowl and set aside.",

            "HEADER-Make Sauce",
            "In a small bowl, add [${r.getIngr("garlic")}], [${r.getIngr("ginger")}], [${r.getIngr("sauce soy sauce")}], [${r.getIngr("oyster sauce")}], [${r.getIngr("sugar")}], [${r.getIngr("cornstarch")}], [${r.getIngr("broth")}], [${r.getIngr("spices")}].",
            "Whisk until homogenous, then pour into same skillet used for Almonds. Simmer over medium heat for 2-3 minutes, whisking constantly, until dark and thickened.",

            "HEADER-Assemble",
            "If serving immediately, add Chicken, [${r.getIngr("almonds")}], Sauce, and half the [${r.getIngr("green onion")}] to the wok or large bowl. Toss until Chicken is evenly coated in Sauce.",
            "Transfer to serving bowl, top with remaining [${r.getIngr("green onion")}], and serve."
        )
    }
)
