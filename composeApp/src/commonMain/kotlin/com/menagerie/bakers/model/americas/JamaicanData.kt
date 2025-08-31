package com.menagerie.bakers.model.americas

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.jerk
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val jamaicanList = listOf<Recipe>(
   Recipe(
       title = "Jamaican Jerk Sauce",
       description = "A spicy and flavorful Jamaican Jerk Sauce made with Scotch Bonnet Peppers, Red Onion, Garlic, and a blend of warm spices.",
       prepTime = Duration.parse("15m"),
       cookTime = Duration.ZERO, // No cooking involved
       servings = "Makes about 2 cups",
       ingredients = mapOf(
           "scotch bonnet" to Ingredient(6.0, "Scotch Bonnet Peppers", "Chopped"),
           "onion" to Ingredient(1.0, "Small Red Onions", "Chopped"),
           "cloves" to Ingredient(6.0, "Garlic Cloves", "Chopped"),
           "scallions" to Ingredient(4.0, "Stalks Scallions", "ends trimmed"),
           "soy sauce" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Soy Sauce"),
           "vinegar" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Apple Cider Vinegar"),
           "oil" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Olive Oil"),
           "lime" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Lime Juice"),
           "ginger" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Ginger", "Grated"),
           "sugar" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Brown Sugar"),
           "nutmet" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Nutmeg"),
           "allspice" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Allspice"),
           "cinnamon" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Cinnamon"),
           "thyme" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Dried Thyme"),
           "salt" to Ingredient("Salt to taste")
       ),
       instructions = listOf(),
       tags = mapOf(
           "Jamaican" to TagType.CUISINE,
           "Condiment" to TagType.COURSE,
           "Spicy" to TagType.FLAVOUR,
           "Savory" to TagType.FLAVOUR,
           "Vegan" to TagType.PROTEIN,
       ),
       image = Res.drawable.jerk,
       ttt = TTT.TRUE,
   ).also{ r ->
       r.instructions = listOf(
           "Combine all ingredients in a food processor, Blend. ",
           "Adjust [${r.getIngr("soy sauce")}], [${r.getIngr("vinegar")}], and [${r.getIngr("oil")}] ratios accordingly for consistency."
       )
   }
)
