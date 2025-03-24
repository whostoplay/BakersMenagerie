package com.menagerie.bakers.view

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.menagerie.bakers.view.util.MainDropDown

@Composable
actual fun SettingsMenu(
    onRandom: () -> Unit,
    onBack: () -> Unit,
    onClear: () -> Unit,
) {
    MainDropDown(
        modifier = Modifier,
        onRandom = onRandom,
        onBack = {},
    ) { }
}