import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.Button
import androidx.compose.material.Card
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.FilterChip
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.PathNode
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import details.RecipeDetails
import model.Recipe
import model.exampleList
import model.exampleTags
import recipeslist.RecipesListScreen
import sensor.SensorManager

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun App(sensorManager: SensorManager?, isLarge: Boolean = false) {

    val fontFamily = getFontFamily()
    val navController = rememberNavController()

    MaterialTheme(typography = getTypography(fontFamily)) {

        var show by remember { mutableStateOf(false) }
        var tags = remember { mutableStateListOf<String>() }


        if(show){
            filterCard {
                tags.removeAll(tags)
                tags.addAll(it)
                print(tags)
                show = false }
        }

        val filteredItems = getFilteredRecipeList(tags)
        var currentRecipe = filteredItems.first()

        Scaffold {
            Column {
                Row {
                    Button(
                        onClick = {
                            show = true
                        },
                    ) {
                        Text(text = "Filter")
                    }
                }

                SharedTransitionLayout {
                    val sharedTransitionScope = this
                    NavHost(
                        navController = navController,
                        startDestination = RecipeAppScreen.List.name,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        composable(route = RecipeAppScreen.List.name) {
                            RecipesListScreen(animatedVisibilityScope = this,
                                sharedTransactionScope = sharedTransitionScope,
                                isLarge = isLarge,
                                items = filteredItems,
                                onClick = { recipe ->
                                    currentRecipe = recipe
                                    navController.navigate(RecipeAppScreen.Details.name)
                                })
                        }
                        composable(route = RecipeAppScreen.Details.name) {
                            RecipeDetails(animatedVisibilityScope = this,
                                sharedTransactionScope = sharedTransitionScope,
                                isLarge = isLarge,
                                sensorManager = sensorManager,
                                recipe = currentRecipe,
                                goBack = { navController.popBackStack() })
                        }
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterialApi::class)
@Composable
fun filterCard(
    onDismissRequest : (List<String>) -> Unit,
) {

    val tags by remember { mutableStateOf(exampleTags) }
    var tagsFiltered: List<String> = listOf()

    Dialog(onDismissRequest = {

        onDismissRequest(tagsFiltered)

    }) {
        Card {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 128.dp)
            ) {
                items(tags) { tag ->
                    var selected by remember { mutableStateOf(false) }
                    FilterChip(
                        selected = selected,
                        onClick = {
                            selected = !selected
                            tagsFiltered = if(selected) {
                                tagsFiltered.plus(tag)
                            } else{
                                tagsFiltered.minus(tag)
                            }
                                  },
                        content = { Text(tag) }
                    )
                }
            }
        }
    }
}

enum class RecipeAppScreen {
    List, Details,
}

@Composable
fun getFilteredRecipeList(
    tags: List<String>
) : List<Recipe> {
    val exampleRecipes by remember { mutableStateOf(exampleList) }
    val items : MutableList<Recipe> = mutableListOf()

    items.addAll(exampleRecipes)
    val recipes = items.filter { it.tags.containsAll(tags)}

    return recipes
}

@Composable
fun getRecipeList() : List<Recipe> {
    val exampleRecipes by remember { mutableStateOf(exampleList) }
    val items : MutableList<Recipe> = mutableListOf()

    items.addAll(exampleRecipes)

    return items
}