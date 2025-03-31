package com.menagerie.bakers.view.util

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds


@Composable
actual fun TooltipIcon(
    painter: Painter,
    description: String,
    modifier: Modifier
) {
    var isVisible by remember { mutableStateOf(false) }
    var timeLeft by remember { mutableStateOf(1.5.seconds) }
    var isRunning by remember { mutableStateOf(false) }
    var tooltipOffset by remember { mutableStateOf(IntOffset.Zero) }
    val density = LocalDensity.current
    var job: Job? by remember { mutableStateOf(null) }

    Box{
        Icon(
            painter = painter,
            contentDescription = description,
            modifier = modifier
                .pointerInput(Unit) {
                    detectTapGestures(onPress = {
                        tooltipOffset =
                            IntOffset(it.x.toInt(), it.y.toInt() + (20 * density.density).toInt())
                        isVisible = true

                        if(!isRunning) {
                            isRunning = true
                            timeLeft = 1.seconds
                            job = CoroutineScope(Dispatchers.Main).launch {
                                while (timeLeft > Duration.ZERO) {
                                    delay(100.milliseconds)
                                    timeLeft -= 100.milliseconds
                                }
                                isRunning = false
                                isVisible = false
                            }
                        } else {
                            job?.cancel()
                            isRunning = false
                        }
                    })
                }
        )
        if(isVisible) {
            Popup(offset = tooltipOffset) {
                Box(modifier = Modifier.background(MaterialTheme.colorScheme.background).alpha((timeLeft / 1.5.seconds).toFloat())) {
                    Text(description, modifier = Modifier.padding(2.dp))
                }

            }
        }
    }

}