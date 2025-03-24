package com.menagerie.bakers.view

import androidx.compose.runtime.Composable

@Composable
expect fun SettingsMenu(
    onRandom: () -> Unit,
    onBack: () -> Unit,
    onClear: () -> Unit,
)