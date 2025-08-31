package com.menagerie.bakers.model.americas

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.aji_de_gallina
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val peruvianList = listOf<Recipe>(
   Recipe(
       title = "Ají de Gallina",
       description = "A Peruvian stew made with Ají Amarillo paste, giving it a rich yellow colour. Served with Walnuts, Black Olives, and Potatoes.",
       prepTime = Duration.parse("30m"),
       cookTime = Duration.parse("30m"),
       servings = "Serves 5",
       ingredients = mapOf(
           "protein" to Ingredient(DataWithUnit(1.5, Unit.POUND), "Protein of Choice", "Originally Chicken"),
           "potatoes" to Ingredient(4.0, "Yellow Potatoes"),

           "thickener header" to Ingredient("HEADER-Thickener"),
           "bread" to Ingredient(4.0, "White Bread Slices"),
           "milk" to Ingredient(DataWithUnit(0.75, Unit.CUP), "Evaporated Milk", "Not Dry Milk"),


           "sauce header" to Ingredient("HEADER-Sauce"),
           "broth" to Ingredient(DataWithUnit(4.0, Unit.CUP), "Stock"),
           "pepper" to Ingredient(4.0, "Yellow Ají Peppers"),
           "oil" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Vegetable Oil"),
           "garlic" to Ingredient(2.0, "Garlic Cloves", "Minced"),
           "onion" to Ingredient(1.0, "Large Onion", "finely Chopped"),
           "walnuts" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Walnuts", "Chopped"),
           "parmesan" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Parmesan", "Grated"),

           "sides header" to Ingredient("HEADER-To Serve"),
           "rice" to Ingredient(DataWithUnit(3.0, Unit.CUP), "White Rice", "Cooked"),
           "egg" to Ingredient(2.0, "Hard Boiled Eggs", "Quartered"),
           "olives" to Ingredient(10.0, "Black Olives"),
       ),
       instructions = listOf(),
       tags = mapOf(
           "Peruvian" to TagType.CUISINE,
           "Adaptable" to TagType.PROTEIN,
           "Creamy" to TagType.FLAVOUR,
           "Spicy" to TagType.FLAVOUR,
           "Entree" to TagType.COURSE,
           "Stew" to TagType.TECHNIQUE,
           "Savory" to TagType.FLAVOUR,
       ),
       image = Res.drawable.aji_de_gallina,
       ttt = TTT.TRIED,
   ).also{ r -> 
       r.instructions = listOf(
           "Cook [${r.getIngr("potatoes")}] until tender. Cool, Peel, Quarter, and Set Aside.",
           "Place [${r.getIngr("bread")}] in a bowl. Pour [${r.getIngr("milk")}] over to soak. Set Aside.",
           "Boil and Shred the Protein, if applicable. Reserve Stock.",

           "HEADER-Sauce",
           "Blend [${r.getIngr("pepper")}] with [${r.getIngr("oil")}] until Smooth. Transfer to a saucepan.",
           "Add the [${r.getIngr("garlic")}] and [${r.getIngr("onion")}] to the saucepan. Cook until soft.",
           "Take the Soaked Bread, [${r.getIngr("walnuts")}], [${r.getIngr("parmesan")}], and Blend until Smooth. Use more Milk, or the Stock, if needed.",
           "Add the Onion Mixture to the Blender with the Bread Mixture and Blend.",

           "HEADER-Finish & Serve",
           "Return the Mixture to the saucepan and add Stock [1.5 Cups]. Bring to a low simmer and add the Protein.",
           "Serve a portion with 1/2 Cup of Rice, some Potatoes, a Hard Boiled Egg Quarter, and Black Olives.",
       )
   }
)
