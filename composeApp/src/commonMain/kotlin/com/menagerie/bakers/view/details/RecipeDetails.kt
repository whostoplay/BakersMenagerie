package com.menagerie.bakers.view.details

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.menagerie.bakers.DisplayManager
import com.menagerie.bakers.Size
import com.menagerie.bakers.Orientation
import com.menagerie.bakers.model.Recipe



@Composable
fun RecipeDetails(
    recipe: Recipe,
    multipleRecipes: Boolean,
    animate: Boolean,
    discreet: Boolean,
    goForward: () -> Unit,
    navController: NavHostController,
    navTo: String,
) {
    if ((DisplayManager.size == Size.Large  || DisplayManager.size == Size.Medium) && DisplayManager.orientation == Orientation.Landscape)
        RecipeDetailsLarge(
            recipe = recipe,
            multipleRecipes = multipleRecipes,
            goForward = goForward,
            navController = navController,
            animate = animate,
            discreet = discreet,
            navTo = navTo
        )
    else
        RecipeDetailsSmall(
            recipe = recipe,
            animate = animate,
            discreet = discreet,
            navController = navController,
            navTo = navTo,
        )
}