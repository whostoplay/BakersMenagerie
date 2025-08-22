package com.menagerie.bakers.model.asia

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.ayam_kecap
import bakersmenagerie.composeapp.generated.resources.inasal
import bakersmenagerie.composeapp.generated.resources.opor_ayam
import bakersmenagerie.composeapp.generated.resources.satay
import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val seaList = listOf<Recipe>(
    Recipe(
        title = "Opor Ayam",
        description = "Chicken with carmelised Onion in a rich Coconut gravy.",
        prepTime = Duration.parse("8h"),
        cookTime = Duration.parse("40m"),
        servings = "Serves 4",
        ingredients = mapOf(

            "marinade header" to Ingredient("HEADER-Marinade"),
            "protein" to Ingredient(DataWithUnit(1.5, Unit.KILOGRAM), "Protein of Choice", "Originally Chicken"),
            "garlic" to Ingredient(2.0, "Garlic cloves"),
            "protein shallots" to Ingredient(8.0, "Shallots"),
            "turmeric" to Ingredient(DataWithUnit(1.0, Unit.CENTIMETER), "piece Turmeric Root"),
            "pepper" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Black Pepper"),
            "coriander" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Coriander"),
            "candlenuts" to Ingredient(4.0, "Candlenuts"),
            "fennel" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Fennel"),
            "cumin" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Cumin"),
            "ginger" to Ingredient(DataWithUnit(1.5, Unit.CENTIMETER), "piece Ginger Root"),
            "galangal" to Ingredient(DataWithUnit(3.0, Unit.CENTIMETER), "piece Galangal", "chinese ginger"),
            "oil" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "neutral oil"),

            "gravy header" to Ingredient("HEADER-Gravy"),
            "lemongrass" to Ingredient(1.0, "Stalk Lemon Grass"),
            "cinnamon" to Ingredient(1.0, "Cinnamon Stick"),
            "anise" to Ingredeint(1.0, "Star Anise"),
            "bay" to Ingredient(2.0, "Daun Salam", "Bay Leaves"),
            "thick coconut milk" to Ingredient(DataWithUnit(100.0, Unit.MILLILITER), "Thick Coconut Milk"),
            "thin coconut milk" to Ingredient(DataWithUnit(300.0, Unit.MILLILITER), "Thin Coconut Milk"),
            "tamarind" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Tamarind Juice"),
            "lime leaves" to Ingredient(3.0, "Lime Leaves"),

            "finishing header" to Ingredient("HEADER-Finishing"),
            "shallots" to Ingredient(3.0, "Shallots"),
            "salt" to Ingredient("Salt"),
            "brown sugar" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Brown Sugar"),
        ),
        instructions = listOf(
        ),
        tags = mapOf(
            "Indonesian" to TagType.CUISINE,
            "SEA" to TagType.CUISINE,
            "Savory" to TagType.FLAVOUR,
            "Creamy" to TagType.FLAVOUR,
            "Curry" to TagType.TECHNIQUE,
            "Adaptable" to TagType.PROTEIN,
            "Entree" to TagType.COURSE,
            "Garlic" to TagType.FLAVOUR,
            "Ginger" to TagType.FLAVOUR,
            "Spicy" to TagType.FLAVOUR,
            "Nutty" to TagType.FLAVOUR,
            "Simmered" to TagType.TECHNIQUE
        ),
        image = Res.drawable.opor_ayam,
            ttt = TTT.TESTED,
    ).also{ r -> 
        r.instructions = listOf(
            "HEADER-Marinade",
            "Grind all of the Marinade ingredients into a paste.",
            "Marinate Protein for several hours, up to overnight.",

            "HEADER-Curry",
            "Fry ${r.getIngr("shallots")} in a wok until brown and crispy. Drain from Oil.",
            "Add Protein to Wok and Fry until Firm.",
            "Add the ${r.getIngr("lemongrass")}, ${r.getIngr("cinnamon")}, ${r.getIngr("anise")}, ${r.getIngr("bay")}, and ${r.getIngr("thick coconut milk")} and Simmer for 15-20 Minutes",
            "Add ${r.getIngr("tamarind")} and ${r.getIngr("thin coconut milk")}. Cook another 10-15 minutes. Halfway through, add ${r.getIngr("salt")}, ${r.getIngr("brown sugar")}, and ${r.getIngr("lime leaves")}",
            "Serve Garnished with Crispy Shallots",
        )
    },

    Recipe(
        title = "Ayam Kecap",
        description = "Indonesian Sweet Soy Chicken",
        ingredients = mapOf(
            "protein" to Ingredient(DataWithUnit(800.0, Unit.GRAM), "Protein of Choice", "Originally Chicken"),
            "tamarind" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Tamarind juice"),
            "salt" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Salt", "for marinade"),
            "onions" to Ingredient(2.0, "Onions", "medium, Sliced"),
            "garlic" to Ingredient(2.0, "Garlic cloves", "finely Sliced"),
            "chiles" to Ingredient(2.0, "Red or green chillies", "sliced"),
            "pepper" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Coarse black pepper"),
            "kecap manis" to Ingredient(DataWithUnit(1.0/3.0, Unit.CUP) ,"Kecap Manis"),
            "cooking oil" to Ingredient("Cooking Oil")
        ),
        instructions = listOf(
        ),
        prepTime = Duration.parse("30m"),
        cookTime = Duration.parse("30m"),
        tags = mapOf(
            "Indonesian" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Sweet" to TagType.FLAVOUR,
            "Savory" to TagType.FLAVOUR,
            "Stir Fried" to TagType.TECHNIQUE,
            "Sauce" to TagType.TECHNIQUE,
            "Adaptable" to TagType.PROTEIN,
            "Garlic" to TagType.FLAVOUR,
            "Spicy" to TagType.FLAVOUR,
            "Simmered" to TagType.TECHNIQUE,
            "Fried" to TagType.TECHNIQUE
        ),
        image = Res.drawable.ayam_kecap,
        servings = "Serves 4",
        ttt = TTT.TESTED,
        linkedRecipes = listOf(
            kecapManis, //Kecap Manis
        )
    ).also{ r -> 
        r.instructions = listOf(
            "Marinate the Protein with ${r.getIngr("tamarind")} and ${r.getIngr("salt")}. if using, pierce Meat with a skewer or fork. Set aside for 30 minutes.",
            "Heat oil in a wok or frying pan. Deep-fry or steam-fry the Protein until cooked.",
            "For steam-frying, Heat oil and fry Protein until opaque. Cover and steam-cook until done (15 minutes). Set aside.",
            "Fry ${r.getIngr("onions")} in oil until light golden. Add ${r.getIngr("garlic")} and ${r.getIngr("chiles")}. Fry for 3 minutes.",
            "Add ${r.getIngr("kecap manis")}, ${r.getIngr("pepper")}, and ${r.getIngr("salt")}. Cook for 3-5 minutes until sauce bubbles.",
            "Add fried Protein. Stir until coated with sauce. Simmer for 3 minutes. Turn off heat."
        )
    },
    Recipe(
        title = "Chicken Satay",
        description = "Indonesian grilled Chicken skewers marinated in Coconut Milk and Spices, served with a creamy Peanut Sauce.",
        prepTime = Duration.parse("8h 15m"), // 2 hours marinade + 15 min prep
        cookTime = Duration.parse("15m"),
        servings = "Serves 6-8",
        ingredients = mapOf(
            "protein header" to Ingredient("HEADER-Chicken Satay"),
            "coconut milk" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Coconut Milk"),
            "soy sauce" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Soy Sauce"),
            "curry powder" to Ingredient(DataWithUnit(2.5, Unit.TEASPOON), "Yellow Curry Powder"),
            "turmeric" to Ingredient(DataWithUnit(1.5, Unit.TEASPOON), "Turmeric"),
            "garlic" to Ingredient(3.0, "Garlic cloves", "Minced"),
            "ginger" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Ginger", "Grated"),
            "brown sugar" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Brown Sugar"),
            "fish sauce" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Fish Sauce"),
            "chicken" to Ingredient(DataWithUnit(2.0, Unit.POUND), "Chicken Thighs", "boneless, skinless; cut into 1-inch chunks"),
            "oil" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Canola Oil"),
            "salt" to Ingredient("Salt"),

            "sauce header" to Ingredient("HEADER-Peanut Sauce"),
            "peanut butter" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Creamy Peanut Butter"),
            "kecap manis" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Kecap Manis"),
            "lime juice" to Ingredient(DataWithUnit(4.0, Unit.TABLESPOON), "Lime Juice"),
            "sauce brown sugar" to Ingredient(DataWithUnit(3.0, Unit.TEASPOON), "Brown Sugar"),
            "chili garlic sauce" to Ingredient(DataWithUnit(2.5, Unit.TABLESPOON), "Chili Garlic Sauce"),
            "sauce ginger" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Ginger", "freshly grated"),
            "water" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), DataWithUnit(3.0, Unit.TABLESPOON), "Water", "for consistency")
        ),
        instructions = listOf(
        ),
        tags = mapOf(
            "Indonesian" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Grilled" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
            "Nutty" to TagType.FLAVOUR,
            "Sweet" to TagType.FLAVOUR,
            "Spicy" to TagType.FLAVOUR,
            "Carnivorous" to TagType.PROTEIN,
            "Skewered" to TagType.TECHNIQUE,
            "Garlic" to TagType.FLAVOUR,
            "Ginger" to TagType.FLAVOUR,
            "Sauce" to TagType.TECHNIQUE,
            "Condiment" to TagType.COURSE,
        ),
        image = Res.drawable.satay,
        ttt = TTT.TRUE,
        linkedRecipes = listOf(
            kecapManis, //Kecap Manis
        ),
    ).also{ r -> 
        r.instructions = listOf(
            "HEADER-Peanut Sauce",
            "Whisk together ${r.getIngr("peanut butter")}, ${r.getIngr("kecap manis")}, ${r.getIngr("lime juice")}, ${r.getIngr("sauce brown sugar")}, ${r.getIngr("chili garlic sauce")}, and ${r.getIngr("sauce ginger")}.",
            "Whisk in ${r.getIngr("water")} until desired consistency is reached; set aside.",

            "HEADER-Chicken Marinade",
            "Combine ${r.getIngr("coconut milk")}, ${r.getIngr("soy sauce")}, ${r.getIngr("curry powder")}, ${r.getIngr("turmeric")}, ${r.getIngr("garlic")}, ${r.getIngr("ginger")}, ${r.getIngr("brown sugar")}, and ${r.getIngr("fish sauce")}.",
            "Combine ${r.getIngr("chicken")} and Coconut Milk mixture; marinate overnight, turning occasionally.",

            "HEADER-Cooking",
            "Drain the Chicken from the Marinade, discarding the Marinade.",
            "Preheat grill to medium-high heat. Thread Chicken onto skewers. Brush with ${r.getIngr("oil")}; season with Salt and Pepper, to taste.",
            "Add skewers to grill, and cook, turning occasionally, until the Chicken is completely cooked through, reaching an internal temperature of 165 degrees F, about 12-15 minutes. [alternatively, bake on the skewer, then broil, or just broil].",

            "HEADER-Serving",
            "Serve immediately with Peanut Sauce drizzled on top."
        )
    },

    Recipe(
        title = "Chicken Inasal",
        description = "Grilled Filipino Chicken marinated in Lemongrass, Vinegar, and Spices, basted with Annatto Oil.",
        prepTime = Duration.parse("3h"), // Assuming max marinade time
        cookTime = Duration.parse("20m"), // Approximate grilling time
        servings = "Serves 4",
        ingredients = mapOf(
            "protein" to Ingredient(DataWithUnit(1.0, Unit.POUND), "Chicken", "cut into serving pieces"),
            "ginger" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Ginger", "minced"),
            "garlic" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Garlic", "minced"),
            "lemongrass" to Ingredient(DataWithUnit(1.0/3.0, Unit.CUP), "Lemongrass", "chopped"),
            "coconut vinegar" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Coconut Vinegar"),
            "lemon juice" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Lemon Juice"),
            "salt" to Ingredient(DataWithUnit(0.5, Unit.TABLESPOON), "Salt"),
            "brown sugar" to Ingredient(DataWithUnit(0.125, Unit.CUP), "Brown Sugar"),
            "lemon soda" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Lemon Soda"),
            "pepper" to Ingredient(DataWithUnit(0.25, Unit.TABLESPOON), "Ground Black Pepper"),

            "basting sauce" to Ingredient("HEADER-Basting Sauce"),
            "annatto oil" to Ingredient(DataWithUnit(1.5, Unit.TABLESPOON), "Annatto Oil"),
            "margarine" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Margarine", "softened"),
            "basting salt" to Ingredient(DataWithUnit(0.125, Unit.TEASPOON), "Salt"),
            "basting lemon juice" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Lemon Juice"),
        ),
        instructions = listOf(
        ),
        tags = mapOf(
            "Filipino" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Grilled" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
            "Tangy" to TagType.FLAVOUR,
            "Carnivorous" to TagType.PROTEIN,
        ),
        image = Res.drawable.inasal,
            ttt = TTT.TESTED,
        linkedRecipes = listOf(sinamak)
    ).also{ r -> 
        r.instructions = listOf(
            "Combine ${r.getIngr("protein")}, ${r.getIngr("lemongrass")}, ${r.getIngr("salt")}, ${r.getIngr("pepper")}, ${r.getIngr("ginger")}, ${r.getIngr("garlic")}, ${r.getIngr("brown sugar")}, ${r.getIngr("coconut vinegar")}, ${r.getIngr("lemon soda")}, and ${r.getIngr("lemon juice")}.",
            "Stir or shake the mixture until every ingredient is well incorporated. Marinade for 1 to 3 hours.",
            "In a bowl, combine ${r.getIngr("margarine")}, ${r.getIngr("annatto oil")}, ${r.getIngr("basting salt")}, and ${r.getIngr("basting lemon juice")} then stir. Set aside.",
            "Grill the Chicken while basting generous amount of the Margarine mixture.",
            "Transfer the grilled Chicken to a serving plate.",
            "Serve with Sinamak. [Recipe included]"
        )
    }
)
