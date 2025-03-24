package com.menagerie.bakers

import androidx.compose.runtime.mutableStateOf
import com.russhwolf.settings.Settings

object SettingsKeys {
    const val THEME_KEY = "theme"
    const val SORT_BY_KEY = "sortBy"
    const val TTT_KEY = "ttt"
    const val AON_KEY = "aon"
    const val DESC_KEY = "desc"
    const val ANIM_KEY = "animate"
    const val DISCREET_KEY = "discreet"
}

object SettingsHolder {
    private val settings = Settings()

    private val initialTheme = when (settings.getStringOrNull(SettingsKeys.THEME_KEY)) {
        Theme.Light.name -> Theme.Light
        Theme.Dark.name -> Theme.Dark
        Theme.Auto.name -> Theme.Auto
        else -> Theme.Auto
    }

    var theme = mutableStateOf(initialTheme)


    val setTheme = {
        val newTheme = when (theme.value) {
            Theme.Auto -> Theme.Light
            Theme.Light -> Theme.Dark
            Theme.Dark -> Theme.Auto
        }
        theme.value = newTheme // Update the MutableState!
        settings.putString(SettingsKeys.THEME_KEY, newTheme.name) // Update storage
    }
}