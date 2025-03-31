package com.menagerie.bakers.model.europe

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.cordon_bleu
import com.menagerie.bakers.model.Protein
import com.menagerie.bakers.model.TTT
import kotlin.time.Duration

val frenchList = listOf(
    Recipe(
        title = "Chicken Cordon Bleu",
        proteins = listOf(Protein.CHICKEN, Protein.PORK),
        description = "Chicken Wrapped with Ham and Cheese, Breaded, and Baked",
        prepTime = Duration.parse("20m"),
        cookTime = Duration.parse("40m"),
        servings = "4 Large Servings",
        ingredients = listOf(
            "4 Chicken Breasts",
            ".25 Tsp Salt",
            "0.125 Tsp Pepper",
            "6 Slices Swiss Cheese",
            "4 Slices Cooked Ham",
            "0.5 Cups Bread Crumbs",
        ),
        instructions = listOf(
            "Preheat oven to 350F.",
            "Pound Chicken to 1/4 inch. Season with Salt and Pepper.",
            "Place 1 Piece of Swiss and 1 Slice of Ham on each Breast.",
            "Wrap, securing with Toothpicks.",
            "Coat with Breadcrumbs, then place each Wrap onto a baking dish.",
            "Bake for 30-35 minutes, then top each Wrap with 1/2 a slice of Swiss Cheese, then return to the oven for another 5 minutes.",
            "Remove Toothpicks and Serve.",

        ),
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
    )
)