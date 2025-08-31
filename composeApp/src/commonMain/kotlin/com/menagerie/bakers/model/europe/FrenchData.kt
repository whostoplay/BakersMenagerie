package com.menagerie.bakers.model.europe

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.cordon_bleu
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val frenchList = listOf<Recipe>(
    Recipe(
        title = "Chicken Cordon Bleu",
        description = "Chicken Wrapped with Ham and Cheese, Breaded, and Baked",
        prepTime = Duration.parse("20m"),
        cookTime = Duration.parse("40m"),
        servings = "4 Large Servings",
        ingredients = mapOf(
            "chicken" to Ingredient(4.0, "Chicken Breasts"),
            "salt" to Ingredient(DataWithUnit(0.25, Unit.TEASPOON), "Salt"),
            "pepper" to Ingredient(DataWithUnit(0.125, Unit.TEASPOON), "Pepper"),
            "cheese" to Ingredient(6.0, "Slices Swiss Cheese"),
            "ham" to Ingredient(4.0, "Slices Cooked Ham"),
            "breadcrumbs" to Ingredient(DataWithUnit(0.5, Unit.CUP), "Bread Crumbs"),
        ),
        instructions = listOf(),
        tags = mapOf(
            "French" to TagType.CUISINE,
            "Carnivorous" to TagType.PROTEIN,
            "Entree" to TagType.COURSE,
            "Baked" to TagType.TECHNIQUE,
            "Savory" to TagType.FLAVOUR,
            "Creamy" to TagType.FLAVOUR,
            "Wrapped" to TagType.TECHNIQUE,
            "Breaded" to TagType.TECHNIQUE
        ),
        image = Res.drawable.cordon_bleu,
        ttt = TTT.TRIED,
    ).also { r -> 
        r.instructions = listOf(
            "Preheat oven to 350\u00b0F.",
            "Pound [${r.getIngr("chicken")}] to 1/4 inch. Season with Salt and Pepper.",
            "Place 1 Piece of Swiss and 1 Slice of Ham on each Breast.",
            "Wrap, securing with Toothpicks.",
            "Coat with Breadcrumbs, then place each Wrap onto a baking dish.",
            "Bake for 30-35 minutes, then top each Wrap with 1/2 a slice of Swiss Cheese, then return to the oven for another 5 minutes.",
            "Remove Toothpicks and Serve.",
        )
    }
)
