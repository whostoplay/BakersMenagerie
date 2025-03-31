package com.menagerie.bakers.view.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter

@Composable
expect fun TooltipIcon(
    painter: Painter,
    description: String,
    modifier: Modifier = Modifier
)