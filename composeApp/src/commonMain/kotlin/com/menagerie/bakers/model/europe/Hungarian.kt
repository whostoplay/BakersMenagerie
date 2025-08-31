package com.menagerie.bakers.model.europe

import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.paprikash
import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import com.menagerie.bakers.model.TagType
import kotlin.time.Duration

val hungarianList = listOf<Recipe>(
    Recipe(
        title = "Paprikash",
        description = "A classic Hungarian stew with tender Chicken in a rich Paprika-infused Sour Cream sauce.",
        prepTime = Duration.parse("20m"),
        cookTime = Duration.parse("1h 10m"),
        servings = "Serves 4-6",
        ingredients = mapOf(
            "pork lard" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Pork Lard"),
            "chicken" to Ingredient(DataWithUnit(3.0, Unit.POUND), "Chicken Pieces", "bone-in, skin-on"),
            "onions" to Ingredient(2.0, "medium Yellow Onions", "very finely chopped"),
            "garlic" to Ingredient(2.0, "cloves Garlic", "finely minced"),
            "tomatoes" to Ingredient(2.0, "Roma Tomatoes", "seeds removed, very finely diced"),
            "bell pepper" to Ingredient(1.0, "Hungarian Bell Pepper", "diced, optional"),
            "paprika" to Ingredient(DataWithUnit(3.5, Unit.TABLESPOON), "Hungarian Paprika"),
            "broth" to Ingredient(DataWithUnit(2.0, Unit.CUP), "Chicken Broth"),
            "salt" to Ingredient(DataWithUnit(1.5, Unit.TEASPOON), "Sea Salt"),
            "pepper" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Freshly Ground Black Pepper"),
            "flour" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "All-Purpose Flour"),
            "sour cream" to Ingredient(DataWithUnit(0.75, Unit.CUP), "Full Fat Sour Cream", "room temperature"),
            "whipping cream" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Heavy Whipping Cream")
        ),
        instructions = listOf(),
        tags = mapOf(
            "Hungarian" to TagType.CUISINE,
            "Eastern European" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Stew" to TagType.COURSE,
            "Simmered" to TagType.TECHNIQUE,
            "Pan Fried" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
            "Creamy" to TagType.FLAVOUR,
            "Carnivorous" to TagType.PROTEIN,
        ),
        image = Res.drawable.paprikash,
        ttt = TTT.TRIED,
    ).also { r -> 
        r.instructions = listOf(
            "Heat the [${r.getIngr("pork lard")}] in a heavy pot and brown the [${r.getIngr("chicken")}] on all sides. Transfer the Chicken to a plate.",
            "In the same oil, add the [${r.getIngr("onions")}] and fry until golden brown. Add the [${r.getIngr("garlic")}] and [${r.getIngr("tomatoes")}] (and [${r.getIngr("bell pepper")}] if using) and fry another 2-3 minutes.",
            "Remove the pot from the heat and stir in the [${r.getIngr("paprika")}], [${r.getIngr("salt")}], and [${r.getIngr("pepper")}].",
            "Return the Chicken to the pot and place it back over the heat. Pour in the [${r.getIngr("broth")}]. The Chicken should be mostly covered. Bring it to a boil. Cover, reduce the heat to medium-low, and simmer for 40 minutes. Remove the Chicken and transfer to a plate.",
            "In a small bowl, stir the [${r.getIngr("flour")}] into the [${r.getIngr("sour cream")}] and [${r.getIngr("whipping cream")}] mixture to form a smooth paste. Stir the Cream mixture into the sauce, whisking constantly to prevent lumps. Bring it to a simmer for a couple of minutes until the sauce is thickened. Add Sea Salt and Black Pepper to taste.",
            "Return the Chicken to the sauce and simmer to heat through.",
            "Serve the Chicken Paprikash with Hungarian Nokedli."
        )
    }
)
