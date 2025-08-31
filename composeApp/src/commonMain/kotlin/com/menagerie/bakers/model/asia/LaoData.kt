package com.menagerie.bakers.model.asia

import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.gai_yang
import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import com.menagerie.bakers.model.TagType
import kotlin.time.Duration

val laoList = listOf<Recipe>(
    Recipe(
        title = "Gai Yang",
        description = "Spicy Grilled Lao Chicken.",
        prepTime = Duration.parse("2h 20m"),
        cookTime = Duration.parse("40m"),
        servings = "Serves 4",
        ingredients = mapOf(
            "breast" to Ingredient(2.0, "Chicken Breast"),
            "legs" to Ingredient(2.0, "Chicken Legs", "thigh & drumstick combo"),

            "marinade header" to Ingredient("HEADER-Marinade"),
            "pepper" to Ingredient(DataWithUnit(1.5, Unit.TEASPOON), "White Peppercorns"),
            "coriander" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Coriander Seeds", "Toasted"),
            "lemongrass" to Ingredient(1.0, "Stalk Lemongrass", "bottom half only, thinly sliced"),
            "garlic" to Ingredient(5.0, "Garlic Cloves"),
            "soy sauce" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Soy Sauce"),
            "fish sauce" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Fish Sauce"),
            "black soy sauce" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Black Soy Sauce"),
            "sugar" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Sugar"),
            "water" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Water"),
            "oil" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Vegetable Oil"),

            "sauce header" to Ingredient("HEADER-Dipping Sauce - Nam Jim Jeaw"),
            "tamarind" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Thai Tamarind Paste"),
            "palm sugar" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Palm Sugar", "Finely Chopped"),
            "sauce fish sauce" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Fish Sauce"),
            "lime juice" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Lime Juice"),
            "chili flakes" to Ingredient("Chili Flakes", "to taste"),
            "shallots" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Shallots", "Finely Chopped"),
            "green onion" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Green Onion", "Chopped"),
            "cilantro" to Ingredient(3.0, "sprigs Cilantro", "Chopped"),
            "rice powder" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Toasted Rice Powder")
        ),
        listOf(),
        tags = mapOf(
            "Laotian" to TagType.CUISINE,
            "Grilled" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
            "Spicy" to TagType.FLAVOUR,
            "Tangy" to TagType.FLAVOUR,
            "Carnivorous" to TagType.PROTEIN,
            "Entree" to TagType.COURSE
        ),
        image = Res.drawable.gai_yang,
        ttt = TTT.TRIED,
    ).also { r ->
        r.instructions = listOf(
            "HEADER-Marinade",
            "Grind [${r.getIngr("pepper")}] and [${r.getIngr("coriander")}] into a powder. Add [${r.getIngr("lemongrass")}] and [${r.getIngr("garlic")}] and pound into a paste.",
            "Transfer to a bowl. Add [${r.getIngr("soy sauce")}], [${r.getIngr("fish sauce")}], [${r.getIngr("black soy sauce")}], [${r.getIngr("sugar")}], [${r.getIngr("water")}], and [${r.getIngr("oil")}]. Stir to dissolve Sugar.",
            "Split [${r.getIngr("breast")}] into halves, separate [${r.getIngr("legs")}] into thighs and drumsticks, and trim excess thigh skin.",
            "Place Chicken in a bag or dish, pour Marinade over, and ensure all pieces are coated. Marinate for 2 hours or overnight, flipping halfway.",

            "HEADER-Dipping Sauce - Nam Jim Jeaw",
            "Combine [${r.getIngr("tamarind")}], [${r.getIngr("sauce fish sauce")}], [${r.getIngr("lime juice")}], and [${r.getIngr("palm sugar")}]. Stir until Sugar dissolves.",
            "Add [${r.getIngr("chili flakes")}] and [${r.getIngr("shallots")}]. Just before serving, stir in [${r.getIngr("green onion")}], [${r.getIngr("cilantro")}], and [${r.getIngr("rice powder")}].",

            "HEADER-Grilling",
            "Bring Chicken to room temperature 45 minutes before cooking. Preheat grill to medium.",
            "Place Chicken skin-side up on grill (use cooler spots to prevent burning).",
            "Reduce heat to low-medium. Cook with lid closed, flipping every 5 minutes, 18-30 minutes total.",
        )
    }
)
