package com.menagerie.bakers.view.details

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.chicken
import bakersmenagerie.composeapp.generated.resources.cow
import bakersmenagerie.composeapp.generated.resources.fish
import bakersmenagerie.composeapp.generated.resources.paneer
import bakersmenagerie.composeapp.generated.resources.pig
import bakersmenagerie.composeapp.generated.resources.tofu
import com.menagerie.bakers.DisplayManager
import com.menagerie.bakers.Orientation
import com.menagerie.bakers.SettingsHolder
import com.menagerie.bakers.Size
import com.menagerie.bakers.model.Protein
import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.view.util.FeedbackToast
import com.menagerie.bakers.view.util.TooltipIcon
import org.jetbrains.compose.resources.painterResource


@Composable
fun recipeHeader(
    recipe: Recipe,
    slider: Float,
    onShow: (Boolean) -> Unit,
    onNotes:() -> Unit,
    showNotes: Boolean,
) {
    var show by remember { mutableStateOf(true) }

    if (DisplayManager.size.value == Size.Large || DisplayManager.size.value == Size.Medium) {
        Row {
            SelectionContainer {
                Text(
                    text = recipe.title,
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.W700,
                    modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp).clickable {
                        show = !show
                        onShow(show)
                    }
                )
            }
            for (protein in recipe.proteins) {
                val resource = when (protein) {
                    Protein.CHICKEN -> Res.drawable.chicken
                    Protein.PORK -> Res.drawable.pig
                    Protein.BEEF -> Res.drawable.cow
                    Protein.FISH -> Res.drawable.fish
                    Protein.TOFU -> Res.drawable.tofu
                    Protein.PANEER -> Res.drawable.paneer
                }

                TooltipIcon(
                    painter = painterResource(resource), description = protein.name,
                    modifier = Modifier.size((84 * SettingsHolder.textScale.value).dp)
                        .padding(top = 16.dp, start = 16.dp, end = 16.dp)
                )
            }
        }
    }

    if (show) {
        Row {
            Column(modifier = Modifier.weight(1.5f)) {
                Text(
                    text = recipe.description,
                    style = when (DisplayManager.size.value) {
                        Size.Small -> MaterialTheme.typography.bodyMedium
                        Size.Medium -> MaterialTheme.typography.headlineSmall
                        Size.Large -> MaterialTheme.typography.headlineSmall
                    },
                    modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp)
                )

                val tags = recipe.tags.keys.toList().sorted()

                LazyRow(modifier = Modifier.padding(start = 16.dp, top = 16.dp)) {
                    items(tags.size) { item ->
                        Text(
                            text = tags[item].plus(if (item == tags.size - 1) "" else ","),
                            fontStyle = FontStyle.Italic,
                            style = when (DisplayManager.size.value) {
                                Size.Small -> MaterialTheme.typography.bodySmall
                                Size.Medium -> MaterialTheme.typography.bodyLarge
                                Size.Large -> MaterialTheme.typography.bodyLarge
                            }
                        )
                        Spacer(modifier = Modifier.width((3 * SettingsHolder.textScale.value).dp))
                    }
                }

                Row {
                    Text(
                        text = "Prep Time: ".plus(recipe.prepTime.toString()),
                        style = DetailsTextStyle(),
                        modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp)
                    )
                    Text(
                        text = "Cook Time: ".plus(recipe.cookTime.toString()),
                        style = DetailsTextStyle(),
                        modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp)
                    )
                }
                Row {
                    Text(
                        text = "Total Time: ".plus(
                            recipe.cookTime.plus(recipe.prepTime).toString()
                        ),
                        style = DetailsTextStyle(),
                        modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp)
                    )
                    Text(
                        text = "Serving Size: ".plus(scaleRecipeServings(recipe.servings, slider)),
                        style = DetailsTextStyle(),
                        modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp)
                    )
                }
            }

            if (DisplayManager.orientation.value == Orientation.Landscape) {
                Column(modifier = Modifier.weight(1f)) {
                    var text by remember { mutableStateOf(recipe.getNoteState()) }
                    val maxLength = 500

                    TextField(
                        value = text,
                        onValueChange = { newText ->
                            if (newText.length <= maxLength) {
                                text = newText
                            }
                        },
                        textStyle = MaterialTheme.typography.bodySmall,
                        label = { Text("Recipe Notes") },
                        modifier = Modifier.padding(16.dp).size(1000.dp, 250.dp)
                    )
                    Column {

                        Text(
                            style = MaterialTheme.typography.labelLarge,
                            modifier = Modifier.padding(start = 20.dp),
                            text = text.length.toString().plus("/").plus(maxLength)
                        )

                        var showFeedback by remember { mutableStateOf(false) }

                        Button(
                            onClick = {
                                recipe.setNotes(text)
                                showFeedback = true
                                onNotes.invoke()
                            },
                            modifier = Modifier.padding(all = 12.dp)
                        ) {
                            Text("Save")
                        }

                        if(showFeedback)
                            FeedbackToast("Saved!") {
                                showFeedback = false
                            }
                    }
                }
            }
            if (showNotes) {
                Dialog(
                    onDismissRequest = onNotes,
                ) {
                    Card {
                        var text by remember { mutableStateOf(recipe.getNoteState()) }
                        val maxLength = 500

                        TextField(
                            value = text,
                            onValueChange = { newText ->
                                if (newText.length <= maxLength) {
                                    text = newText
                                }
                            },
                            textStyle = MaterialTheme.typography.bodySmall,
                            label = { Text("Recipe Notes") },
                            modifier = Modifier.padding(16.dp).size(1000.dp, 250.dp)
                        )
                        Row(modifier = Modifier.align(Alignment.End)) {

                            Text(
                                style = MaterialTheme.typography.labelLarge,
                                text = text.length.toString().plus("/").plus(maxLength)
                            )

                            var showFeedback by remember { mutableStateOf(false) }

                            Button(
                                onClick = {
                                    recipe.setNotes(text)
                                    showFeedback = true
                                },
                                modifier = Modifier.padding(all = 12.dp)
                            ) {
                                Text("Save")
                            }

                            if(showFeedback)
                                FeedbackToast("Saved!") {
                                    showFeedback = false
                                }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DetailsTextStyle() : TextStyle {
    return when(DisplayManager.size.value) {
        Size.Small -> MaterialTheme.typography.bodyMedium
        Size.Medium -> MaterialTheme.typography.bodyMedium
        Size.Large -> MaterialTheme.typography.bodyLarge
    }
}

@Composable
fun ingredientsHeader(recipe: Recipe)
{
    AnimateInEffect(
        recipe = recipe,
        intervalStart = 0 / (recipe.instructions.size + recipe.ingredients.size + 2).toFloat(),
        content = {
            Text(
                text = "INGREDIENTS",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.W700,
                modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp)
            )
        })
}

@Composable
fun stepsHeader(recipe: Recipe)
{
    AnimateInEffect(
        recipe = recipe,
        intervalStart = (recipe.ingredients.size + 1) / (recipe.instructions.size + recipe.ingredients.size + 2).toFloat(),
        content = {
            Text(
                text = "STEPS",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.W700,
                modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp)
            )
        }
    )
}

internal fun LazyListScope.ingredients(
    recipe: Recipe,
    slider: Float,
){
    itemsIndexed(recipe.ingredients) { index, value ->
        AnimateInEffect(
            intervalStart = (index + 1) / (recipe.ingredients.size + 1).toFloat(),
            recipe = recipe,
            content = {
                if (value.startsWith("HEADER-")) {
                    Column {
                        HorizontalDivider(
                            thickness = 2.dp,
                            color = if (recipe.bgColor != MaterialTheme.colorScheme.primaryContainer) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.background,
                            modifier = Modifier.padding(top = 16.dp)
                        )
                        Text(
                            text = value.removePrefix("HEADER-"),
                            style = MaterialTheme.typography.headlineSmall,
                            modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp)
                        )

                    }
                } else {
                    IngredientItem(recipe, scaleRecipeServings(value, slider), index)
                }
            }
        )
    }
}

internal fun LazyListScope.steps(
    recipe: Recipe,
    slider: Float,
)
{

    val steps = if(SettingsHolder.discreet.value) {
        splitListByDelimiterIgnoringBrackets(recipe.instructions)
    } else {
        recipe.instructions
    }


    itemsIndexed(steps) { index, value ->
        AnimateInEffect(
            recipe = recipe,
            intervalStart = (index + 1) / (steps.size + 1).toFloat(),
            content = {
                if (value.startsWith("HEADER-")) {
                    Column {
                        HorizontalDivider(
                            thickness = 2.dp,
                            color = if (recipe.bgColor != MaterialTheme.colorScheme.primaryContainer) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.background,
                            modifier = Modifier.padding(top = 16.dp)
                        )
                        Text(
                            text = value.removePrefix("HEADER-"),
                            style = MaterialTheme.typography.headlineSmall,
                            modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp)
                        )
                    }
                }else {
                InstructionItem(recipe.bgColor, steps, index, slider)
                }
            })
    }
}

fun scaleRecipeServingsInstructions(input: String, value: Float): String {
    val regex = Regex("\\[[+-]?([0-9]*[.])?[0-9]+")
    return regex.replace(input) { matchResult ->
        val number = matchResult.value.removePrefix("[").toFloat()
        "[".plus(removeTrailingZeros(number * value))
    }
}

fun scaleRecipeServings(input: String, value: Float): String {
    val regex = Regex("[+-]?([0-9]*[.])?[0-9]+")
    return regex.replace(input) { matchResult ->
        val number = matchResult.value.toFloat()
        removeTrailingZeros(number * value)
    }
}

fun removeTrailingZeros(number: Float): String {
    return if(number.toInt().toFloat() == number)
        number.toInt().toString()
    else
        number.toString()
}

fun splitListByDelimiter(list: List<String>, delimiter: String = "."): List<String> {
    return list.flatMap {it.split(delimiter).map { map -> map.trim() }.filter { filter -> filter.isNotEmpty() }.map { map1 -> map1 + delimiter } }
}

fun splitListByDelimiterIgnoringBrackets(
    list: List<String>,
    delimiter: String = "."
): List<String> {
    return list.flatMap { str ->
        val parts = mutableListOf<String>()
        var currentPart = StringBuilder()
        var bracketLevel = 0

        for (char in str) {
            if (char == '[') {
                bracketLevel++
            } else if (char == ']') {
                bracketLevel--
            }

            if (char.toString() == delimiter && bracketLevel == 0) {
                parts.add(currentPart.toString().trim() + delimiter)
                currentPart = StringBuilder()
            } else {
                currentPart.append(char)
            }
        }

        parts.add(currentPart.toString().trim()) // Add the last part
        parts.filter { it.isNotEmpty() }
    }
}