package com.menagerie.bakers.model.americas

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.coxhinas
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val brazilianList = listOf<Recipe>(
   Recipe(
       title = "Coxinha",
       description = "Brazilian style croquettes; Shredded chicken battered and fried.",
       prepTime = Duration.parse("2h"),
       cookTime = Duration.parse("1h"),
       servings = "Serves 8 to 12 People",
       ingredients = mapOf(
           "chicken header" to Ingredient("HEADER-Boiled Chicken"),
           "chicken" to Ingredient(DataWithUnit(600.0, Unit.GRAM), "Chicken"),
           "broth" to Ingredient(DataWithUnit(5.0, Unit.CUP), "Chicken Broth"),
           "carrot" to Ingredient(1.0, "Carrot(s)"),
           "onion" to Ingredient(1.0, "Onion(s)", "halved"),
           "bay" to Ingredient(2.0, "Bay Leaves"),

           "filling header" to Ingredient("HEADER-Filling"),
           "butter" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Butter"),
           "filling onion" to Ingredient(1.0, "Onion", "chopped"),
           "garlic" to Ingredient(2.0, "Garlic Cloves"),
           "lime" to Ingredient(DataWithUnit(1.5, Unit.TABLESPOON), "Lime Juice"),
           "cream cheese" to Ingredient(DataWithUnit(1.0, Unit.CUP), "Cream Cheese"),

           "batter header" to Ingredient("HEADER-Batter"),
           "flour" to Ingredient(DataWithUnit(3.0, Unit.CUP), "Flour"),
           "oil" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Oil"),
           "egg" to Ingredient(2.0, "Eggs"),
           "breadcrumbs" to Ingredient(DataWithUnit(3.0, Unit.CUP), "Bread Crumbs"),
       ),
       instructions = listOf(
       ),
       tags = mapOf(
           "Brazilian" to TagType.CUISINE,
           "Deep Fried" to TagType.TECHNIQUE,
           "Savory" to TagType.FLAVOUR,
           "Creamy" to TagType.FLAVOUR,
           "Appetizer" to TagType.COURSE,
           "Street Food" to TagType.CUISINE,
           "Carnivorous" to TagType.PROTEIN,
           "Croquette" to TagType.TECHNIQUE
       ),
       image = Res.drawable.coxhinas,
       ttt = TTT.TRIED,
   ).also{r -> 
       r.instructions = listOf(
           "HEADER-Chicken Boil",
           "Cover Chicken with the [${r.getIngr("broth")}]. Add [${r.getIngr("carrot")}], [${r.getIngr("onion")}], and [${r.getIngr("bay")}].",
           "Boil until Chicken is cooked through. Pull and set aside, straining and reserving the Broth.",

           "HEADER-Make Fillings",
           "Saute the [${r.getIngr("filling onion")}] and the [${r.getIngr("garlic")}] in [${r.getIngr("butter")}].",
           "Shred the Chicken. Mix in [${r.getIngr("lime")}] and [${r.getIngr("cream cheese")}], and the Garlic-Onion Mixture.",
           "Combine strained Broth with [${r.getIngr("flour")}], [${r.getIngr("oil")}], Salt and Pepper.",
           "In a pan over Medium heat, reduce the dough mixture until dried ever so slightly, pulling away from the walls of the pan.",
           "Chill the Chicken Mixture and the Dough for at least an hour, up to overnight.",

           "HEADER-Fry",
           "Once Chilled, make the Coxinhas. Take a Golf ball sized piece of dough, flattened into a round. Fill with about 1 Tbsp of filling",
           "Wrap up the sides into a teardrop, using a small amount of Milk or Water to seal the dough shut.",
           "Dip the Coxinha in beaten Egg Mixture, then roll in Breadcrumbs.",
           "Deep fry in batches at 365F, about 4 minutes per batch.",
       )
   }
)
