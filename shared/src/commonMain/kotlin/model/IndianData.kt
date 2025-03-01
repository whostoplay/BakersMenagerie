package model

import recipeappkmp.shared.generated.resources.Res
import recipeappkmp.shared.generated.resources._10_strawberries
import kotlin.time.Duration

val indianList = listOf(
    Recipe(
        title = "Curry Vindaloo",
        description = "",
        ingredients = listOf(),
        instructions = listOf(),
        tags = mapOf(
            "Indian" to TagType.CUISINE,
            "Entree" to TagType.COURSE,
            "Curry" to TagType.TECHNIQUE,
        ),
        cookTime = Duration.INFINITE,
        prepTime = Duration.INFINITE,
        image = Res.drawable._10_strawberries
    )
)