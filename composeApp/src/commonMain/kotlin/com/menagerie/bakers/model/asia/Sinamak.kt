package com.menagerie.bakers.model.asia

import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.model.TagType
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources._10_strawberries
import com.menagerie.bakers.model.Ingredient
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.SafeTemps
import com.menagerie.bakers.util.Unit
import kotlin.time.Duration

val sinamak = Recipe(
    title = "Sinamak",
    description = "A spicy Filipino condiment made with Cane Vinegar, Siling Labuyo [Red Chili], Ginger, and other spices. Best served with grilled or fried dishes.",
    prepTime = Duration.parse("10m"),
    cookTime = Duration.ZERO, // No cooking involved
    servings = "Makes 1 bottle",
    ingredients = mapOf(
        "vinegar" to Ingredient(DataWithUnit(3.5, Unit.CUP), "Cane Vinegar", "best if from Tuba or Palm Wine"),
        "chili" to Ingredient(DataWithUnit(1.0, Unit.CUP), "Fresh Siling Labuyo [Red Chili]"),
        "ginger" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Ginger", "sliced"),
        "langkawas" to Ingredient(DataWithUnit(3.0, Unit.TABLESPOON), "Langkawas", "sliced [substitute extra Ginger and Lime Juice if not available]"),
        "peppercorns" to Ingredient(DataWithUnit(1.0, Unit.TABLESPOON), "Peppercorns"),
        "garlic" to Ingredient(1.0, "Head Garlic")
    ),
    instructions = listOf(),
    tags = mapOf(
        "Filipino" to TagType.CUISINE,
        "Condiment" to TagType.COURSE,
        "Spicy" to TagType.FLAVOUR,
        "Tangy" to TagType.FLAVOUR,
        "Vegan" to TagType.PROTEIN,
    ),
    image = Res.drawable._10_strawberries,
    ttt = TTT.TRIED
).also{ r ->
    r.instructions = listOf(
        "Clean and slice the [${r.getIngr("ginger")}] and [${r.getIngr("langkawas")}].",
        "Combine [${r.getIngr("langkawas")}], [${r.getIngr("ginger")}], [${r.getIngr("garlic")}], [${r.getIngr("peppercorns")}], and [${r.getIngr("chili")}] in a long neck bottle (any clean liquor bottle will do).",
        "Pour the [${r.getIngr("vinegar")}] in the bottle then tightly cover it.",
        "Lightly Shake the bottle and store in room temperature for 2 days to allow the spices to blend with the vinegar, the longer you store it, the spicier it becomes.",
        "Serve as condiment with Soy Sauce or Fish Sauce for your grilled and fried dish."
    )
}
