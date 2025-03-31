package com.menagerie.bakers.view.util

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.onPointerEvent
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.window.Popup
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalComposeUiApi::class)
@Composable
actual fun TooltipIcon(
    painter: Painter,
    description: String,
    modifier: Modifier
) {

    var isVisible by remember { mutableStateOf(false)}
    var tooltipOffset by remember { mutableStateOf(IntOffset.Zero) }

    Box {
        Icon(
            painter = painter,
            contentDescription = description,
            modifier = modifier
                .onPointerEvent(PointerEventType.Enter) {
                            tooltipOffset = IntOffset(it.changes.first().position.x.toInt() + 10, it.changes.first().position.y.toInt() - 20,)
                            isVisible = true
                        }
                .onPointerEvent(PointerEventType.Exit) {
                            isVisible = false
                }
        )

        if(isVisible) {
            Popup(offset = tooltipOffset) {
                Box(modifier = Modifier.background(MaterialTheme.colorScheme.background)) {
                    Text(description, modifier = Modifier.padding(2.dp))
                }

            }
        }
    }


}