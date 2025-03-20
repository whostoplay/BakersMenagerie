package com.menagerie.bakers.view.util

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.menagerie.bakers.Device
import com.menagerie.bakers.DisplayManager
import com.menagerie.bakers.SortBy
import com.menagerie.bakers.Theme
import com.menagerie.bakers.model.TTT

@Composable
fun MainDropDown(
    modifier : Modifier,
    andOr: Boolean,
    descending: Boolean,
    theme: Theme,
    sortBy: SortBy,
    helpUs: Boolean,
    ttt: TTT,
    onHelp: () -> Unit,
    onHelpToggle: () -> Unit,
    onTag: () -> Unit,
    onSortBy: () -> Unit,
    onDesc: () -> Unit,
    onTheme: () -> Unit,
    onRandom: () -> Unit,
    onBack: () -> Unit,
    onClose: () -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }

    Box(
        modifier = modifier

    ) {
        IconButton(onClick = { expanded = !expanded }) {
            Icon(imageVector = Icons.Default.MoreVert, contentDescription = "More Options")
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(
                text = { Text("Current Theme: ".plus(theme.name)) },
                onClick = onTheme
            )

            HorizontalDivider()

            DropdownMenuItem(
                text = { Text("Filter Style: ".plus(if(andOr) "OR" else "AND")) },
                onClick = onTag
            )
            DropdownMenuItem(
                text = { Text(text = "Sort By: ".plus(sortBy.name)) },
                onClick = onSortBy
            )
            DropdownMenuItem(
                text = { Text(text = "Sort Order: ".plus(if(descending)"DESC" else "ASC")) },
                onClick = onDesc
            )

            var expandedDebug by remember { mutableStateOf(false) }

            DropdownMenuItem(
                text = {
                    Row {
                        Text(text = "Debug Recipes")
                        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "")
                    }
                },
                onClick = {expandedDebug = true}
            )

            if(expandedDebug)
                innerDropDown(
                    onDismiss = {expandedDebug = false},
                    onHelp = onHelp,
                    helpUs = helpUs,
                    ttt = ttt,
                    onHelpToggle = onHelpToggle,
                    expandedDebug = expandedDebug
                )



            HorizontalDivider()

            DropdownMenuItem(
                text = { Text("Random Filtered Recipe") },
                onClick = onRandom
            )
            when(DisplayManager.device) {

                Device.Android -> {}
                Device.Web, Device.Desktop ->
                 {
                    HorizontalDivider()

                    DropdownMenuItem(
                        text = { Text("Go Back") },
                        onClick = onBack
                    )

                    if (DisplayManager.device == Device.Desktop)
                        DropdownMenuItem(
                            text = { Text("Close app") },
                            onClick = onClose
                        )
                }
            }
        }
    }
}

@Composable
fun innerDropDown(
    onDismiss: () -> Unit,
    onHelp: () -> Unit,
    helpUs: Boolean,
    ttt: TTT,
    onHelpToggle: () -> Unit,
    expandedDebug: Boolean,

) {
    Column {
        DropdownMenu(
            expanded = expandedDebug,
            onDismissRequest = onDismiss
        ) {
            DropdownMenuItem(
                text = {
                    Text(
                        text = "Help Us Improve! Show Only Recipes with Missing Info?: ".plus(
                            helpUs.toString()
                        )
                    )
                },
                onClick = onHelp
            )
            DropdownMenuItem(
                text = {
                    Text(text = "Show ".plus(ttt.name).plus(" recipes or better"))
                },
                onClick = onHelpToggle
            )
        }
    }
}