package com.menagerie.bakers.model

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import org.jetbrains.compose.resources.DrawableResource
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources._10_strawberries
import com.menagerie.bakers.SettingsHolder
import kotlin.time.Duration

enum class TagType {
    COURSE,         // Breads, Apps, Desserts, Entrees, etc
    CUISINE,        // Country or Ethnicity of Origin
    FLAVOUR,        // Spicy, Sweet, Sour, Umami, Delicious
    TECHNIQUE,        // Fried, Baked, Boiled, Poached, etc
    PROTEIN,
}

enum class Protein {
    CHICKEN,
    PORK,
    BEEF,
    FISH,
    TOFU,
    PANEER,
}

//For internal use and display purposes only (see get Recipe)
enum class TTT {
    TRIED,  //We've picked up a new recipe!
    TESTED, //We've made this recipe several times
    TRUE,   //We've made this recipe a dozen times
}

data class Recipe(
    val title: String = "PLACEHOLDER",
    val description: String = "PLEASE DON'T FORGET ABOUT ME",
    val prepTime: Duration = Duration.INFINITE,
    val cookTime: Duration = Duration.INFINITE,
    val servings: String = "Enough",
    val ingredients: List<String> = listOf(),
    val instructions: List<String> = listOf(),
    val tags: Map<String, TagType> = mapOf(),
    val image: DrawableResource = Res.drawable._10_strawberries,
    val linkedRecipes : List<Recipe> = listOf(),
    var bgColor: Color = Color.White,
    var favourite: MutableState<Boolean> = mutableStateOf(false),
    var notes: MutableState<String> = mutableStateOf(""),
    var ttt: TTT = TTT.TRIED,
    val proteins: List<Protein> = listOf()

) {

    fun getFavouriteState(): Boolean {
        SettingsHolder.getFavourite(title)?.let { favourite.value = it }
        return favourite.value
    }

    val setFavourite = {
        favourite.value = !favourite.value
        SettingsHolder.setFavourite(title, favourite.value)
    }

    fun getNoteState(): String {
        SettingsHolder.getNotes(title)?.let {notes.value = it}
        return notes.value
    }

    fun setNotes(notesStr: String) {
        notes.value = notesStr
        SettingsHolder.setNotes(title, notes.value)
    }

}

