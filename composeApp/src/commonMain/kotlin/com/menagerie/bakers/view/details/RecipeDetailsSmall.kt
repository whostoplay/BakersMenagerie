package com.menagerie.bakers.view.details

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.chicken
import bakersmenagerie.composeapp.generated.resources.cow
import bakersmenagerie.composeapp.generated.resources.fish
import bakersmenagerie.composeapp.generated.resources.paneer
import bakersmenagerie.composeapp.generated.resources.pig
import bakersmenagerie.composeapp.generated.resources.tofu
import com.menagerie.bakers.DisplayManager
import com.menagerie.bakers.Orientation
import com.menagerie.bakers.RecipeAppScreen
import com.menagerie.bakers.SettingsHolder
import com.menagerie.bakers.model.Protein
import com.menagerie.bakers.model.Recipe
import com.menagerie.bakers.view.util.BackForwardButton
import com.menagerie.bakers.view.util.RecipeScaleSlider
import com.menagerie.bakers.view.util.TooltipIcon
import org.jetbrains.compose.resources.painterResource


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun RecipeDetailsSmall(
    recipe: Recipe,
    navController: NavHostController,
    navTo: String,
    multipleRecipes: Boolean,
    goForward: () -> Unit,
    goBack: () -> Unit,
) {
    val imageRotation = remember { mutableStateOf(0) }

    val toolbarOffsetHeightPx = remember { mutableStateOf(340f) }
    val nestedScrollConnection = remember {
        object : NestedScrollConnection {
            override fun onPreScroll(
                available: Offset, source: NestedScrollSource
            ): Offset {
                val delta = available.y
                val newOffset = toolbarOffsetHeightPx.value + delta
                toolbarOffsetHeightPx.value = newOffset.coerceIn(0f, 340f)
                imageRotation.value += (available.y * 0.5).toInt()
                return Offset.Zero
            }

            override fun onPostScroll(
                consumed: Offset, available: Offset, source: NestedScrollSource
            ): Offset {
                available.y
                return super.onPostScroll(consumed, available, source)
            }

            override suspend fun onPreFling(available: Velocity): Velocity {
                imageRotation.value += available.y.toInt()
                return super.onPreFling(available)
            }
        }
    }

    val listState = rememberLazyListState()
    var slider by remember { mutableFloatStateOf(1f) }
    var reduce by remember { mutableStateOf(true) }
    val favorite = mutableStateOf(recipe.getFavouriteState())
    var show by remember {mutableStateOf(true)}
    var showNotes by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.fillMaxSize()
            .background(color = if (recipe.bgColor == MaterialTheme.colorScheme.primaryContainer) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.background)
            .padding(bottom = 12.dp)
    ) {
        Column {
            LazyColumn(
                modifier = Modifier.fillMaxSize().nestedScroll(nestedScrollConnection),
                state = listState
            ) {

                stickyHeader {
                    var expanded by remember { mutableStateOf(false) }

                    Column {
                        Row {
                            Box(
                                modifier = Modifier.fillMaxWidth()
                                    .background(color = if (recipe.bgColor == MaterialTheme.colorScheme.primaryContainer) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.background)
                            ) {
                                Row {


                                        IconButton(
                                            modifier = Modifier.padding(4.dp),
                                            onClick = {
                                                navController.navigate(navTo) {
                                                    popUpTo(navTo) { inclusive = true }
                                                }
                                            }
                                        ) {
                                            Icon(imageVector = Icons.Default.Home, "Home", modifier = Modifier.size((20 * SettingsHolder.textScale.value).dp))
                                        }
                                    if(DisplayManager.orientation.value == Orientation.Landscape) {
                                        BackForwardButton(goBack, text = "")
                                    }


                                    Box(modifier = Modifier.weight(1f).padding(4.dp)) {
                                        SelectionContainer {
                                            Text(
                                                text = recipe.title.plus(" ").plus(slider)
                                                    .plus("x"),
                                                style = MaterialTheme.typography.headlineMedium,
                                                maxLines = 2,
                                                overflow = TextOverflow.Visible
                                            )
                                        }
                                    }

                                    IconButton(
                                        onClick = {
                                            showNotes = !showNotes
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Edit,
                                            contentDescription = "",
                                        )
                                    }

                                    IconButton(
                                        onClick = {
                                            favorite.value = !favorite.value
                                            recipe.setFavourite.invoke()
                                        },
                                        modifier = Modifier.padding(all = 4.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (favorite.value) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                            contentDescription = "",
                                            modifier = Modifier.size((20 * SettingsHolder.textScale.value).dp)
                                        )
                                    }

                                    if(DisplayManager.orientation.value == Orientation.Landscape)
                                    {
                                        for(protein in recipe.proteins)
                                        {
                                            val resource = when(protein) {
                                                Protein.CHICKEN -> Res.drawable.chicken
                                                Protein.PORK -> Res.drawable.pig
                                                Protein.BEEF -> Res.drawable.cow
                                                Protein.FISH -> Res.drawable.fish
                                                Protein.TOFU -> Res.drawable.tofu
                                                Protein.PANEER -> Res.drawable.paneer
                                            }

                                            TooltipIcon(painter = painterResource(resource), description = protein.name,
                                                modifier = Modifier.size(50.dp)
                                                    .padding(top = 4.dp, start = 4.dp, end = 4.dp)
                                            )
                                        }
                                    }

                                    if(DisplayManager.orientation.value == Orientation.Landscape)
                                    Spacer(modifier = Modifier.weight(.25f))

                                    if (recipe.linkedRecipes.isNotEmpty()) {
                                        Box(
                                            modifier = Modifier.padding(all = 4.dp),
                                            contentAlignment = Alignment.CenterEnd
                                        ) {
                                            IconButton(onClick = { expanded = !expanded }) {
                                                Icon(
                                                    imageVector = Icons.Default.Info,
                                                    contentDescription = "Linked Recipes",
                                                    modifier = Modifier.size((20 * SettingsHolder.textScale.value).dp)
                                                )
                                            }
                                            DropdownMenu(
                                                expanded = expanded,
                                                onDismissRequest = { expanded = false }
                                            ) {
                                                for (link in recipe.linkedRecipes) {
                                                    DropdownMenuItem(
                                                        text = { Text(text = link.title) },
                                                        onClick = {
                                                            navController.navigate(
                                                                RecipeAppScreen.Details.name.plus(
                                                                    "/${link.title}"
                                                                )
                                                            )
                                                        }
                                                    )
                                                }
                                            }
                                        }
                                    }
                                    if(DisplayManager.orientation.value == Orientation.Landscape)
                                    if (multipleRecipes)
                                        BackForwardButton(goForward, true, " Next")
                                }
                            }
                        }
                        HorizontalDivider(
                            thickness = 2.dp,
                            color = if (recipe.bgColor != MaterialTheme.colorScheme.primaryContainer) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.background,
                        )
                    }
                }

                item {
                    recipeHeader(recipe, slider,{show = it}, {showNotes = !showNotes}, showNotes)
                }

                if(show) {
                    item {
                        RecipeScaleSlider(
                            sliderPosition = slider,
                            steps = if (reduce) 2 else 5,
                            reduce = reduce,
                            onClick = {
                                reduce = !reduce
                                slider = 1f
                            },
                            rangeEnd = if (reduce) 1f else 4f,
                            rangeStart = if (reduce) .25f else 1f,
                        ) { slider = it }
                    }
                }

                item {
                    ingredientsHeader(recipe)
                }

                ingredients(recipe, slider)

                item {
                    stepsHeader(recipe)
                }

                steps(recipe, slider)
            }
        }
    }
}
