package com.menagerie.bakers.model.asia

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources._10_strawberries
import com.menagerie.bakers.model.TTT
import kotlin.time.Duration

val laoList = listOf(
    Recipe(
        title = "Gai Yang",
        description = "Spicy Grilled Lao Chicken.",
        prepTime = Duration.parse("2h 20m"),
        cookTime = Duration.parse("40m"),
        servings = "Serves 4",
        ingredients = listOf(
            "2 Chicken Breast",
            "2 Chicken Legs (thigh & drumstick combo)",

            "HEADER-Marinade",
            "1.5 Tsp White Peppercorns",
            "2 Tsp Toasted Coriander Seeds",
            "1 stalk Lemongrass, bottom half only, thinly sliced",
            "5 cloves Garlic",
            "3 Tbsp Soy Sauce",
            "3 Tbsp Fish Sauce",
            "1 Tbsp Black Soy Sauce",
            "1 Tbsp Sugar",
            "0.5 Cup Water",
            "2 Tbsp Vegetable Oil",

            "HEADER-Dipping Sauce - Nam Jim Jeaw",
            "2 Tbsp Thai Tamarind Paste, store bought or homemade",
            "1 Tbsp Palm Sugar, finely chopped, or light brown sugar",
            "1 Tbsp Fish Sauce",
            "1 Tbsp Lime Juice",
            "Chili Flakes, to taste",
            "1 Tbsp Shallots, finely chopped",
            "1 Tbsp Green Onion, chopped",
            "3 sprigs Cilantro, chopped",
            "1 Tbsp Toasted Rice Powder"
        ),
        listOf(
            "HEADER-Marinade",
            "Grind White Peppercorns [1.5 Tsp] and Coriander Seeds [2 Tsp] into a powder. Add Lemongrass [1 stalk] and Garlic [5 cloves] and pound into a paste. Transfer to a bowl. Add Soy Sauce [3 Tbsp], Fish Sauce [3 Tbsp], Black Soy Sauce [1 Tbsp], Sugar [1 Tbsp], Water [0.5 Cup], and Vegetable Oil [2 Tbsp]. Stir to dissolve Sugar.",
            "Split Chicken Breast [1 whole] into halves, separate Chicken Legs [2] into thighs and drumsticks, and trim excess thigh skin.",
            "Place Chicken in a bag or dish, pour Marinade over, and ensure all pieces are coated. Marinate for 2 hours or overnight, flipping halfway.",
            "HEADER-Dipping Sauce - Nam Jim Jeaw",
            "Toast raw rice in a dry skillet until dark brown. Cool, then grind into Toasted Rice Powder [1 Tbsp].",
            "Combine Thai Tamarind Paste [2 Tbsp], Fish Sauce [1 Tbsp], Lime Juice [1 Tbsp], and Palm Sugar [1 Tbsp]. Stir until Sugar dissolves.",
            "Add Chili Flakes and Shallots [1 Tbsp]. Just before serving, stir in Green Onions [1 Tbsp], Cilantro [3 sprigs], and Toasted Rice Powder [1 Tbsp].",
            "HEADER-Grilling",
            "Bring Chicken to room temperature 45 minutes before cooking. Preheat grill to medium.",
            "Place Chicken skin-side up on grill (use cooler spots to prevent burning).",
            "Reduce heat to low-medium. Cook with lid closed, flipping every 5 minutes, 18-30 minutes total.",
            "Use a meat thermometer: Chicken Breast to 160°F (72°C), drums/thighs to 175°F (80°C)."
        ),
        tags = mapOf(
            "Laotian" to TagType.CUISINE,
            "Grilled" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
            "Spicy" to TagType.FLAVOUR,
            "Tangy" to TagType.FLAVOUR,
            "Carnivorous" to TagType.PROTEIN,
            "Entree" to TagType.COURSE
        ),
        image = Res.drawable._10_strawberries,
        ttt = TTT.TRIED,
    )
)