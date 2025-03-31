package com.menagerie.bakers.view.util

import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter


@Composable
actual fun TooltipIcon(
    painter: Painter,
    description: String,
    modifier: Modifier
) {

    Icon(
        painter = painter,
        contentDescription = description,
        modifier = modifier
    )

}