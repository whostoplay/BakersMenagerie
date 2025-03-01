package model

import recipeappkmp.shared.generated.resources.Res
import recipeappkmp.shared.generated.resources._10_strawberries
import kotlin.time.Duration

val italianList = listOf(
    Recipe(
        title = "Pesto Sauce",
        description = "Italian Sauce of Fresh Basil, Mozzarella, Garlic, and Spices.",
        prepTime = Duration.parse("15m"),
        cookTime = Duration.ZERO,
        servings = "1 Batch",
        ingredients = listOf(
            "1 Bunch of fresh basil",
            "½ cup to ¾ cup of fresh mozzarella cheese, hand shredded",
            "¼  cup minced garlic",
            "Smoked Paprika",
            "¼ tsp Cayenne Powder",
            "Salt and Pepper to taste",
            "Olive Oil [as needed for consistency]",
            "Garlic oil, for taste",
            "White Wine, Fruity [such as layer cake]",
            "2 caps of lemon juice",
            ),
        instructions = listOf(
            "Shred Basil in a blender, slowly adding oil until it blends smooth",
            "Add in cheese, garlic, and spices, blend, adding more oil as needed"
        ),
        tags = mapOf(
            "Italian" to TagType.CUISINE,
            "Sauce" to TagType.COURSE,
            "Blended" to TagType.TECHNIQUE,
        ),
        image = Res.drawable._10_strawberries,
    )
)