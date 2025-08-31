package com.menagerie.bakers.model.europe

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.spiceBag
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val irishList = listOf<Recipe>(
    Recipe(
        title = "Spice Bag",
        description = "Irish-Chinese Takeaway Dish of Chicken, Chips, and Veg in a bag with Salt and Chili spice.",
        prepTime = Duration.parse("15m"),
        cookTime = Duration.parse("15m"),
        servings = "Makes 10 Bags",
        ingredients = mapOf(

            "chicken header" to Ingredient("HEADER-Chicken"),
            "chicken" to Ingredient(DataWithUnit(2.0, Unit.KILOGRAM), "Chicken Pieces"),
            "anise" to Ingredient(4.0, "Star Anise"),
            "lemon juice" to Ingredient(2.0, "lemons, juiced", "lemon juice"),
            "eggs" to Ingredient(5.0, "Eggs", "beaten"),
            "flour" to Ingredient(DataWithUnit(250.0, Unit.GRAM), "Potato Flour"),
            "frying oil" to Ingredient("Oil for Frying"),
            "salt" to Ingredient("Salt"),

            "chips header" to Ingredient("HEADER-Chips"),
            "potatoes" to Ingredient(DataWithUnit(1.0, Unit.KILOGRAM), "Potatoes", "Skin On, Cut into strips"),

            "veggies header" to Ingredient("HEADER-Veg"),
            "red peppers" to Ingredient(2.0, "Red Peppers"),
            "green peppers" to Ingredient(2.0, "Green Peppers"),
            "shallots" to Ingredient(2.0, "Shallots"),

            "spice mix header" to Ingredient("HEADER-Spice Mix (Make Ahead)"),
            "spice mix salt" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Coarse Salt"),
            "white pepper" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "White Pepper"),
            "five spice" to Ingredient("1 Tsp Five Spice Powder"),
            "chili powder" to Ingredient(".5 Tsp Chili Powder"),
            "chilies" to Ingredient("4 Red Chillies, Fine Diced"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Irish" to TagType.CUISINE,
            "Chinese" to TagType.CUISINE,
            "Spicy" to TagType.FLAVOUR,
            "Salty" to TagType.FLAVOUR,
            "Deep Fried" to TagType.TECHNIQUE,
            "Stir Fried" to TagType.TECHNIQUE,
            "Carnivorous" to TagType.PROTEIN,
            "Entree" to TagType.COURSE,
            "Savory" to TagType.FLAVOUR,
            "Garlic" to TagType.FLAVOUR,
            "Street Food" to TagType.CUISINE
        ),
        image = Res.drawable.spiceBag,
        ttt = TTT.TRIED,
    ).also { r ->
        r.instructions = listOf(
            "Mix [${r.getIngr("eggs")}], with [${r.getIngr("lemon juice")}], and [${r.getIngr("anise")}]. Coat the Chicken in this wash.",
            "Toss the Chicken in the [${r.getIngr("flour")}], shaking off the excess.",
            "Deep Fry Chicken at 360\u00b0F for about 6 minutes",
            "Deep Fry The Chips.",
            "Fry Veg in a Wok. Add half the Spice Mix and toss to coat.",
            "Throw Everything in the Bag, tossing with the other half of the Spice Mix.",
        )
    }
)
