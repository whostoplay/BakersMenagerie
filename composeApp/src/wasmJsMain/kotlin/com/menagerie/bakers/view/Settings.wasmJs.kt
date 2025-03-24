package com.menagerie.bakers.view

import androidx.compose.runtime.Composable
import com.menagerie.bakers.model.TTT

@Composable
actual fun SettingsMenu(
    animate: Boolean,
    onAnim: () -> Unit,
    helpUs: Boolean,
    onHelpToggle: (Boolean) -> Unit,
    ttt: TTT,
    onTTTToggle: () -> Unit,
    andOr: Boolean,
    onAndOr: () -> Unit,
    descending: Boolean,
    onDesc: () -> Unit,
    onRandom: () -> Unit,
    onBack: () -> Unit,
    onClear: () -> Unit,
    discreet: Boolean,
    onDiscreet: () -> Unit,
) {
}