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
import com.menagerie.bakers.SettingsHolder
import com.menagerie.bakers.SortBy
import com.menagerie.bakers.model.TTT
import com.menagerie.bakers.isDebug

@Composable
fun MainDropDown(
    modifier : Modifier,
    andOr: Boolean,
    descending: Boolean,
    sortBy: SortBy,
    helpUs: Boolean,
    animate: Boolean,
    discreet: Boolean,
    ttt: TTT,
    onHelp: (Boolean) -> Unit,
    onTTTToggle: () -> Unit,
    onTag: () -> Unit,
    onSortBy: () -> Unit,
    onDesc: () -> Unit,
    onAnim: () -> Unit,
    onDiscreet: () -> Unit,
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
                text = { Text("Current Theme: ".plus(SettingsHolder.theme.value.name)) },
                onClick = SettingsHolder.setTheme
            )

            DropdownMenuItem(
                text = { Text("Play Animations? ".plus(animate)) },
                onClick = onAnim
            )

            HorizontalDivider()


            if (DisplayManager.device != Device.Web)
                nonWebDropdown(
                    onTag = onTag,
                    onSortBy = onSortBy,
                    onDesc = onDesc,
                    andOr = andOr,
                    sortBy = sortBy,
                    descending = descending,
                    onHelp = onHelp,
                    helpUs = helpUs,
                    ttt = ttt,
                    onTTTToggle = onTTTToggle,
                    discreet = discreet,
                    onDiscreet = onDiscreet,
                )

            HorizontalDivider()

            DropdownMenuItem(
                text = { Text("Random Filtered Recipe") },
                onClick = onRandom
            )
            when (DisplayManager.device) {

                Device.Android -> {}
                Device.Web, Device.Desktop -> {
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
    onHelp: (Boolean) -> Unit,
    helpUs: Boolean,
    ttt: TTT,
    onTTTToggle: () -> Unit,
    expandedDebug: Boolean,
    onDiscreet: () -> Unit,
    discreet: Boolean,
) {
    Column {
        DropdownMenu(
            expanded = expandedDebug,
            onDismissRequest = onDismiss
        ) {

            DropdownMenuItem(
                text = {
                    Text(
                        text = "Show Extra Discreet Recipe Steps?: ".plus(discreet.toString())
                    )
                },
                onClick = onDiscreet
            )

            DropdownMenuItem(
                text = {
                    Text(
                        text = "Help Us Improve! Show Only Recipes with Missing Info?: ".plus(
                            helpUs.toString()
                        )
                    )
                },
                onClick = {onHelp(helpUs)}
            )
            DropdownMenuItem(
                text = {
                    Text(text = "Show ".plus(ttt.name).plus(" recipes or better"))
                },
                onClick = onTTTToggle
            )
        }
    }
}

@Composable
fun nonWebDropdown(
    onTag: () -> Unit,
    onSortBy: () -> Unit,
    onDesc: () -> Unit,
    andOr: Boolean,
    sortBy: SortBy,
    descending: Boolean,
    onHelp: (Boolean) -> Unit,
    helpUs: Boolean,
    ttt: TTT,
    onTTTToggle: () -> Unit,
    discreet: Boolean,
    onDiscreet: () -> Unit,
) {

    var expandedFilter by remember { mutableStateOf(false) }

    DropdownMenuItem(
        text = {
            Row {
                Text(text = "Filter Options")
                Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "")
            }
        },
        onClick = {expandedFilter = true}
    )

    if(expandedFilter)
        FilterDropdown(
            onTag = onTag,
            onSortBy = onSortBy,
            onDesc = onDesc,
            andOr = andOr,
            sortBy = sortBy,
            descending = descending,
            expanded = expandedFilter,
        ) {expandedFilter = false}

    var expandedDebug by remember { mutableStateOf(false) }

    if(isDebug)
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
            onTTTToggle = onTTTToggle,
            expandedDebug = expandedDebug,
            discreet = discreet,
            onDiscreet = onDiscreet,
        )
}

@Composable
fun FilterDropdown(
    onTag: () -> Unit,
    onSortBy: () -> Unit,
    onDesc: () -> Unit,
    andOr: Boolean,
    sortBy: SortBy,
    descending: Boolean,
    expanded: Boolean,
    onDismiss: () -> Unit
){
    Column {
        DropdownMenu(
            onDismissRequest = onDismiss,
            expanded = expanded
        ) {
            DropdownMenuItem(
                text = { Text("Filter Style: ".plus(if (andOr) "OR" else "AND")) },
                onClick = onTag
            )
            DropdownMenuItem(
                text = { Text(text = "Sort By: ".plus(sortBy.name)) },
                onClick = onSortBy
            )
            DropdownMenuItem(
                text = { Text(text = "Sort Order: ".plus(if (descending) "DESC" else "ASC")) },
                onClick = onDesc
            )
        }
    }
}