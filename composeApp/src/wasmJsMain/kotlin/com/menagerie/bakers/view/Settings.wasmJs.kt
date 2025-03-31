package com.menagerie.bakers.view

import androidx.compose.runtime.Composable
import com.menagerie.bakers.SortBy
import com.menagerie.bakers.Theme
import com.menagerie.bakers.model.TTT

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
}