package details

import DisplayManager
import Orientation
import RecipeDetailsLarge
import RecipeDetailsSmall
import Size
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import model.Recipe


@Composable
fun RecipeDetails(
    recipe: Recipe,
    multipleRecipes: Boolean,
    goForward: () -> Unit,
    navController: NavHostController,
) {
    if ((DisplayManager.size == Size.Large  || DisplayManager.size == Size.Medium) && DisplayManager.orientation == Orientation.Landscape)
        RecipeDetailsLarge(
            recipe = recipe,
            multipleRecipes = multipleRecipes,
            goForward = goForward,
            navController = navController,
        )
    else
        RecipeDetailsSmall(
            recipe = recipe,
            navController = navController,
        )
}