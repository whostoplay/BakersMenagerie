package com.menagerie.bakers.view

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.menagerie.bakers.SortBy
import com.menagerie.bakers.Theme
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.view.util.MainDropDown

@Composable
actual fun SettingsMenu(
    theme: Theme,
    onTheme: () -> Unit,
    animate: Boolean,
    onAnim: () -> Unit,
    helpUs: Boolean,
    onHelpToggle: (Boolean) -> Unit,
    ttt: TTT,
    onTTTToggle: () -> Unit,
    andOr: Boolean,
    onAndOr: () -> Unit,
    sortBy: SortBy,
    onSortToggle: () -> Unit,
    descending: Boolean,
    onDesc: () -> Unit,
    onRandom: () -> Unit,
    onBack: () -> Unit,
    onClear: () -> Unit,
    discreet: Boolean,
    onDiscreet: () -> Unit,
) {
    MainDropDown(
        modifier = Modifier,
        andOr = andOr,
        descending = descending,
        theme = theme,
        sortBy = sortBy,
        helpUs = helpUs,
        animate = animate,
        ttt = ttt,
        onHelp = onHelpToggle,
        onTTTToggle = onTTTToggle,
        onTag = onAndOr,
        onSortBy = onSortToggle,
        onDesc = onDesc,
        onTheme = onTheme,
        onAnim = onAnim,
        onRandom = onRandom,
        onBack = {},
        onDiscreet = onDiscreet,
        discreet = discreet,
    ) { }
}