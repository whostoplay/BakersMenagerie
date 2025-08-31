package com.menagerie.bakers.model.americas

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources._10_strawberries
import bakersmenagerie.composeapp.generated.resources.tinga
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val mexicanList = listOf<Recipe>(
   Recipe(
       title = "Elote | Street Corn",
       description = "Grilled Street Corn with Cream Sauce and Chili Spices.",
       prepTime = Duration.parse("15m"),
       cookTime = Duration.parse("6m"),
       servings = "6 Ears",
       ingredients = mapOf(
           "corn" to Ingredient(6.0, "Medium Ears Sweet Corn"),
           "crema" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Mexican Crema", "Sour Cream"),
           "mayo" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Mayonnaise"),
           "cilantro" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Cilantro", "Chopped"),
           "garlic" to Ingredient(2.0, "Garlic Cloves"),
           "chipotle powder" to Ingredient(DataWithUnit(0.25, Unit.TABLESPOON), "Chipotle Powder", "or to taste"),
           "lime zest" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Lime Zest", "grated"),
           "lime juice" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Lime Juice"),
           "cotija cheese" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Cotija Cheese", "crumbled"),
           "lime wedge" to Ingredient("Lime Wedges", "to serve")
       ),
       instructions = listOf(),
       tags = mapOf(
           "Mexican" to TagType.CUISINE,
           "Spicy" to TagType.FLAVOUR,
           "Grilled" to TagType.TECHNIQUE,
           "Street Food" to TagType.CUISINE,
           "Appetizer" to TagType.COURSE,
           "Vegetarian" to TagType.PROTEIN,
           "Creamy" to TagType.FLAVOUR,
           "Savory" to TagType.FLAVOUR
       ),
       image = Res.drawable._10_strawberries,
       ttt = TTT.TESTED
   ).also{r -> 
       r.instructions = listOf(
           "In a bowl, whisk together the [${r.getIngr("crema")}], [${r.getIngr("mayo")}], [${r.getIngr("cilantro")}], [${r.getIngr("garlic")}], [${r.getIngr("chipotle powder")}], [${r.getIngr("lime zest")}] and [${r.getIngr("lime juice")}]. Taste and season the mixture with Salt if needed. (Crema has a little Salt already, so add extra judiciously.) Set aside.",
           "Grill the Corn, about 3 minutes per side, until browned",
           "Slather with Crema Mixture, crumbled Cotija, and Chipotle Powder. Serve with Lime Wedges"
       )
   },

   Recipe(
       title = "Chicken Tinga",
       description = "Shredded Chicken in a Smoky Chipotle Tomato sauce.",
       ingredients = mapOf(
           "chicken" to Ingredient(4.0, "Chicken Breasts"),
           "oil" to Ingredient(DataWithUnit(5.0, Unit.TABLESPOON), "olive oil"),
           "onion" to Ingredient(1.5, "Onions", "sliced"),
           "tomato" to Ingredient(5.0, "Roma Tomatoes"),
           "chiles" to Ingredient(1.0, "Can Chipotle chiles in adobo", "1 can = 7oz"),
           "garlic" to Ingredient(3.0, "Garlic Cloves"),
           "salt" to Ingredient(DataWithUnit(1.5, Unit.TEASPOON), "salt"),
           "oregano" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Mexican Oregano"),
           "thyme" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Dried Thyme"),
           "marjoram" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Dried Marjoram"),
           "pepper" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Black Pepper"),
           "beans" to Ingredient(1.0, "can Refried Beans"),
           "toast" to Ingredient("Small, thick cut slices of Toast")
       ),
       instructions = listOf(),
       prepTime = Duration.parse("20m"),
       cookTime = Duration.parse("45m"),
       tags = mapOf(
           "Mexican" to TagType.CUISINE,
           "Entree" to TagType.COURSE,
           "Spicy" to TagType.FLAVOUR,
           "Savory" to TagType.FLAVOUR,
           "Sauce" to TagType.TECHNIQUE,
           "Carnivorous" to TagType.PROTEIN
       ),
       image = Res.drawable.tinga,
       servings = "Serves 5",
       ttt = TTT.TESTED,
   ).also{ r -> 
       r.instructions = listOf(
           "Bring a pot of salty water to a boil and add the Chicken Breasts. Let the Chicken simmer until cooked through. Skim the foam as it boils.",
           "While the Chicken cooks, place the [${r.getIngr("tomato")}] in a medium saucepan, cover with water, bring to a simmer and cook for 8-10 minutes, until soft.",
           "Slice the [${r.getIngr("onion")}] thinly. Heat the [${r.getIngr("oil")}] in a large pan and add the Onions. Cook until soft and translucent for 5-6 minutes.",
           "In a blender, throw the [${r.getIngr("tomato")}], [${r.getIngr("garlic")}], [${r.getIngr("salt")}], [${r.getIngr("pepper")}], and [${r.getIngr("chiles")}]. Blend.",
           "Taste the Salsa for Salt and adjust as necessary.",
           "Pour the Salsa over [${r.getIngr("onion")}]. Add [${r.getIngr("oregano")}], [${r.getIngr("marjoram")}], [${r.getIngr("thyme")}], and [${r.getIngr("pepper")}]. Simmer the sauce for 7-8 minutes, stirring occasionally.",
           "Take the Chicken out of the broth, and shred the meat with two forks. Add it to the sauce and mix well.",
           "Serve over fresh, hot toast, with a layer of Refried beans."
       )
   }
)
