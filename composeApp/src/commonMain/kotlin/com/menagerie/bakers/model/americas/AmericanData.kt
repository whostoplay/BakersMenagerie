package com.menagerie.bakers.model.americas

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Chicken_And_Waffles
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.SCPBP
import bakersmenagerie.composeapp.generated.resources._10_strawberries
import bakersmenagerie.composeapp.generated.resources.bagels
import bakersmenagerie.composeapp.generated.resources.chicken_and_dumplings
import bakersmenagerie.composeapp.generated.resources.chicken_rochester
import bakersmenagerie.composeapp.generated.resources.midnight_garlic_noodles
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val americanList = listOf<Recipe>(
    Recipe(
        title = "Chicken & Waffles",
        description = "Southern Fried Chicken served on a Buttermilk Waffle, drenched in a hot Honey Butter.",
        ingredients = mapOf(
            "chicken" to Ingredient(8.0, "Chicken Breasts"),
            "waffles" to Ingredient(8.0, "Waffles"),

            "brine header" to Ingredient("HEADER-Buttermilk Brine"),
            "buttermilk" to Ingredient(DataWithUnit(2.0, Unit.CUP), "Buttermilk"),
            "brine salt" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Kosher Salt"),
            "brine garlic" to Ingredient(DataWithUnit(0.5, Unit.TABLESPOON), "Garlic Powder"),
            "brine onion" to Ingredient(DataWithUnit(0.5, Unit.TABLESPOON), "Onion Powder"),
            "brine spicy" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Hot Sauce or Chili Powder"),
            "brine paprika" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Smoked Paprika"),

            "crust header" to Ingredient("HEADER-Flour Crust"),
            "crust flour" to Ingredient(DataWithUnit(3.0, Unit.CUP), "Flour"),
            "crust cornstarch" to Ingredient(DataWithUnit(1.0/3.0, Unit.CUP), "Cornstarch"),
            "baking powder" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Baking Powder"),
            "crust garlic" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Garlic Powder"),
            "crust onion" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Onion Powder"),
            "crust salt" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Kosher Salt"),
            "crust pepper" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "freshly cracked black pepper"),

            "honey header" to Ingredient("HEADER-Spicy Honey Butter"),
            "honey" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Honey"),
            "chili powder" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Chili Powder"),
            "butter" to Ingredient(DataWithUnit(4.0, Unit.TABLESPOON), "Unsalted Butter"),
            "honey salt" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Kosher Salt"),
        ),
        instructions = listOf(
            ),
        tags = mapOf(
                "American" to TagType.CUISINE,
                "Entree" to TagType.COURSE,
                "Spicy" to TagType.FLAVOUR,
                "Savory" to TagType.FLAVOUR,
                "Fried" to TagType.TECHNIQUE,
                "Carnivorous" to TagType.PROTEIN,
                "Sweet" to TagType.FLAVOUR
        ),
        image = Res.drawable.Chicken_And_Waffles,
        cookTime = Duration.parse("20m"),
        prepTime = Duration.parse("8h"),
        servings = "Serves 6",
        ttt = TTT.TESTED,
    ).also { r -> 
        r.instructions = listOf(
            "HEADER-Brine",
            "Whisk the [${r.getIngr("buttermilk")}], [${r.getIngr("brine salt")}], [${r.getIngr("brine garlic")}], [${r.getIngr("brine onion")}], [${r.getIngr("brine spicy")}], and [${r.getIngr("brine paprika")}] together in a large mixing bowl.",
            "Add the [${r.getIngr("chicken")}] to the bowl, making sure every piece is covered in the Brine.",
            "Cover the bowl and let the Chicken marinate in the Buttermilk Brine from 1 hour to overnight in the fridge.",

            "HEADER-Coat & Fry",
            "In a dutch oven pot, heat up about half the pot's worth of Vegetable Oil. Allow the Oil to reach 350\u00b0F.",
            "In a mixing bowl whisk together [${r.getIngr("crust flour")}], [${r.getIngr("crust cornstarch")}], [${r.getIngr("baking powder")}], [${r.getIngr("crust garlic")}], [${r.getIngr("crust onion")}], [${r.getIngr("crust salt")}], and [${r.getIngr("crust pepper")}].",
            "Take each Chicken piece from the Brine and dredge into the seasoned Flour. Thoroughly coat the Chicken all over, then let rest on a plate for " +
                    "five minutes before frying.",
            "Fry the Chicken in the hot Oil (no more than about 4 per batch) until golden brown, crispy, and cooked through completely, about 8-9 minutes.",
            "Carefully take the Chicken out of the oil and place them on a baking sheet fitted with a wire rack and let cool slightly before serving. Repeat " +
                    "until all the Chicken is fried.",

            "HEADER-Finish & Serve",
            "In a small saucepan, melt [${r.getIngr("butter")}] over medium heat with [${r.getIngr("honey")}], [${r.getIngr("chili powder")}], and [${r.getIngr("honey salt")}]. Whisk well.",
            "Lower the temperature to 'warm/low' heat and keep for serving. [Make sure to keep warm, as sauce will solidify very quickly]",
            "Make the Belgian Waffles and serve the Chicken on top of the waffles, then drizzle generously with Spicy Honey Butter Sauce.",
        )
    },

    Recipe(
        title = "Ragin' Cajun Pasta",
        description = "Short Pasta in a Creamy Cajun Wine and Tomato Sauce.",
        ingredients = mapOf(
            "pasta" to Ingredient(DataWithUnit(1.0, Unit.POUND), "Pasta"),
            "wine" to Ingredient(DataWithUnit(2.0, Unit.CUP), "White Wine"),
            "cream" to Ingredient(DataWithUnit(1.0, Unit.CUP), "Heavy Cream"),
            "tomato paste" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Tomato Paste"),
            "garlic" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Garlic Powder"),
            "onion" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Onion Powder"),
            "cajun" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Cajun Spice"),
            "paprika" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Paprika"),
            "lemon" to Ingredient(1.0, "cap Lemon Juice"),
            "flour" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Flour"),
            "butter" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Butter"),
        ),
        instructions = listOf(),
        prepTime = Duration.parse("20m"),
        cookTime = Duration.parse("30m"),
        tags = mapOf(
            "American" to TagType.CUISINE,
            "Cajun" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Creamy" to TagType.FLAVOUR,
            "Savory" to TagType.FLAVOUR,
            "Spicy" to TagType.FLAVOUR,
            "Saucier" to TagType.TECHNIQUE,
            "Sauce" to TagType.TECHNIQUE,
            "Vegetarian" to TagType.PROTEIN,
        ),
        image = Res.drawable._10_strawberries,
        servings = "Makes Pasta for 4",
        ttt = TTT.TRUE,
    ).also{ r -> 
        r.instructions = listOf(
            "Cook Pasta to al dente.",
            "In a saucepan, melt [${r.getIngr("butter")}], then add [${r.getIngr("flour")}].",
            "Add [${r.getIngr("wine")}], reduce.",
            "Add [${r.getIngr("cream")}] and [${r.getIngr("tomato paste")}], reduce.",
            "Add [${r.getIngr("onion")}], [${r.getIngr("garlic")}], [${r.getIngr("cajun")}], and [${r.getIngr("paprika")}].",
            "Stir in Pasta",
        )
    },

    Recipe(
        title = "Midnight Garlic Noodles",
        description = "Garlicky, Oily, Rich Umami Noodles",
        ingredients = mapOf(
            "salt" to Ingredient("Sea Salt"),
            "pasta" to Ingredient(DataWithUnit(12.0, Unit.OUNCE), "Wheat Pasta"),
            "pasta water" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Pasta water", "reserved from cooking"),
            "miso" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Burnt Miso"),
            "garlic" to Ingredient(15.0, "Cloves Garlic Confit"),
            "garlic oil" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Garlic Oil", "sauce binder"),
            "garlic oil2" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Garlic Oil", "for sauce and pasta heating"),
            "butter" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Unsalted Butter"),
            "light salt" to Ingredient("Fleur de Sel"),
            "parmesan" to Ingredient("Parmesan Cheese"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "American" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Umami" to TagType.FLAVOUR,
            "Savory" to TagType.FLAVOUR,
            "Vegetarian" to TagType.PROTEIN,
            "Oily" to TagType.FLAVOUR,
        ),
        prepTime = Duration.parse("10m"),
        cookTime = Duration.parse("15m"),
        image = Res.drawable.midnight_garlic_noodles,
        servings = "Makes 2 Bowls",
        ttt = TTT.TESTED,
        linkedRecipes = listOf(
            burntMiso
        )
    ).also{ r -> 
        r.instructions = listOf(
            "Cook [${r.getIngr("pasta")}] to al dente",
            "Run [${r.getIngr("miso")}], [${r.getIngr("garlic")}], and [${r.getIngr("garlic oil")}] in blender until smooth.",
            "Add [${r.getIngr("butter")}] and [${r.getIngr("pasta water")}], blend again.",
            "Heat ${r.getIngr("garlic oil2")} in a skillet. Add the Garlic-Miso Sauce from above. Use tongs to transfer Pasta directly to the skillet.",
            "Season with Fleur de Sel and cover with Parmesan Cheese.",
        )
    },

    Recipe(
        title = "Chicken and Dumpling Soup",
        description = "Southern Style Chicken and Biscuits in Soup.",
        prepTime = Duration.parse("20m"),
        cookTime = Duration.parse("40m"),
        servings = "6 People",
        ingredients = mapOf(
            "soup header" to Ingredient("HEADER-Soup"),
            "olive oil" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Olive Oil"),
            "chicken" to Ingredient(DataWithUnit(2.0, Unit.POUND), "Chicken Breast"),
            "butter" to Ingredient(DataWithUnit(5.0, Unit.TABLESPOON), "Butter"),
            "onion" to Ingredient(DataWithUnit(1.0, Unit.CUP), "Yellow Onion", "Diced"),
            "carrot" to Ingredient(DataWithUnit(1.0, Unit.CUP), "Carrot", "Diced"),
            "celery" to Ingredient(DataWithUnit(1.0, Unit.CUP) ,"Celery", "Diced"),
            "garlic" to Ingredient(3.0, "Garlic cloves"),
            "worchestershire" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Worcestershire Sauce"),
            "hot sauce" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Hot Sauce"),
            "flour" to Ingredient(DataWithUnit(1.0/3.0, Unit.CUP), "Flour"),
            "broth" to Ingredient(DataWithUnit(4.5, Unit.CUP), "Chicken Broth"),
            "half and half" to Ingredient(DataWithUnit(1.5, Unit.CUP), "Half and Half"),
            "peas" to Ingredient(DataWithUnit(0.75, Unit.CUP), "Peas"),

            "seasonings header" to Ingredient("HEADER-Seasonings"),
            "onion powder" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Onion Powder"),
            "basil" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Basil"),
            "parsley" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Parsley"),
            "thyme" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Thyme"),
            "rosemary" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Rosemary"),
            "mustard" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Mustard Powder"),

            "dumpling header" to Ingredient("HEADER-Dumplings"),
            "dumpling flour" to Ingredient(DataWithUnit(2.0, Unit.CUP), "Cake Flour"),
            "baking powder" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Baking Powder"),
            "baking soda" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Baking Soda"),
            "salt" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Salt"),
            "garlic powder" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Garlic Powder"),
            "sugar" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Sugar"),
            "sour cream" to Ingredient(DataWithUnit(0.75, Unit.CUP), "Sour Cream", "Cold"),
            "milk" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Cold Milk"),
            "dumpling butter" to Ingredient(DataWithUnit(4.0, Unit.TABLESPOON), "Butter", "Melted"),

        ),
        instructions = listOf(),
        tags = mapOf(
            "American" to TagType.CUISINE,
            "Soup" to TagType.COURSE,
            "Savory" to TagType.FLAVOUR,
            "Creamy" to TagType.FLAVOUR,
            "Carnivorous" to TagType.PROTEIN,
        ),
        image = Res.drawable.chicken_and_dumplings,
        ttt = TTT.TRIED
    ).also{ r -> 
        r.instructions = listOf(
            "HEADER-Prep",
            "Boil the Chicken. Season to taste and shred.",
            "Combine All from Seasonings and Set Aside",

            "HEADER-Soup",
            "Melt the [${r.getIngr("butter")}] in a large pot. Add the [${r.getIngr("onion")}], [${r.getIngr("carrot")}], and [${r.getIngr("celery")}] and cook for about 5 minutes.",
            "Add the [${r.getIngr("garlic")}], [${r.getIngr("worchestershire")}], [${r.getIngr("hot sauce")}], and the Seasonings, and cook for another minute.",
            "Add the [${r.getIngr("flour")}] and toss to coat. Cook for another 2 minutes.",
            "Add the [${r.getIngr("broth")}] and stir thoroughly. Add the [${r.getIngr("half and half")}].",
            "Add the [${r.getIngr("peas")}] and bring to a boil. Simmer while you make the Dumplings.",

            "HEADER-Dumplings",
            "Combine [${r.getIngr("dumpling flour")}], [${r.getIngr("baking soda")}], [${r.getIngr("baking powder")}], [${r.getIngr("salt")}], [${r.getIngr("garlic powder")}], and [${r.getIngr("sugar")}] in a bowl.",
            "Add [${r.getIngr("milk")}], [${r.getIngr("sour cream")}], and [${r.getIngr("dumpling butter")}] to the bowl and fold into a light dough.",
            "At this point, you should add the Chicken into the Soup.",
            "Using a Scoop, take a ball of Dumpling Dough and drop it into the Soup. Ladle a bit of liquid over each.",
            "Cover and Simmer for 15 minutes, or until everything is cooked through.",
        )
    },

    Recipe(
        title = "Spicy Chicken Pretzel Bacon Pub Sandwich",
        description = "Spicy Chicken Cutlets on a Pretzel Bun with Bacon, Muenster, Beer Cheese, and Onion Tangles. See Linked Recipes for Ingredients. Cook/Prep Times assume you've already started the pretzel dough rising.",
        prepTime = Duration.parse("20m"),
        cookTime = Duration.parse("20m"),
        servings = "Makes 6 Sandwiches",
        ingredients = mapOf(
            "bun" to Ingredient(6.0, "Pretzel Buns", "Recipe Included"),
            "chicken" to Ingredient(6.0, "6 Chicken Cutlets", "Recipe Included"),
            "beer cheese" to Ingredient(DataWithUnit(4.0, Unit.CUP), "Beer Cheese", "Recipe Included"),
            "onions" to Ingredient(DataWithUnit(2.0, Unit.CUP), "Onion Tangles", "Recipe Included"),
            "muenster" to Ingredient(6.0, "Muenster Cheese Slices"),
            "bacon" to Ingredient(6.0, "Bacon Slices"),
            "honey mustard" to Ingredient("Honey Mustard"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Spicy" to TagType.FLAVOUR,
            "Creamy" to TagType.FLAVOUR,
            "American" to TagType.CUISINE,
            "Carnivorous" to TagType.PROTEIN,
            "Entree" to TagType.COURSE,
            "Savory" to TagType.FLAVOUR,
        ),
        image = Res.drawable.SCPBP,
        linkedRecipes = SCPBP,
        ttt = TTT.TRIED,
    ).also{r -> 
        r.instructions = listOf(
            "HEADER-Prep",
            "Start by making the Pretzel Buns, if making from scratch",
            "Prep the Onions and Chicken while the Pretzel Dough is rising.",
            "When Pretzels enter the Oven, make the Cheese Sauce, Bacon, and Fry the Onion Tangles.",
            "When the Pretzels are about 10 minutes away from done, fry the Chicken",

            "HEADER-Assembly",
            "Slice Pretzel Bun in half. Layer 1 Chicken Cutlet, Honey Mustard to taste, then a slice of Bacon.",
            "Add some Onion Tangles, then a slice of Muenster Cheese. Toast, open faced, until Cheese melts.",
            "Top with Beer Cheese and top bun and Serve.",
        )
    },

    Recipe(
        title = "Honey Boiled Bagels",
        description = "New York Style Honey Kettle Boiled Bagels. Try them with Everything Seasoning!",
        prepTime = Duration.parse("2h 15m"),
        cookTime = Duration.parse("25m"),
        servings = "Makes 8 Bagels",
        ingredients = mapOf(
            "dough header" to Ingredient("HEADER-Dough"),
            "water" to Ingredient(DataWithUnit(1.5, Unit.CUP), "Warm Water"),
            "yeast" to Ingredient(DataWithUnit(2.75, Unit.TEASPOON), "Active Yeast", "2.75tsp = 1 Packet"),
            "flour" to Ingredient(DataWithUnit(4.0, Unit.CUP), "Bread Flour"),
            "sugar" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Brown Sugar"),
            "salt" to Ingredient(DataWithUnit(2.0, Unit.TEASPOON), "Salt"),
            "olive oil" to Ingredient("Olive Oil to Coat"),
            "eggs" to Ingredient(1.0, "Egg Whites", "to wash"),

            "bath header" to Ingredient("HEADER-Water Bath"),
            "bath water" to Ingredient(DataWithUnit(2.0, Unit.QUART), "Water"),
            "honey" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Honey"),

            "topping header" to Ingredient("HEADER-Topping"),
            "seasoning" to Ingredient("Everything Seasoning"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Baked" to TagType.TECHNIQUE,
            "American" to TagType.CUISINE,
            "Vegetarian" to TagType.PROTEIN,
            "Bread" to TagType.COURSE,
        ),
        image = Res.drawable.bagels,
        linkedRecipes = everythingSeasoning,
        ttt = TTT.TRUE
    ).also{ r -> 
        r.instructions = listOf(
            "Whisk together [${r.getIngr("water")}] and [${r.getIngr("yeast")}] in Stand Mixer Bowl. Let Stand for 5 minutes.",
            "Add [${r.getIngr("flour")}], [${r.getIngr("sugar")}], and [${r.getIngr("salt")}]. Beat on low for 2 minutes. Knead on Medium for 7 minutes.",
            "Grease a bowl and turn out the Dough into it. Cover and let Rise for 2 Hours",
            "Preheat the Oven to 425F. Start Boiling the Water Bath.",
            "Shape Bagels, laying out on a parchment lined baking sheet.",
            "Boil each Bagel 1 minute per side.",
            "Brush Bagel tops with [${r.getIngr("eggs")}], and cover with Seasoning, if using.",
            "Bake for 23 minutes.",
        )
    },

    Recipe(
        title = "Outback Style Shrimp",
        description = "Outback Style Shrimp on the Barbie with Remoulade Sauce.",
        prepTime = Duration.parse("10m"),
        cookTime = Duration.parse("5m"),
        servings = "Makes 1 lb of Shrimp",
        ingredients = mapOf(
            "shrimp" to Ingredient(DataWithUnit(1.0, Unit.POUND), "Shrimp"),
            "lemon" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Lemon Juice"),
            "butter" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Butter", "melted, cooled"),

            "seasoning header" to Ingredient("HEADER-Seasoning"),
            "salt" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Salt"),
            "garlic" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Garlic powder"),
            "onion" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Onion Powder"),
            "black pepper" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Black Pepper"),
            "chili powder" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Chili Powder"),
            "coriander" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Coriander", "Ground"),
            "cayenne" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Cayenne pepper"),
            "allspice" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Allspice", "Ground"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "Savory" to TagType.FLAVOUR,
            "Appetizer" to TagType.COURSE,
            "American" to TagType.CUISINE,
            "Grilled" to TagType.TECHNIQUE,
            "Carnivorous" to TagType.PROTEIN,
            "Spicy" to TagType.FLAVOUR,
        ),
        image = Res.drawable._10_strawberries,
        linkedRecipes = listOf(
            remouladeSauce
        ),
        ttt = TTT.TESTED,
    ).also{ r-> 
        r.instructions = listOf(
            "Preheat and grease the grill. Combine all Seasoning ingredients and Set Aside.",
            "Combine [${r.getIngr("butter")}] and [${r.getIngr("lemon")}] and Toss with the [${r.getIngr("shrimp")}].",
            "Skewer the Shrimp and coat with seasoning. Grill about 2 minutes per side",
        )
    },

    Recipe(
        title = "Chicken Rochester | Chicken French",
        description = "Pan-fried chicken cutlets in a rich lemon-butter sauce, often served with pasta.",
        prepTime = Duration.parse("20m"),
        cookTime = Duration.parse("40m"),
        servings = "Serves 4",
        ingredients = mapOf(
            "chicken header" to Ingredient("HEADER-Chicken"),
            "chicken" to Ingredient(4.0, "Chicken Breasts"),
            "egg" to Ingredient(1.0, "1 large Eggs"),
            "milk" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Milk"),
            "salt" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Salt"),
            "pepper" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Pepper"),
            "flour" to Ingredient(DataWithUnit(0.5, Unit.CUP), "All-Purpose Flour"),
            "butter" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Unsalted Butter"),
            "olive oil" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "Olive Oil"),

            "sauce header" to Ingredient("HEADER-Sauce"),
            "sauce butter" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Unsalted Butter", "sauce"),
            "sauce butter finisher" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Unsalted Butter", "sauce finisher"),
            "sauce onion" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Sweet Onion", "Minced"), 
            "sauce flour" to Ingredient(DataWithUnit(2.0, Unit.TABLESPOON), "All-Purpose Flour"),
            "wine" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Dry White Wine"),
            "lemon" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Lemon Juice", "fresh Squeezed"),
            "broth" to Ingredient(DataWithUnit(2.0, Unit.CUP), "Chicken Broth"),
            "spice" to Ingredient("Salt and Pepper to taste"),
            "parsley" to Ingredient("Minced Fresh Parsley Leaves", "for garnish"),
            "lemon slices" to Ingredient("Sliced Lemon", "for garnish")
        ),
        instructions = listOf(),
        tags = mapOf(
            "American" to TagType.CUISINE,
            "French" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Pan Fried" to TagType.TECHNIQUE,
            "Sauce" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
            "Tangy" to TagType.FLAVOUR,
            "Creamy" to TagType.FLAVOUR,
            "Carnivorous" to TagType.PROTEIN,
            "Herby" to TagType.FLAVOUR,
        ),
        image = Res.drawable.chicken_rochester,
        ttt = TTT.TRUE,
    ).also{ r -> 
        r.instructions = listOf(
            "HEADER-Chicken",
            "In a shallow bowl, whisk together the [${r.getIngr("egg")}] and [${r.getIngr("milk")}]. Set aside.",
            "Combine the [${r.getIngr("salt")}], [${r.getIngr("pepper")}], and [${r.getIngr("flour")}] in a separate shallow bowl and place next to the egg wash. Line a baking sheet with paper towels and set aside.",
            "In a large skillet, heat [${r.getIngr("butter")}] and [${r.getIngr("olive oil")}] over medium heat until the Butter is melted and the foaming stops.",
            "Using tongs, dredge the Chicken Cutlets in the Flour mixture, shaking off the excess. Dip the Chicken in the Egg mixture, allowing the extra Egg to drip back into the bowl. Transfer to the Flour once again, turning to coat. Shake off the extra Flour and place in the hot skillet.",
            "Cook 2 or 3 Cutlets at a time, turning once, until the Chicken is well browned, about 3 minutes on each side. Transfer to the prepared paper-towel lined baking sheet. Repeat, adding more Butter and Olive Oil if needed until all Chicken is cooked. Set Chicken aside. Discard the grease and wipe out the skillet with clean paper towels.",

            "HEADER-Sauce",
            "Add [${r.getIngr("sauce butter")}] to the now empty skillet over medium heat. Add the [${r.getIngr("sauce onion")}] and cook, stirring occasionally, until soft.",
            "Add [${r.getIngr("sauce flour")}] and stir for 2 minutes. Add the [${r.getIngr("wine")}], [${r.getIngr("lemon")}], and [${r.getIngr("broth")}]. Increase the temperature to medium-high and bring to a boil, stirring constantly.",
            "Reduce the heat to medium and cook the Sauce, stirring frequently, until it is reduced by half and slightly thickened, about 10 minutes.",
            "Pour the Sauce through a fine mesh sieve to remove the onions if desired. Return the Sauce to the pan and reduce the heat to low. Add the [${r.getIngr("sauce butter finisher")}] to the Sauce. Stir gently until melted. Check the seasoning and add Salt and Pepper as needed. The Lemon flavor will be intense.",
            "Reserve Half the Sauce for Pasta.",
            "Add the Chicken Cutlets to the Sauce and heat gently for 4 to 5 minutes, turning once, or until heated through. Top the Chicken with sautéed Lemon slices and garnish with minced Parsley and plenty of fresh ground Black Pepper.",

            "HEADER-Serving",
            "Serve with a long pasta, served tossed in the other half of the Lemon Sauce."
        )
    },

    Recipe(
        title = "Beau Jo’s Mountain Pie",
        description = "A thick-crusted personal pizza with a sweet and garlicky sauce, perfect for dipping in honey.",
        prepTime = Duration.parse("30m"),
        cookTime = Duration.parse("15m"),
        servings = "Makes 3 Personal Pizzas",
        ingredients = mapOf(
            "white flour" to Ingredient(DataWithUnit(3.0, Unit.CUP), "White Flour", "All-Purpose or Semolina"),
            "wheat flour" to Ingredient(DataWithUnit(3.0, Unit.CUP), "Whole-Wheat Flour"),
            "water" to Ingredient(DataWithUnit(2.0, Unit.CUP), "Water"),
            "olive oil" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Olive Oil"),
            "honey" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Honey"),
            "yeast" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Yeast", "Quick or Regular"),
            "salt" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Salt"),
            "pepper" to Ingredient(DataWithUnit(1.0, Unit.TEASPOON), "Pepper"),
            "pizza sauce" to Ingredient("Pizza Sauce", "Sweet and Garlicky is traditional"),
            "toppings" to Ingredient("Pizza Toppings"),
            "cheese" to Ingredient("Cheese", "traditionally Mozzarella"),
            "side honey" to Ingredient("Extra Honey for Dipping")
        ),
        instructions = listOf(),
        tags = mapOf(
            "American" to TagType.CUISINE,
            "Baked" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
            "Sweet" to TagType.FLAVOUR,
            "Garlic" to TagType.FLAVOUR,
            "Vegetarian" to TagType.PROTEIN,
            "Bread" to TagType.COURSE,
        ),
        image = Res.drawable._10_strawberries, // Replace with your image resource
        ttt = TTT.TESTED,
    ).also{ r -> 
        r.instructions = listOf(
            "Preheat oven with pizza stone to 500+ degrees F.",
            "Follow instructions to activate [${r.getIngr("yeast")}], if any. If this involves soaking the yeast in liquid, add yeast into wet ingredients. Otherwise, add yeast to dry ingredients.",
            "In a very large bowl, mix all of the dry ingredients ([${r.getIngr("white flour")}], [${r.getIngr("wheat flour")}], [${r.getIngr("salt")}], [${r.getIngr("pepper")}], [${r.getIngr("yeast")}]) together well.",
            "In a separate bowl, mix together the wet ingredients, minus the honey ([${r.getIngr("water")}], [${r.getIngr("olive oil")}], [${r.getIngr("yeast")}]).",
            "While mixing, combine the wet and dry ingredients.",
            "Add the [${r.getIngr("honey")}].",
            "Continue to mix (preferably with a dough hook) for 7-10 minutes. If needed, also knead by hand (like any other bread). The dough should be firm and not stick to your fingers.",
            "Roll the dough into a ball. Place it into a lightly-oiled bowl. Score the top, loosely cover with plastic wrap, and let rise for 20 minutes.",
            "Cut dough into 3 equal pieces. Take one piece, and keep the other two covered.",
            "Flour your counter, and roll the crust to 0.125 inch thickness (thicker than you’d expect). Use a dinner plate to mark a circle, and cut any excess dough 3” wider than the plate.",
            "Using a fork, sporadically score holes into the dough within the inner circle.",
            "Cut a slit from the outer circle to the inner circle.",
            "Fold the edge of the slit over, and crimp the edge. If desired, feel free to stuff crust with extra Cheese.",
            "Add Sauce, Toppings, and Cheese. Bake pizza for 7-15 minutes until Cheese is bubbly and crust is crispy.",
            "Repeat steps 10-14 for additional 2 pizzas.",
            "Serve with additional Honey to dip leftover crust into."
        )
    },

    Recipe(
        title = "Cheesy Cajun Garlic Bread",
        description = "A flavorful and cheesy garlic bread with a Cajun kick, perfect as an appetizer or side dish.",
        prepTime = Duration.parse("10m"),
        cookTime = Duration.parse("10m"),
        servings = "Serves 6-8",
        ingredients = mapOf(
            "baguette" to Ingredient(DataWithUnit(12.0, Unit.OUNCE), "French Baguette", "12.0oz = 1 large or 2 small"),
            "butter" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Butter", "softened; 0.5c = 1 stick"),
            "garlic powder" to Ingredient(DataWithUnit(1.5, Unit.TEASPOON), "Garlic Powder"),
            "seasoning" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Cajun Seasoning"),
            "parsley" to Ingredient(DataWithUnit(0.5, Unit.TEASPOON), "Dried Parsley"),
            "parmesan" to Ingredient(DataWithUnit(0.25, Unit.CUP), "Parmesan Cheese", "shredded")
        ),
        instructions = listOf(),
        tags = mapOf(
            "American" to TagType.CUISINE,
            "Bread" to TagType.COURSE,
            "Appetizer" to TagType.COURSE,
            "Baked" to TagType.TECHNIQUE,
            "Garlic" to TagType.FLAVOUR,
            "Savory" to TagType.FLAVOUR,
            "Spicy" to TagType.FLAVOUR,
            "Creamy" to TagType.FLAVOUR,
            "Vegetarian" to TagType.PROTEIN,
        ),
        image = Res.drawable._10_strawberries, // Replace with your image resource
        ttt = TTT.TESTED
    ).also{ r -> 
        r.instructions = listOf(
            "Preheat oven to 375 degrees F. Line a baking sheet with foil or parchment paper.",
            "Cut [${r.getIngr("baguette")}] into 1 inch slices, but only cutting 3/4 of the way through. Be sure not to cut all the way through.",
            "In a small bowl, combine [${r.getIngr("butter")}], [${r.getIngr("garlic powder")}], [${r.getIngr("seasoning")}], and [${r.getIngr("parsley")}]. Mix well.",
            "Using a brush or knife, spread Butter mixture evenly in between the slices and over the top of the loaf.",
            "Sprinkle the top of the loaf with [${r.getIngr("parmesan")}].",
            "Place Garlic Bread on prepared baking pan and bake for 8-10 minutes or until the Cheese is melted and the bread starts to turn golden brown.",
            "Tear or cut into pieces and serve warm."
        )
    }
)
