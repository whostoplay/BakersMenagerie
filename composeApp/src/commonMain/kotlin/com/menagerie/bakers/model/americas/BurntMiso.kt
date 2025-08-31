package com.menagerie.bakers.model.americas

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.burnt_miso
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val burntMiso = Recipe(
title = "Burnt Miso",
description = "Bitter and Sweet, Burnt Miso adds a complex layer to Umami dishes.",
prepTime = Duration.parse("5m"),
cookTime = Duration.parse("30m"),
    servings =  "Literally Enough Though",
ingredients = mapOf(
"Miso Paste" to Ingredient("Miso Paste")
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
"Vegan" to TagType.PROTEIN,
),
image = Res.drawable.burnt_miso,
    ttt = TTT.TESTED
)
