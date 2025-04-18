package com.menagerie.bakers.view.details

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.menagerie.bakers.DisplayManager
import com.menagerie.bakers.SettingsHolder
import com.menagerie.bakers.Size

@Composable
fun InstructionItem(
    bgColor: Color,
    steps: List<String>,
    index: Int,
    slider: Float) {
    Box(modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
                .border(
                    width = 2.dp,
                    color = if (bgColor != MaterialTheme.colorScheme.primaryContainer) {
                        if (index % 2 == 0) {
                            MaterialTheme.colorScheme.secondaryContainer
                        } else {
                            MaterialTheme.colorScheme.onBackground
                        }
                    } else
                        if (index % 2 == 0) {
                            MaterialTheme.colorScheme.background
                        } else {
                            MaterialTheme.colorScheme.onBackground
                        },
                    shape = RoundedCornerShape(35.dp)
                )
        ) {
            SelectionContainer {

                val style = when(DisplayManager.size.value) {
                    Size.Small -> MaterialTheme.typography.bodySmall
                    Size.Medium -> MaterialTheme.typography.bodyMedium
                    Size.Large -> MaterialTheme.typography.bodyLarge
                }

                Text(
                    text = boldBracketedText(scaleRecipeServingsInstructions(steps[index], slider), style.fontSize),
                    style = style,
                    modifier = Modifier
                        .fillMaxWidth().fillMaxHeight()
                        .padding(start = 70.dp, end = 20.dp, top = 20.dp, bottom = 20.dp),
                )
            }
        }

        Box(
            modifier = Modifier
        ) {
            Box(
                modifier = Modifier
                    .size((50 * SettingsHolder.textScale.value).dp)
                    .shadow(elevation = 10.dp, shape = CircleShape)
                    .background(
                        if (bgColor != MaterialTheme.colorScheme.primaryContainer) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.background,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {


                Text(
                    text = getOffsetIndex(steps, steps[index]),
                    style = MaterialTheme.typography.displayMedium.copy(
                        lineHeightStyle = LineHeightStyle(
                            alignment = LineHeightStyle.Alignment.Center,
                            trim = LineHeightStyle.Trim.None
                        )
                    ),
                    color = if (bgColor != MaterialTheme.colorScheme.primaryContainer) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(5.dp).rotate(-30f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis

                )
            }
        }
    }
}

fun getOffsetIndex(instructions: List<String>, s: String): String {

    var realIndex = 0

    for(str in instructions)
    {
        if(str.startsWith("HEADER-").not())
            realIndex++

        if(str == s)
            break
    }

    return realIndex.toString()

}

fun boldBracketedText(inputText: String, fontSize: TextUnit): AnnotatedString {
    val builder = AnnotatedString.Builder()
    var currentIndex = 0

    while (true) {
        val startIndex = inputText.indexOf('[', currentIndex)
        if (startIndex == -1) {
            builder.append(inputText.substring(currentIndex))
            break
        }

        val endIndex = inputText.indexOf(']', startIndex)
        if (endIndex == -1) {
            builder.append(inputText.substring(currentIndex))
            break
        }

        builder.append(inputText.substring(currentIndex, startIndex))
        builder.withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, fontSize = fontSize.times(1.05f) )) {
            builder.append(inputText.substring(startIndex, endIndex + 1))
        }

        currentIndex = endIndex + 1
    }

    return builder.toAnnotatedString()
}
