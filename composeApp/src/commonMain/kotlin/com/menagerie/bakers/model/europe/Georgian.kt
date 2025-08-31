package com.menagerie.bakers.model.europe

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.shkmeruli
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val georgianList = listOf<Recipe>(
    Recipe(
        title = "Shkmeruli",
        description = "Georgian chicken dish cooked in a creamy garlic sauce, known for its rich and flavorful broth.",
        prepTime = Duration.parse("15m"),
        cookTime = Duration.parse("45m"),
        servings = "Serves 5",
        ingredients = mapOf(
            "chicken" to Ingredient(DataWithUnit(2.0, Unit.POUND), "Chicken Breast, Legs, and Thighs", "skin-on"),
            "salt" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Salt"),
            "fry ghee" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Ghee", "for frying"),
            "sauce ghee" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Ghee", "for sauce"),
            "flour" to Ingredient(DataWithUnit(0.25, Unit.CUP), "All-Purpose Flour"),
            "rice flour" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Rice Flour"),
            "garlic" to Ingredient(DataWithUnit(5.0, Unit.TABLESPOON), "Large Garlic Cloves", "minced"),
            "milk" to Ingredient(DataWithUnit(1.5, Unit.CUP), "Whole Milk"),
            "spice blend" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Khmeli Suneli Spice Blend"),
            "pepper" to Ingredient("Freshly Ground Black Pepper", "to taste"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Georgian" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Simmered" to TagType.TECHNIQUE,
            "Pan Fried" to TagType.TECHNIQUE,
            "Garlic" to TagType.FLAVOUR,
            "Savory" to TagType.FLAVOUR,
            "Creamy" to TagType.FLAVOUR,
            "Carnivorous" to TagType.PROTEIN,
        ),
        image = Res.drawable.shkmeruli,
        ttt = TTT.TRIED,
    ).also { r -> 
        r.instructions = listOf(
            "Pat dry the Chicken pieces and generously season with [${r.getIngr("salt")}].",
            "Melt [${r.getIngr("fry ghee")}] in a heavy-bottomed pan or deep skillet. Heat the Ghee until shimmering.",
            "Mix the [${r.getIngr("flour")}] and [${r.getIngr("rice flour")}] in a shallow bowl. Dredge the Chicken pieces in Flour and transfer to the hot skillet. Fry on both sides until the skin is golden brown and crispy, about 5 minutes per side. When the first batch is done, remove from the pan and continue with the rest of the Chicken.",
            "When all the pieces are fried, wipe the pan clean and melt the remaining [${r.getIngr("sauce ghee")}]. Add [${r.getIngr("garlic")}] and cook, stirring, for 20 seconds.",
            "Pour in the [${r.getIngr("milk")}] and bring to a simmer. Mix in the [${r.getIngr("spice blend")}]. Lower the heat to medium-low and add the fried Chicken pieces.",
            "Simmer for 25 minutes until the Chicken is tender and cooked through. If needed, season with more Salt and Freshly Ground Black Pepper."
        )
    }
)
