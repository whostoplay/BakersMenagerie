package com.menagerie.bakers.model.asia

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.karaage
import bakersmenagerie.composeapp.generated.resources.teriyaki
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val japaneseList = listOf<Recipe>(
    Recipe(
        title = "Teriyaki",
        description = "Protein grilled with a glaze of Soy Sauce, Mirin, and Sugar.",
        ingredients = mapOf(

            "marinade header" to Ingredient("HEADER-Marinade"),
            "protein" to Ingredient(DataWithUnit(2.0, Unit.POUND), "Protein of Choice", "cut to size"),
            "mirin" to Ingredient(DataWithUnit(3.5, Unit.TABLESPOON), "Mirin"),
            "soy sauce" to Ingredient(DataWithUnit(3.5, Unit.TABLESPOON), "Soy Sauce"),
            "kecap manis" to Ingredient(DataWithUnit(1.5, Unit.TEASPOON), "Kecap Manis"),
            "brown sugar" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Brown Sugar"),
            "ginger" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Ginger"),
            "sesame oil" to Ingredient(DataWithUnit(1.5, Unit.TEASPOON), "Sesame Oil"),
            "cornstarch" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Cornstarch"),

            "fry header" to Ingredient("HEADER-Fry"),
            "fry oil" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "2 Tbsp Oil"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Japanese" to TagType.CUISINE,
            "Grilled" to TagType.TECHNIQUE,
            "Stir Fried" to TagType.TECHNIQUE,
            "Entree" to TagType.COURSE,
            "Savory" to TagType.FLAVOUR,
            "Adaptable" to TagType.PROTEIN,
            "Sweet" to TagType.FLAVOUR,
            "Ginger" to TagType.FLAVOUR,
            "Nutty" to TagType.FLAVOUR,
            "Simmered" to TagType.TECHNIQUE
        ),
        cookTime = Duration.parse("10m"),
        prepTime = Duration.parse("2h 15m"),
        servings = "Serves 4 people",
        image = Res.drawable.teriyaki,
        ttt = TTT.TESTED,
        linkedRecipes = listOf(
          kecapManis, //Kecap Manis
        )
    ).also { r ->
        r.instructions = listOf(
            "Mix All except Oil. Marinate Protein in sauce for 2 hours.",
            "Heat Oil in a Wok. Transfer the Protein to the wok, reserving the Marinade.",
            "Sear undisturbed for 1-2 minutes, then stir fry for another",
            "Add the Marinade to the wok, reduce heat to medium, and simmer until sauce thickens and heats through.",
        )
    },

    Recipe(
        title = "Karaage",
        description = "Japanese fried chicken marinated in ginger, garlic, and soy sauce, then double-fried for extra crispiness.",
        prepTime = Duration.parse("1d 15m"), // 1 day marinade + 15 mins prep
        cookTime = Duration.parse("15m"),
        servings = "Serves 4",
        ingredients = mapOf(
            "marinade header" to Ingredient("HEADER-Marinade"),
            "ginger" to Ingredient(DataWithUnit(1.5, Unit.TEASPOON), "Ginger", "Grated"),
            "garlic" to Ingredient(6.0, "Cloves Garlic"),
            "sake" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Dry Sake"),
            "soy sauce" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Soy Sauce"),
            "sugar" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Sugar"),
            "protein" to Ingredient(DataWithUnit(1.0, Unit.POUND), "Protein of Choice", "Originally Chicken"),

            "coating" to Ingredient("HEADER-Coating"),
            "potato starch" to Ingredient(DataWithUnit(1.0, Unit.CUP), "Potato Starch"),
            "salt" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Fine Sea Salt"),
            "pepper" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Black Pepper"),

            "frying header" to Ingredient("HEADER-Frying"),
            "oil" to Ingredient("Frying Oil")
        ),
        instructions = listOf(
        ),
        tags = mapOf(
            "Japanese" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Deep Fried" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
            "Garlic" to TagType.FLAVOUR,
            "Ginger" to TagType.FLAVOUR,
            "Adaptable" to TagType.PROTEIN,
        ),
        image = Res.drawable.karaage,
        ttt = TTT.TESTED,
    ).also { r ->
        r.instructions = listOf(
            "HEADER-Marinade",
            "In a shallow baking dish large enough to hold the Protein, combine [${r.getIngr("ginger")}], [${r.getIngr("garlic")}], [${r.getIngr("sake")}], [${r.getIngr("soy sauce")}], and [${r.getIngr("sugar")}]. Toss [${r.getIngr("protein")}] in marinade to coat. Cover and refrigerate for 1 day.",

            "HEADER-First Fry",
            "Heat Oil in a fryer to 350°F (175°C).",
            "While the oil heats: In a bowl, combine [${r.getIngr("potato starch")}], [${r.getIngr("salt")}], and [${r.getIngr("pepper")}]. Coat the Protein.",
            "Gently shake off excess Potato Starch before cooking each piece of Protein. Fry until cooked through, in small batches. Remove from oil and drain on paper towels.",

            "HEADER-Second Fry",
            "When all the Protein has been fried once, increase the oil’s temperature to 375°F (190°C). Fry Protein pieces a second time, until the crust is deep golden brown, about 1 minute. Drain on paper towels. This second frying makes the coating stay extra crisp, even if you don’t serve it immediately."
        )
    }
)
