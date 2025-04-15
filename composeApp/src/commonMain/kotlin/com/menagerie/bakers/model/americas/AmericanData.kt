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
import com.menagerie.bakers.model.TTT
import kotlin.time.Duration

val americanList = listOf<Recipe>(
//    Recipe(
//        title = "Chicken & Waffles",
//        description = "Southern Fried Chicken served on a Buttermilk Waffle, drenched in a hot Honey Butter.",
//        ingredients = listOf(
//            "8 Chicken Breasts",
//            "8 Waffles",
//
//            "HEADER-Buttermilk Brine",
//            "2 Cups (480 mL) Buttermilk",
//            "1 Tbsp Kosher Salt",
//            "0.5 Tbsp Garlic Powder",
//            "0.5 Tbsp Onion Powder",
//            "1 Tbsp Hot Sauce or Chili Powder",
//            "1 Tsp Smoked Paprika",
//
//            "HEADER-Flour Crust",
//            "3 Cups (384 g) Flour",
//            "0.33 Cup (43 g) Cornstarch",
//            "2 Tsp Baking Powder",
//            "2 Tsp Garlic Powder",
//            "2 Tsp Onion Powder",
//            "2 Tsp Kosher Salt",
//            "2 Tsp freshly cracked Black Pepper",
//
//            "HEADER-Spicy Honey Butter",
//            "0.25 Cups (85 g) Honey",
//            "0.5 Tsp Chili Powder",
//            "4 Tbsp (57 g) Unsalted Butter",
//            "0.5 Tsp Kosher Salt",
//        ),
//        instructions = listOf(
//
//            "HEADER-Brine",
//            "Whisk the Buttermilk [2 Cups], Kosher Salt [1 Tbsp], Garlic Powder [0.5 Tbsp], Onion Powder [0.5 Tbsp], Hot Sauce [1 Tbsp], and Smoked Paprika" +
//                    " [1 Tsp] together in a large mixing bowl.",
//            "Add the Chicken Breast [8] to the bowl, making sure every piece is covered in the Brine.",
//            "Cover the bowl and let the Chicken marinate in the Buttermilk Brine from 1 hour to overnight in the fridge.",
//
//            "HEADER-Coat & Fry",
//            "In a dutch oven pot, heat up about half the pot's worth of Vegetable Oil. Allow the Oil to reach 350 degrees F.",
//            "In a mixing bowl whisk together Flour [3 Cups], Cornstarch [0.33 Cups], Baking Powder [2 Tsp], and Seasonings.",
//            "Take each Chicken piece from the Brine and dredge into the seasoned Flour. Thoroughly coat the Chicken all over, then let rest on a plate for " +
//                    "five minutes before frying.",
//            "Fry the Chicken in the hot Oil (no more than about 4 per batch) until golden brown, crispy, and cooked through completely, about 8-9 minutes.",
//            "Carefully take the Chicken out of the oil and place them on a baking sheet fitted with a wire rack and let cool slightly before serving. Repeat " +
//                    "until all the Chicken is fried.",
//
//            "HEADER-Finish & Serve",
//            "In a small saucepan, melt Butter [4 Tbsp] over medium heat with Honey [0.25 Cups], Chili Powder [0.5 Tsp], and Salt [ 0.5 Tsp]. Whisk well.",
//            "Lower the temperature to 'warm/low' heat and keep for serving. [Make sure to keep warm, as sauce will solidify very quickly]",
//            "Make the Belgian Waffles and serve the Chicken on top of the waffles, then drizzle generously with Spicy Honey Butter Sauce.",
//            ),
//        tags = mapOf(
//                "American" to TagType.CUISINE,
//                "Entree" to TagType.COURSE,
//                "Spicy" to TagType.FLAVOUR,
//                "Savory" to TagType.FLAVOUR,
//                "Fried" to TagType.TECHNIQUE,
//                "Carnivorous" to TagType.PROTEIN,
//                "Sweet" to TagType.FLAVOUR
//        ),
//        image = Res.drawable.Chicken_And_Waffles,
//        cookTime = Duration.parse("20m"),
//        prepTime = Duration.parse("8h"),
//        servings = "Serves 6",
//        ttt = TTT.TESTED,
//    ),
//
//    Recipe(
//        title = "Ragin' Cajun Pasta",
//        description = "Short Pasta in a Creamy Cajun Wine and Tomato Sauce.",
//        ingredients = listOf(
//            "1 lb Pasta",
//            "2 Cups White Wine",
//            "1 Cup Heavy Cream",
//            "2 Tbsp Tomato Paste",
//            "1 Tbsp Garlic Powder",
//            "2 Tsp Onion Powder",
//            "2 Tbsp Cajun Spice",
//            "2 Tsp Paprika",
//            "1 cap Lemon Juice",
//            "2 Tbsp Flour",
//            "2 Tbsp Butter",
//        ),
//        instructions = listOf(
//            "Cook Pasta to al dente.",
//            "In a saucepan, melt Butter [2 Tbsp], then add Flour [2 Tbsp].",
//            "Add White Wine [2 Cups], reduce.",
//            "Add Cream [1 Cup] and Tomato Paste [2 Tbsp], reduce.",
//            "Add Onion [2 Tsp], Garlic [1 Tbsp], Cajun [2 Tbsp], and Paprika [2 Tsp] Powders",
//            "Stir in Pasta",
//        ),
//        prepTime = Duration.parse("20m"),
//        cookTime = Duration.parse("30m"),
//        tags = mapOf(
//            "American" to TagType.CUISINE,
//            "Cajun" to TagType.CUISINE,
//            "Entree" to TagType.COURSE,
//            "Creamy" to TagType.FLAVOUR,
//            "Savory" to TagType.FLAVOUR,
//            "Spicy" to TagType.FLAVOUR,
//            "Saucier" to TagType.TECHNIQUE,
//            "Sauce" to TagType.TECHNIQUE,
//            "Vegetarian" to TagType.PROTEIN,
//        ),
//        image = Res.drawable._10_strawberries,
//        servings = "Makes Pasta for 4",
//        ttt = TTT.TRUE,
//    ),
//
//    Recipe(
//        title = "Midnight Garlic Noodles",
//        description = "Garlicky, Oily, Rich Umami Noodles",
//        ingredients = listOf(
//            "Sea Salt",
//            "12 oz Wheat Pasta",
//            "2 Tbsp Burnt Miso",
//            "15 Cloves Garlic Confit",
//            "2 Tbsp Garlic Oil",
//            "1 Tbsp Unsalted Butter",
//            "Fleur de Sel",
//            "Parmesan Cheese",
//        ),
//        instructions = listOf(
//            "Cook Pasta [12 oz] to al dente",
//            "Run Burnt Miso [2 Tbsp], Garlic [15 Cloves], and Garlic Oil [1 Tbsp] in blender until smooth.",
//            "Add Butter [1 Tbsp] and [.25 Cups] of Pasta Water, blend again.",
//            "Heat Garlic Oil [1 Tbsp] in a skillet. Add the Garlic-Miso Sauce from above. Use tongs to transfer Pasta directly to the skillet.",
//            "Season with Fleur de Sel and cover with Parmesan Cheese.",
//        ),
//        tags = mapOf(
//            "American" to TagType.CUISINE,
//            "Entree" to TagType.COURSE,
//            "Umami" to TagType.FLAVOUR,
//            "Savory" to TagType.FLAVOUR,
//            "Vegetarian" to TagType.PROTEIN,
//            "Oily" to TagType.FLAVOUR,
//        ),
//        prepTime = Duration.parse("10m"),
//        cookTime = Duration.parse("15m"),
//        image = Res.drawable.midnight_garlic_noodles,
//        servings = "Makes 2 Bowls",
//        ttt = TTT.TESTED,
//        linkedRecipes = listOf(
//            burntMiso
//        )
//    ),
//
//    Recipe(
//        title = "Chicken and Dumpling Soup",
//        description = "Southern Style Chicken and Biscuits in Soup.",
//        prepTime = Duration.parse("20m"),
//        cookTime = Duration.parse("40m"),
//        servings = "6 People",
//        ingredients = listOf(
//
//            "HEADER-Soup",
//            "1 Tbsp Olive Oil",
//            "2 lbs Chicken Breast",
//            "5 Tbsp Butter",
//            "1 Cups Yellow Onion, Diced",
//            "1 Cups Carrot, Diced",
//            "1 Cups Celery, Diced",
//            "3 Cloves Garlic",
//            "1 Tsp Worcestershire Sauce",
//            "1 Tsp Hot Sauce",
//            ".33 Cups Flour",
//            "4.5 Cups Chicken Broth",
//            "1.5 Cups Half and Half",
//            ".75 Cups Peas",
//
//            "HEADER-Seasonings",
//            "1 Tsp Onion Powder",
//            ".5 Tsp Basil",
//            ".5 Tsp Parsley",
//            ".5 Tsp Thyme",
//            ".5 Tsp Rosemary",
//            ".5 Tsp Mustard Powder",
//
//            "HEADER-Dumplings",
//            "2 Cups Cake Flour",
//            "2 Tsp Baking Powder",
//            ".5 Tsp Baking Soda",
//            "1 Tsp Salt",
//            ".5 Tsp Garlic Powder",
//            "2 Tsp Sugar",
//            ".75 Cups Sour Cream, Cold",
//            ".25 Cups Cold Milk",
//            "4 Tbsp Butter, Melted",
//
//        ),
//        instructions = listOf(
//            "HEADER-Prep",
//            "Boil the Chicken. Season to taste and shred.",
//            "Combine All from Seasonings and Set Aside",
//
//            "HEADER-Soup",
//            "Melt the Butter [5 Tbsp] in a large pot. Add the Onions [1 Cups], Carrots [1 Cups], and Celery [1 Cups] and cook for about 5 minutes.",
//            "Add the Garlic [3 Cloves], Worcestershire Sauce [1 Tsp], Hot Sauce [1 Tsp], and the Seasonings, and cook for another minute.",
//            "Add the Flour [.33 Cups] and toss to coat. Cook for another 2 minutes.",
//            "Add the Chicken Broth [4.5 Cups] and stir thoroughly. Add the Half and Half [1.5 Cups].",
//            "Add the Peas [.75 Cups] and bring to a boil. Simmer while you make the Dumplings.",
//
//            "HEADER-Dumplings",
//            "Combine Cake Flour [2 Cups], Baking Powder [2 Tsp], Salt [1 Tsp], Garlic Powder[.5 Tsp], and Sugar[2 Tsp] in a bowl.",
//            "Add Milk [.25 Cups], Sour Cream [.75 Cups], and Melted Butter [4 Tbsp] to the bowl and fold into a light dough.",
//            "At this point, you should add the Chicken into the Soup.",
//            "Using a Scoop, take a ball of Dumpling Dough and drop it into the Soup. Ladle a bit of liquid over each.",
//            "Cover and Simmer for 15 minutes, or until everything is cooked through.",
//        ),
//        tags = mapOf(
//            "American" to TagType.CUISINE,
//            "Soup" to TagType.COURSE,
//            "Savory" to TagType.FLAVOUR,
//            "Creamy" to TagType.FLAVOUR,
//            "Carnivorous" to TagType.PROTEIN,
//        ),
//        image = Res.drawable.chicken_and_dumplings,
//        ttt = TTT.TRIED
//    ),
//
//    Recipe(
//        title = "Spicy Chicken Pretzel Bacon Pub Sandwich",
//        description = "Spicy Chicken Cutlets on a Pretzel Bun with Bacon, Muenster, Beer Cheese, and Onion Tangles. See Linked Recipes for Ingredients. Cook/Prep Times assume you've already started the pretzel dough rising.",
//        prepTime = Duration.parse("20m"),
//        cookTime = Duration.parse("20m"),
//        servings = "Makes 6 Sandwiches",
//        ingredients = listOf(
//            "6 Pretzel Buns (Recipe Included)",
//            "6 Chicken Cutlets (Recipe Included)",
//            "4 Cups Beer Cheese (Recipe Included)",
//            "2 Cups Onion Tangles (Recipe Included)",
//            "6 Slices Muenster Cheese",
//            "6 Slices Bacon",
//            "Honey Mustard",
//        ),
//        instructions = listOf(
//
//            "HEADER-Prep",
//            "Start by making the Pretzel Buns, if making from scratch",
//            "Prep the Onions and Chicken while the Pretzel Dough is rising.",
//            "When Pretzels enter the Oven, make the Cheese Sauce, Bacon, and Fry the Onion Tangles.",
//            "When the Pretzels are about 10 minutes away from done, fry the Chicken",
//
//            "HEADER-Assembly",
//            "Slice Pretzel Bun in half. Layer 1 Chicken Cutlet, Honey Mustard to taste, then a slice of Bacon.",
//            "Add some Onion Tangles, then a slice of Muenster Cheese. Toast, open faced, until Cheese melts.",
//            "Top with Beer Cheese and top bun and Serve.",
//
//        ),
//        tags = mapOf(
//            "Spicy" to TagType.FLAVOUR,
//            "Creamy" to TagType.FLAVOUR,
//            "American" to TagType.CUISINE,
//            "Carnivorous" to TagType.PROTEIN,
//            "Entree" to TagType.COURSE,
//            "Savory" to TagType.FLAVOUR,
//        ),
//        image = Res.drawable.SCPBP,
//        linkedRecipes = SCPBP,
//        ttt = TTT.TRIED,
//        ),
//
//    Recipe(
//        title = "Honey Boiled Bagels",
//        description = "New York Style Honey Kettle Boiled Bagels. Try them with Everything Seasoning!",
//        prepTime = Duration.parse("2h 15m"),
//        cookTime = Duration.parse("25m"),
//        servings = "Makes 8 Bagels",
//        ingredients = listOf(
//
//            "HEADER-Dough",
//            "1.5 Cups (360 ml) Warm Water",
//            "2.75 Tsp Active Yeast (1 Packet)",
//            "4 Cups (520 g) Bread Flour",
//            "1 Tbsp Brown Sugar",
//            "2 Tsp Salt",
//            "Olive Oil to Coat",
//            "1 Egg Whites, to wash",
//
//            "HEADER-Water Bath",
//            "2 Quarts Water",
//            "0.25 Cups (85g) Honey",
//
//            "HEADER-Topping",
//            "Everything Seasoning",
//        ),
//        instructions = listOf(
//            "Whisk together Water [1.5 Cups] and Yeast [2.75 Tsp] in Stand Mixer Bowl. Let Stand for 5 minutes.",
//            "Add Flour [4 Cups], Sugar [1 Tbsp], and Salt [2 Tsp]. Beat on low for 2 minutes. Knead on Medium for 7 minutes.",
//            "Grease a bowl and turn out the Dough into it. Cover and let Rise for 2 Hours",
//            "Preheat the Oven to 425F. Start Boiling the Water Bath.",
//            "Shape Bagels, laying out on a parchment lined baking sheet.",
//            "Boil each Bagel 1 minute per side.",
//            "Brush Bagel tops with Egg White [1], and cover with Seasoning, if using.",
//            "Bake for 23 minutes.",
//        ),
//        tags = mapOf(
//            "Baked" to TagType.TECHNIQUE,
//            "American" to TagType.CUISINE,
//            "Vegetarian" to TagType.PROTEIN,
//            "Bread" to TagType.COURSE,
//        ),
//        image = Res.drawable.bagels,
//        linkedRecipes = everythingSeasoning,
//        ttt = TTT.TRUE
//    ),
//
//    Recipe(
//        title = "Outback Style Shrimp",
//        description = "Outback Style Shrimp on the Barbie with Remoulade Sauce.",
//        prepTime = Duration.parse("10m"),
//        cookTime = Duration.parse("5m"),
//        servings = "Makes 1 lb of Shrimp",
//        ingredients = listOf(
//            "1 lb Shrimp",
//            "1 Tbsp Lemon Juice",
//            "2 Tbsp Butter, melted, cooled",
//
//            "HEADER-Seasoning",
//            "1 Tsp Salt",
//            ".5 Tsp Garlic",
//            ".5 Tsp Onion Powder",
//            ".5 Tsp Black Pepper",
//            ".5 Tsp Chili Powder",
//            ".5 Tsp Coriander, Ground",
//            ".25 Tsp Cayenne",
//            ".25 Tsp Allspice, Ground",
//        ),
//        instructions = listOf(
//            "Preheat and grease the grill. Combine all Seasoning ingredients and Set Aside.",
//            "Combine Melted Butter [2 Tbsp] and Lemon Juice [1 Tbsp] and Toss with the Shrimp [1 lb].",
//            "Skewer the Shrimp and coat with seasoning. Grill about 2 minutes per side",
//        ),
//        tags = mapOf(
//            "Savory" to TagType.FLAVOUR,
//            "Appetizer" to TagType.COURSE,
//            "American" to TagType.CUISINE,
//            "Grilled" to TagType.TECHNIQUE,
//            "Carnivorous" to TagType.PROTEIN,
//            "Spicy" to TagType.FLAVOUR,
//        ),
//        image = Res.drawable._10_strawberries,
//        linkedRecipes = listOf(
//            remouladeSauce
//        ),
//        ttt = TTT.TESTED,
//    ),
//
//    Recipe(
//        title = "Chicken Rochester | Chicken French",
//        description = "Pan-fried chicken cutlets in a rich lemon-butter sauce, often served with pasta.",
//        prepTime = Duration.parse("20m"),
//        cookTime = Duration.parse("40m"),
//        servings = "Serves 4",
//        ingredients = listOf(
//            "HEADER-Chicken",
//            "4 Chicken Breasts (8 Chicken Cutlets)",
//            "1 large Eggs",
//            "1 Tbsp Milk",
//            "0.25 Tsp Salt",
//            "0.25 Tsp Pepper",
//            "0.5 Cups All-Purpose Flour",
//            "1 Tbsp Unsalted Butter",
//            "1 Tbsp Olive Oil",
//
//            "HEADER-Sauce",
//            "4 Tbsp Unsalted Butter, divided",
//            "0.25 Cups Minced Sweet Onion",
//            "2 Tbsp All-Purpose Flour",
//            "0.5 Cups Dry White Wine",
//            "0.25 Cups Lemon Juice, fresh Squeezed",
//            "2 Cups Chicken Broth",
//            "Salt and Pepper to taste",
//            "Minced Fresh Parsley Leaves, for garnish",
//            "Sliced Lemon, for garnish"
//        ),
//        instructions = listOf(
//            "HEADER-Chicken",
//            "In a shallow bowl, whisk together the Egg [1] and Milk [1 Tbsp]. Set aside.",
//            "Combine the Salt [0.25 Tsp], Pepper [0.25 Tsp], and Flour [0.5 Cups] in a separate shallow bowl and place next to the egg wash. Line a baking sheet with paper towels and set aside.",
//            "In a large skillet, heat 2 Tbsp Butter and 2 Tbsp Olive Oil over medium heat until the Butter is melted and the foaming stops.",
//            "Using tongs, dredge the Chicken Cutlets in the Flour mixture, shaking off the excess. Dip the Chicken in the Egg mixture, allowing the extra Egg to drip back into the bowl. Transfer to the Flour once again, turning to coat. Shake off the extra Flour and place in the hot skillet.",
//            "Cook 2 or 3 Cutlets at a time, turning once, until the Chicken is well browned, about 3 minutes on each side. Transfer to the prepared paper-towel lined baking sheet. Repeat, adding more Butter and Olive Oil if needed until all Chicken is cooked. Set Chicken aside. Discard the grease and wipe out the skillet with clean paper towels.",
//
//            "HEADER-Sauce",
//            "Add Butter [3 Tbsp] to the now empty skillet over medium heat. Add the Minced Onion [0.25 Cups] and cook, stirring occasionally, until soft.",
//            "Add Flour [2 Tbsp] and stir for 2 minutes. Add the Wine [0.5 Cups], Lemon Juice [0.25 Cups], and Chicken Broth [2 Cups]. Increase the temperature to medium-high and bring to a boil, stirring constantly.",
//            "Reduce the heat to medium and cook the Sauce, stirring frequently, until it is reduced to about [1.5 Cups] and slightly thickened, about 10 minutes.",
//            "Pour the Sauce through a fine mesh sieve to remove the onions if desired. Return the Sauce to the pan and reduce the heat to low. Add the last 1 Tbsp of Butter to the Sauce. Stir gently until melted. Check the seasoning and add Salt and Pepper as needed. The Lemon flavor will be intense.",
//            "Reserve Half the Sauce for Pasta.",
//            "Add the Chicken Cutlets to the Sauce and heat gently for 4 to 5 minutes, turning once, or until heated through. Top the Chicken with sautéed Lemon slices and garnish with minced Parsley and plenty of fresh ground Black Pepper.",
//
//            "HEADER-Serving",
//            "Serve with a long pasta, served tossed in the other half of the Lemon Sauce."
//        ),
//        tags = mapOf(
//            "American" to TagType.CUISINE,
//            "French" to TagType.CUISINE,
//            "Entree" to TagType.COURSE,
//            "Pan Fried" to TagType.TECHNIQUE,
//            "Sauce" to TagType.TECHNIQUE,
//            "Savory" to TagType.FLAVOUR,
//            "Tangy" to TagType.FLAVOUR,
//            "Creamy" to TagType.FLAVOUR,
//            "Carnivorous" to TagType.PROTEIN,
//            "Herby" to TagType.FLAVOUR,
//        ),
//        image = Res.drawable.chicken_rochester,
//        ttt = TTT.TRUE,
//    ),
//
//    Recipe(
//        title = "Beau Jo’s Mountain Pie",
//        description = "A thick-crusted personal pizza with a sweet and garlicky sauce, perfect for dipping in honey.",
//        prepTime = Duration.parse("30m"),
//        cookTime = Duration.parse("15m"),
//        servings = "Makes 3 Personal Pizzas",
//        ingredients = listOf(
//            "3 Cups White Flour (All-Purpose or Semolina)",
//            "3 Cups Whole-Wheat Flour",
//            "2 Cups Water",
//            "0.25 Cup Olive Oil",
//            "0.25 Cup Honey",
//            "0.25 Cup Yeast (4 Tbsp) (Quick or Regular)",
//            "1 Tsp Salt",
//            "1 Tsp Pepper",
//            "Pizza Sauce (Sweet and Garlicky is traditional)",
//            "Pizza Toppings",
//            "Cheese (traditionally Mozzarella)",
//            "Extra Honey for Dipping"
//        ),
//        instructions = listOf(
//            "Preheat oven with pizza stone to 500+ degrees F.",
//            "Follow instructions to activate Yeast [0.25 cup], if any.",
//            "In a very large bowl, mix all of the dry ingredients (White Flour [3 cups], Whole-Wheat Flour [3 cups], Salt [1 Tsp], Pepper [1 Tsp], dry Yeast [0.25 cup]) together well.",
//            "In a separate bowl, mix together the wet ingredients, minus the Honey [0.25 cup] (Water [2 cups], Olive Oil [0.25 cup], activated Yeast [0.25 cup]).",
//            "While mixing, combine the wet and dry ingredients.",
//            "Add the Honey [0.25 cup].",
//            "Continue to mix (preferably with a dough hook) for 7-10 minutes. If needed, also knead by hand (like any other bread). The dough should be firm and not stick to your fingers.",
//            "Roll the dough into a ball. Place it into a lightly-oiled bowl. Score the top, loosely cover with plastic wrap, and let rise for 20 minutes.",
//            "Cut dough into 3 equal pieces. Take one piece, and keep the other two covered.",
//            "Flour your counter, and roll the crust to 0.125 inch thickness (thicker than you’d expect). Use a dinner plate to mark a circle, and cut any excess dough 3” wider than the plate.",
//            "Using a fork, sporadically score holes into the dough within the inner circle.",
//            "Cut a slit from the outer circle to the inner circle.",
//            "Fold the edge of the slit over, and crimp the edge. If desired, feel free to stuff crust with extra Cheese.",
//            "Add Sauce, Toppings, and Cheese. Bake pizza for 7-15 minutes until Cheese is bubbly and crust is crispy.",
//            "Repeat steps 10-14 for additional 2 pizzas.",
//            "Serve with additional Honey to dip leftover crust into."
//        ),
//        tags = mapOf(
//            "American" to TagType.CUISINE,
//            "Baked" to TagType.TECHNIQUE,
//            "Savory" to TagType.FLAVOUR,
//            "Sweet" to TagType.FLAVOUR,
//            "Garlic" to TagType.FLAVOUR,
//            "Vegetarian" to TagType.PROTEIN,
//            "Bread" to TagType.COURSE,
//        ),
//        image = Res.drawable._10_strawberries, // Replace with your image resource
//        ttt = TTT.TESTED,
//    ),
//
//    Recipe(
//        title = "Cheesy Cajun Garlic Bread",
//        description = "A flavorful and cheesy garlic bread with a Cajun kick, perfect as an appetizer or side dish.",
//        prepTime = Duration.parse("10m"),
//        cookTime = Duration.parse("10m"),
//        servings = "Serves 6-8",
//        ingredients = listOf(
//            "12 ounce French Baguette (1 large or 2 small)",
//            "0.5 cup (1 stick) Butter (softened)",
//            "1.5 Tsp Garlic Powder",
//            "0.5 Tsp Cajun Seasoning",
//            "0.5 Tsp Dried Parsley",
//            "0.25 cup Parmesan Cheese (shredded)"
//        ),
//        instructions = listOf(
//            "Preheat oven to 375 degrees F. Line a baking sheet with foil or parchment paper.",
//            "Cut Baguette [12 ounce] into 1 inch slices, but only cutting 3/4 of the way through. Be sure not to cut all the way through.",
//            "In a small bowl, combine Butter [0.5 cup], Garlic Powder [1.5 Tsp], Cajun Seasoning [0.5 Tsp], and Dried Parsley [0.5 Tsp]. Mix well.",
//            "Using a brush or knife, spread Butter mixture evenly in between the slices and over the top of the loaf.",
//            "Sprinkle the top of the loaf with Parmesan Cheese [0.25 cup].",
//            "Place Garlic Bread on prepared baking pan and bake for 8-10 minutes or until the Cheese is melted and the bread starts to turn golden brown.",
//            "Tear or cut into pieces and serve warm."
//        ),
//        tags = mapOf(
//            "American" to TagType.CUISINE,
//            "Bread" to TagType.COURSE,
//            "Appetizer" to TagType.COURSE,
//            "Baked" to TagType.TECHNIQUE,
//            "Garlic" to TagType.FLAVOUR,
//            "Savory" to TagType.FLAVOUR,
//            "Spicy" to TagType.FLAVOUR,
//            "Creamy" to TagType.FLAVOUR,
//            "Vegetarian" to TagType.PROTEIN,
//        ),
//        image = Res.drawable._10_strawberries, // Replace with your image resource
//        ttt = TTT.TESTED
//    )
)