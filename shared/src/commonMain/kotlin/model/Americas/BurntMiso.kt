package model.Americas

import model.Recipe
import model.TagType
import recipeappkmp.shared.generated.resources.Res
import recipeappkmp.shared.generated.resources._10_strawberries
import recipeappkmp.shared.generated.resources.burnt_miso
import kotlin.time.Duration

val burntMiso = Recipe(
title = "Burnt Miso",
description = "Bitter and Sweet, Burnt Miso adds a complex layer to Umami dishes.",
prepTime = Duration.parse("5m"),
cookTime = Duration.parse("30m"),
    servings =  "Literally Enough Though",
ingredients = listOf(
"Miso Paste"
),
instructions = listOf(
"Preheat oven to 400F",
"Spread as much Miso as you want to burn in a 1/2 inch thick layer on parchment paper on a baking sheet.",
"Bake for 30 Minutes or until charred.",
"Blend when using."
),
tags = mapOf(
"American" to TagType.CUISINE,
"Ingredient" to TagType.COURSE,
"Bitter" to TagType.FLAVOUR,
"Sweet" to TagType.FLAVOUR,
"Baked" to TagType.TECHNIQUE,
"Vegan" to TagType.CUISINE,
),
image = Res.drawable.burnt_miso
)