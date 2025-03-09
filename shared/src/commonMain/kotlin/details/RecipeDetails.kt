package details

import RecipeDetailsLarge
import RecipeDetailsSmall
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import model.Recipe
import sensor.SensorManager

/**
 * Created by abdulbasit on 29/07/2023.
 */

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun RecipeDetails(
    recipe: Recipe,
    goBack: () -> Unit,
    sensorManager: SensorManager?,
    isLarge: Boolean,
    isWebApp: Boolean,
    navController: NavHostController,
    isPortrait: Boolean,
) {
    if (isLarge && isPortrait.not()) RecipeDetailsLarge(
        recipe = recipe,
        goBack = goBack,
        sensorManager = sensorManager,
        navController = navController,
    )
    else RecipeDetailsSmall(
        recipe = recipe,
        goBack = goBack,
        sensorManager = sensorManager,
        isWebApp = isWebApp,
        navController = navController,
    )
}