package model

import androidx.compose.ui.graphics.Color
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.ExperimentalResourceApi

enum class TagType {
    CUISINE,        // Country or Ethnicity of Origin
    COURSE,         // Breads, Apps, Desserts, Entrees, etc
    FLAVOUR,        // Spicy, Sweet, Sour, Umami, Delicious
    COOKING,        // Fried, Baked, Boiled, Poached, etc
    EXAMPLES,       // Example Recipes that might only appear in debug mode?
}

/**
 * Sourced from abdulbasit
 */

data class Recipe @OptIn(ExperimentalResourceApi::class) constructor(
    val id: Int,
    val title: String,
    val description: String,
    val ingredients: List<String>,
    val instructions: List<String>,
    val tags: Map<String, TagType>,
    val image: DrawableResource,
    val bgImage: DrawableResource? = null,
    val bgImageLarge: DrawableResource? = null,
    val bgColor: Color
)

