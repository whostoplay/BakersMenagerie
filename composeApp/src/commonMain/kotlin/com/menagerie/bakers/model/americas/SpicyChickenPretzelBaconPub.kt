package com.menagerie.bakers.model.americas

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.SCPBP
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration


val SCPBP = listOf<Recipe>(
   Recipe(
       title = "Pretzel Buns",
       description = "Pretzels done in the style of Sandwich Buns.",
       prepTime = Duration.parse("1h 50m"),
       cookTime = Duration.parse("15m"),
       servings = "Makes 6 Buns",
       ingredients = mapOf(
           "water" to Ingredient(DataWithUnit(1.25, Unit.CUP), "Water", "110\u00b0F; for activating yeast"),
           "yeast" to Ingredient(DataWithUnit(2.25, Unit.TEASPOON), "Active Dry Yeast"),
           "sugar" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Sugar"),
           "butter" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Butter", "melted, cooled"),
           "flour" to Ingredient(DataWithUnit(3.5, Unit.CUP), "Flour"),
           "salt" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Salt"),
           "baking soda" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Baking Soda"),
           "pretzel bath" to Ingredient(DataWithUnit(1.0, Unit.QUART), "water", "for baking soda bath"),
           "oil" to Ingredient(DataWithUnit(0.5, Unit.TABLESPOON), "Olive Oil")
       ),
       instructions = listOf(),
       tags = mapOf(
           "Vegetarian" to TagType.PROTEIN,
           "German" to TagType.CUISINE,
           "American" to TagType.CUISINE,
           "Bread" to TagType.COURSE,
           "Baked" to TagType.TECHNIQUE,
       ),
       image = Res.drawable.SCPBP,
       ttt = TTT.TRIED
   ).also{ r -> 
       r.instructions = listOf(
           "In a Stand Mixer Bowl, Mix Together [${r.getIngr("water")}], [${r.getIngr("yeast")}], and [${r.getIngr("sugar")}]. Let Stand until Foamy, about 5 minutes.",
           "Mix in the [${r.getIngr("butter")}], then slowly add in the [${r.getIngr("flour")}] and [${r.getIngr("salt")}]. Mix with a Dough Hook on Low for 2-3 Minutes until dough forms. " +
                   "Adjust as necessary with more Water or Flour.",
           "Knead the Dough with the hook on medium for another 5 minutes.",
           "Transfer the Dough to an Oiled Bowl and let rise for 1 hour.",
           "Punch the Dough. Knead for another 2 minutes, then divide into [6] Equal Portions. Shape into a Bun, then cover and let rise another 30 minutes",
           "Preheat the Oven to 425F. Bring [${r.getIngr("baking soda")}] and [${r.getIngr("pretzel bath")}] to a Boil.",
           "Bathe the Pretzels 30s per side, then arrange on a parchment lined baking tray. Score the top of each.",
           "Top with Course Salt (optional) and Bake for 10-15 minutes.",
       )
   },
   Recipe(
       title = "Spicy Chicken Cutlets",
       description = "Spicy, Breaded, American style Chicken Cutlet.",
       prepTime = Duration.parse("4h 10m"),
       cookTime = Duration.parse("10m"),
       servings = "Makes 6 Cutlets",
       ingredients = mapOf(
           "chicken" to Ingredient(6.0, "Chicken Cutlets"),
           "milk" to Ingredient(DataWithUnit(0.75, Unit.CUP), "Buttermilk"),
           "tabasco" to Ingredient(DataWithUnit(1.5, Unit.TABLESPOON), "Tabasco"),
           "breadcrumb" to Ingredient(DataWithUnit(0.75, Unit.CUP), "Breadcrumbs"),
           "corn flakes" to Ingredient(DataWithUnit(0.75, Unit.CUP), "Crushed corn flakes"),
           "paprika" to Ingredient(DataWithUnit(0.75, Unit.TEASPOON), "Paprika"),
           "cayenne" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Cayenne pepper"),
           "salt" to Ingredient(DataWithUnit(0.75, Unit.TEASPOON), "Salt"),
           "pepper" to Ingredient(DataWithUnit(0.75, Unit.TEASPOON), "black pepper"),
           "oil" to Ingredient("Oil to Fry"),
       ),
       instructions = listOf(),
       tags = mapOf(
           "Carnivorous" to TagType.PROTEIN,
           "American" to TagType.CUISINE,
           "Spicy" to TagType.FLAVOUR,
           "Fried" to TagType.TECHNIQUE,
           "Savory" to TagType.FLAVOUR,
       ),
       image = Res.drawable.SCPBP,
       ttt = TTT.TRIED,
   ).also{ r -> 
       r.instructions = listOf(
           "Soak [${r.getIngr("chicken")}] in [${r.getIngr("milk")}] and [${r.getIngr("tobasco")}] for 4 hours.",
           "Mix [${r.getIngr("breadcrumb")}], [${r.getIngr("corn flakes")}], [${r.getIngr("paprika")}], [${r.getIngr("cayenne")}], [${r.getIngr("salt")}], and [${r.getIngr("pepper")}] in a large bowl",
           "Drain Chicken and Dredge in the Breadcrumb Mixture. Return to Buttermilk briefly, then Cover again in Breadcrumb Mixture.",
           "Heat 2 Tbsp of Oil in a large skillet. Fry Chicken in a single layer about 5 minutes per side.",
       )
   },
   Recipe(
       title = "Beer Cheese",
       description = "Creamy melted Cheese and Beer creates a Tangy, delicious sauce.",
       prepTime = Duration.parse("10m"),
       cookTime = Duration.parse("20m"),
       servings = "Makes about 4 Cups",
       ingredients = mapOf(
           "butter" to Ingredient(DataWithUnit(4.0, Unit.TABLESPOON), "Butter"),
           "onion" to Ingredient(1.0, "Small Onion", "finely Diced"),
           "flour" to Ingredient(DataWithUnit(4.0, Unit.TABLESPOON), "Flour"),
           "beer" to Ingredient(DataWithUnit(2.0, Unit.CUP), "Light Beer"),
           "cream" to Ingredient(DataWithUnit(1.5, Unit.CUP), "Heavy Cream"),
           "garlic" to Ingredient(2.0, "Garlic Cloves", "Grated"),
           "spices" to Ingredient("Salt and Pepper to Taste"),
           "cheddar" to Ingredient(DataWithUnit(6.0, Unit.OUNCE), "Sharp Cheddar", "Grated"),
           "swiss" to Ingredient(DataWithUnit(6.0, Unit.OUNCE), "Swiss", "Grated")
       ),
       instructions = listOf(),
       tags = mapOf(
           "Vegetarian" to TagType.PROTEIN,
           "Creamy" to TagType.FLAVOUR,
           "American" to TagType.CUISINE,
           "German" to TagType.CUISINE,
           "Sauce" to TagType.TECHNIQUE,
           "Savory" to TagType.FLAVOUR,
           "Condiment" to TagType.COURSE,
           "Tangy" to TagType.FLAVOUR,
       ),
       image = Res.drawable.SCPBP,
       ttt = TTT.TRIED,
   ).also{ r ->
       r.instructions = listOf(
           "Melt [${r.getIngr("butter")}] in a large saucepan over medium. Add [${r.getIngr("onion")}] and cook until softened, 2-3 minutes.",
           "Add [${r.getIngr("flour")}] and stir to a Roux. Let it start to Brown, about 2 minutes.",
           "Whisk in [${r.getIngr("beer")}] until Smooth.",
           "Simmer out the Alcohol, about 5 minutes.",
           "Add [${r.getIngr("cream")}] and [${r.getIngr("garlic")}], and stir frequently as sauce thickens, about 10 minutes.",
           "Remove from heat, season to taste, and stir in the [${r.getIngr("cheddar")}] and [${r.getIngr("swiss")}] until completely melted.",
       )
   },
   Recipe(
       title = "Onion Tangles",
       description = "Battered and Fried Onion slices. Chaotic Onion Rings.",
       prepTime = Duration.parse("10m"),
       cookTime = Duration.parse("15m"),
       servings = "Make 2 Cups",
       ingredients = mapOf(
           "milk" to Ingredient(DataWithUnit(1.25, Unit.CUP), "Buttermilk"),
           "onion" to Ingredient(DataWithUnit(2.0, Unit.CUP), "Onion Halves", "thinly sliced"),
           "flour" to Ingredient(DataWithUnit(1.5, Unit.CUP), "Flour"),
           "salt" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Salt"),
           "pepper" to Ingredient("Pepper to Taste"),
           "oil" to Ingredient(DataWithUnit(3.0, Unit.CUP), "Oil", "for Frying"),
       ),
       instructions = listOf(),
       tags = mapOf(
           "American" to TagType.CUISINE,
           "Vegetarian" to TagType.PROTEIN,
           "Deep Fried" to TagType.TECHNIQUE,
           "Savory" to TagType.FLAVOUR
       ),
       image = Res.drawable.SCPBP,
       ttt = TTT.TRIED,
   ).also{ r -> 
       r.instructions = listOf(
           "Heat Frying Oil.",
           "Cut [${r.getIngr("onion")}] into Crescents.",
           "Soak Crescents in [${r.getIngr("milk")}] for 10 minutes, tossing regularly.",
           "Drain the Buttermilk and add [${r.getIngr("flour")}], [${r.getIngr("salt")}], [${r.getIngr("pepper")}], tossing Onions until coated.",
           "Fry Battered Onions in batches until Golden Brown, about 5-7 minutes."
       )
   },
)
