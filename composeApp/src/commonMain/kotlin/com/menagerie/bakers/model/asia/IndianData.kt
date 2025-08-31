package com.menagerie.bakers.model.asia

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources._10_strawberries
import bakersmenagerie.composeapp.generated.resources.butter_chicken
import bakersmenagerie.composeapp.generated.resources.chicken_65
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val indianList = listOf<Recipe>(
    Recipe(
        title = "Street Food Jalfrezi",
        description = "This Dish, originally made with Chicken, is a chili and masala powder spiced flat bread wrap. Served with Yoghurt and mint herb," +
                " and stuffed with peppers and tomatoes.",
        ingredients = mapOf(
            "coating header" to Ingredient("HEADER-Coating"),
            "flour" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Flour"),
            "garam masala" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Garam Masala Powder"),
            "cumin" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Ground Cumin"),
            "chili flakes" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Chili Flakes"),
            "onion seed" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON),  "Black Onion Seed"),
            "protein" to Ingredient(DataWithUnit(450.0, Unit.GRAM), "Protein of Choice", "thin sliced"),

            "filling header" to Ingredient("HEADER-Filling"),
            "ghee" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Ghee"),
            "red pepper" to Ingredient(1.0, "Red Pepper", "thin sliced"),
            "green pepper" to Ingredient(1.0, "Green Pepper", "thin sliced"),
            "tomatoes" to Ingredient(2.0, "Tomatoes", "medium, thin sliced"),
            "brown sugar" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Brown Sugar"),

            "sides header" to Ingredient("HEADER-To Serve"),
            "yoghurt" to Ingredient(DataWithUnit(75.0, Unit.MILLILITER), "Yoghurt"),
            "mint" to Ingredient(DataWithUnit(5.0, Unit.MILLILITER), "Mint Herb"),
            "naan" to Ingredient(4.0, "Naan"),
            "salt" to Ingredient("Salt"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Savory" to TagType.FLAVOUR,
            "Street Food" to TagType.CUISINE,
            "Indian" to TagType.CUISINE,
            "Adaptable" to TagType.PROTEIN,
            "Entree" to TagType.COURSE,
            "Spicy" to TagType.FLAVOUR,
            "Tangy" to TagType.FLAVOUR,
            "Herby" to TagType.FLAVOUR,
            "Wrapped" to TagType.TECHNIQUE,
            "Stir Fried" to TagType.TECHNIQUE
        ),
        prepTime = Duration.parse("15m"),
        cookTime = Duration.parse("15m"),
        servings = "Makes 4 Wraps",
        image = Res.drawable._10_strawberries,
        ttt = TTT.TESTED
    ).also{ r -> 
        r.instructions = listOf(
            "Combine [${r.getIngr("flour")}], [${r.getIngr("garam masala")}], [${r.getIngr("cumin")}], [${r.getIngr("chili flakes")}], and [${r.getIngr("onion seed")}] in a bowl.",
            "Add the [${r.getIngr("protein")}] and toss to coat.",
            "Heat [${r.getIngr("ghee")}] in a nonstick pan. Cook Protein 6-8 minutes, or until done, depending.",
            "Add [${r.getIngr("red pepper")}] and [${r.getIngr("green pepper")}], cook for a further 2 minutes",
            "Add [${r.getIngr("tomatoes")}] and [${r.getIngr("brown sugar")}] and cook for 2-3 minutes more, or until tomatoes are softened",
            "Combine [${r.getIngr("yoghurt")}] and [${r.getIngr("mint")}]",
            "To Serve, wrap naan around Protein-Pepper Mixture, drizzle with Yoghurt.",
        )
    },

    Recipe(
        title = "Butter Chicken",
        description = "Creamy and aromatic chicken pieces in a rich tomato and cream sauce.",
        prepTime = Duration.parse("8h 15m"), // 30 mins to 1 hour marinade + 15 mins prep
        cookTime = Duration.parse("40m"),
        servings = "Serves 4-6",
        ingredients = mapOf(
            "protein header" to Ingredient("HEADER-Protein Marinade"),
            "protein" to Ingredient(DataWithUnit(28.0, Unit.OUNCE), "Protein of Choice", "cut into bite-sized pieces"),
            "protein cream cheese" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Cream Cheese", "Softened"),
            "protein garlic" to Ingredient(DataWithUnit(1.5, Unit.TABLESPOON), "Garlic", "Minced"),
            "protein ginger" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Ginger", "Grated"),
            "protein garam masala" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Garam Masala"),
            "protein turmeric" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Turmeric"),
            "protein cumin" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Ground Cumin"),
            "protein chili powder" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Red Chili Powder"),
            "protein salt" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Salt"),

            "sauce header" to Ingredient("HEADER-Sauce"),
            "olive oil" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Olive Oil"),
            "ghee" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Ghee"),
            "onions" to Ingredient(1.0, "Onions", "large, chopped"),
            "garlic" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Garlic", "Minced"),
            "ginger" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Ginger", "Grated"),
            "cumin" to Ingredient(DataWithUnit(1.5, Unit.TEASPOON), "Ground Cumin"),
            "garam masala" to Ingredient(DataWithUnit(1.5, Unit.TEASPOON), "Garam Masala"),
            "coriander" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Ground Coriander"),
            "tomatoes" to Ingredient(DataWithUnit(14.0, Unit.FLUID_OUNCE), "Crushed Smoked Tomatoes"),
            "chili powder" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Red Chili Powder"),
            "salt" to Ingredient(DataWithUnit(1.25, Unit.TEASPOON), "Salt"),
            "heavy cream" to Ingredient(DataWithUnit(1.0, Unit.CUP), "Heavy Cream"),
            "sugar" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Sugar"),
            "fenugreek" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Kasoori Methi", "dried fenugreek leaves"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Indian" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Curry" to TagType.COURSE,
            "Simmered" to TagType.TECHNIQUE,
            "Pan Fried" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
            "Spicy" to TagType.FLAVOUR,
            "Creamy" to TagType.FLAVOUR,
            "Adaptable" to TagType.PROTEIN,
            "Garlic" to TagType.FLAVOUR,
            "Ginger" to TagType.FLAVOUR,
        ),
        image = Res.drawable.butter_chicken,
        ttt = TTT.TRUE
    ).also{ r ->
        r.instructions = listOf(
            "HEADER-Marinade",
            "In a bowl, combine [${r.getIngr("protein")}] with all of the ingredients for the Protein Marinade; let marinate for 30 minutes to an hour (or overnight if time allows).",

            "HEADER-Fry Protein",
            "Heat [${r.getIngr("olive oil")}] in a large skillet or pot over medium-high heat. When sizzling, add Protein pieces in batches.",
            "Fry until browned for about 3 minutes on each side. Set aside and keep warm. (You will finish cooking the Protein in the sauce.)",

            "HEADER-Make Sauce",
            "Heat [${r.getIngr("ghee")}] in the same pan. Fry the [${r.getIngr("onions")}] until they start to sweat (about 6 minutes) while scraping up any browned bits stuck on the bottom of the pan.",
            "Add [${r.getIngr("garlic")}] and [${r.getIngr("ginger")}] and sauté for 1 minute until fragrant, then add [${r.getIngr("coriander")}], [${r.getIngr("cumin")}], and [${r.getIngr("garam masala")}]. Let cook for about 20 seconds until fragrant, while stirring occasionally.",
            "Add [${r.getIngr("tomatoes")}], [${r.getIngr("chili powder")}], and [${r.getIngr("salt")}]. Let simmer for about 10-15 minutes, stirring occasionally until sauce thickens and becomes a deep brown-red color.",
            "Remove from heat, scoop mixture into a blender and blend until smooth. You may need to add a couple tablespoons of water to help it blend.",

            "HEADER-Finish & Serve",
            "Pour the puréed sauce back into the pan. Stir the [${r.getIngr("heavy cream")}], [${r.getIngr("sugar")}], and [${r.getIngr("fenugreek")}] through the sauce. Add the Protein with juices back into the pan and cook for an additional 8-10 minutes until Protein is cooked through and the sauce is thick and bubbling."
        )
    },

    Recipe(
        title = "Chicken 65",
        description = "Spicy, crispy Chicken 65: Indian fried chicken marinated in Curd and Spices, then tempered with Garlic, Ginger, and Chillies.",
        prepTime = Duration.parse("8h"),
        cookTime = Duration.parse("20m"),
        servings = "Serves 4",
        ingredients = mapOf(
            "marinade header" to Ingredient("HEADER-Chicken Marinade"),
            "protein" to Ingredient(DataWithUnit(500.0, Unit.GRAM), "Chicken Thighs", "boneless, skinless, cut into approx 0.5 inch small cubes"),
            "curd" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Curd"),
            "ginger garlic paste" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Ginger Garlic Paste"),
            "turmeric powder" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Turmeric Powder"),
            "chili powder" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Kashmiri Red Chilli Powder"),
            "coriander" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Coriander Powder"),
            "jeera powder" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Jeera Powder"),
            "sugar" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Sugar"),
            "salt" to Ingredient(DataWithUnit(0.75, Unit.TEASPOON), "Salt"),
            "curry leaves" to Ingredient(2.0, "Sprigs Curry Leaves", "Chopped"),
            "rice flour" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Rice Flour"),
            "corn starch" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Corn Starch"),
            "frying oil" to Ingredient("Oil", "for frying"),

            "fry header" to Ingredient("HEADER-Chicken 65 Fry"),
            "fry oil" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Oil"),
            "fry garlic" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Garlic", "Finely Chopped"),
            "fry ginger" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Ginger", "Finely Chopped"),
            "fry chilies" to Ingredient(5.0, "Green Chillies", "Halved"),
            "fry chili powder" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Red Chili Powder"),
            "fry curry leaves" to Ingredient(2.0, "Sprigs Curry Leaves")
        ),
        instructions = listOf(),
        tags = mapOf(
            "Indian" to TagType.CUISINE,
            "Spicy" to TagType.FLAVOUR,
            "Savory" to TagType.FLAVOUR,
            "Fried" to TagType.TECHNIQUE,
            "Appetizer" to TagType.COURSE,
            "Carnivorous" to TagType.PROTEIN
        ),
        image = Res.drawable.chicken_65,
        ttt = TTT.TRIED,
    ).also { r->
        r.instructions = listOf(
            "HEADER-Chicken Marinade",
            "Combine all the ingredients for Chicken Marinade except [${r.getIngr("rice flour")}] and [${r.getIngr("corn starch")}]. Cover and marinade for at least an hour or overnight if possible.",
            "In a heavy bottomed vessel or kadai, heat enough Oil on a medium flame for deep frying.",
            "Remove the [${r.getIngr("protein")}] from the refrigerator 10 minutes prior to frying and add [${r.getIngr("rice flour")}] and [${r.getIngr("corn starch")}]. Mix well to combine.",
            "Carefully drop in the [${r.getIngr("protein")}] pieces one by one into the hot Oil. Deep fry for 2 – 3 minutes or until bright red in colour and crispy. Remove from Oil and place on a tissue paper lined plate.",
            "HEADER-Chicken 65 Fry",
            "Heat [${r.getIngr("fry oil")}] in a saucepan and allow it to heat up. Once hot, add [${r.getIngr("fry garlic")}], [${r.getIngr("fry ginger")}] and [${r.getIngr("fry chilies")}] and fry lightly over medium flame. Once fragrant, add [${r.getIngr("fry curry leaves")}] and saute for a minute.",
            "Add [${r.getIngr("fry chili powder")}] and saute. Add fried [${r.getIngr("protein")}] and stir fry on high flame for 1 minute. Remove from the pan and serve hot."
        )
    }
)
