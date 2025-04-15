package com.menagerie.bakers.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.menagerie.bakers.DisplayManager
import com.menagerie.bakers.Orientation
import com.menagerie.bakers.SettingsHolder
import com.menagerie.bakers.view.util.PartiallyClickableText

@Composable
actual fun SettingsMenu(
    onRandom: () -> Unit,
    onBack: () -> Unit,
    onClear: () -> Unit,
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Row {
            Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                Row {
                    IconButton(
                        onClick = onBack,
                        content = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    )
                }

                Row(modifier = Modifier.padding(16.dp)) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        //Display Settings
                        Text(
                            text = "Display Settings",
                            style = MaterialTheme.typography.headlineSmall
                        )

                        PartiallyClickableText("Current Theme: ", SettingsHolder.theme.value.name, SettingsHolder.setTheme)

                        PartiallyClickableText(
                            "Play Animations: ",
                            if (SettingsHolder.animate.value) "Yes" else "No",
                            SettingsHolder.setAnimate
                        )
                        HorizontalDivider()
                        //END Display

                        //Filter Stuff
                        Text(
                            text = "Filter Settings",
                            style = MaterialTheme.typography.headlineSmall
                        )

                        PartiallyClickableText(
                            "Filter Style:",
                            if (SettingsHolder.AndOrState.value) "OR" else "AND",
                            SettingsHolder.setAndOr
                        )

                        PartiallyClickableText(
                            "Sort By:",
                            SettingsHolder.sortBy.value.name,
                            SettingsHolder.setSortBy,
                        )

                        PartiallyClickableText(
                            "Sort Order:",
                            if (SettingsHolder.descending.value) "DESC" else "ASC",
                            SettingsHolder.setDescent
                        )
                        //END Filter
                        HorizontalDivider()

                        //Beta Recipes
                        Text(
                            text = "Beta Recipe Settings",
                            style = MaterialTheme.typography.headlineSmall
                        )

                        PartiallyClickableText("Use extra discreet steps for recipes?",  if (SettingsHolder.discreet.value) "Yes" else "No", SettingsHolder.setDiscreet)

                        PartiallyClickableText("Show", SettingsHolder.tttLevel.value.name, SettingsHolder.setTTTLevel, "recipes or better")

                        Row {
                            Text(
                                text = "Help Us Improve! Show Only Recipes with Missing Info?",
                                modifier = Modifier.align(Alignment.CenterVertically)
                            )
                            Checkbox(
                                checked = SettingsHolder.showBetaRecipes.value,
                                onCheckedChange = {SettingsHolder.setShowBeta},
                                modifier = Modifier.align(Alignment.CenterVertically).size((20 * SettingsHolder.textScale.value ).dp)
                            )
                        }
                        //END BETA

                        HorizontalDivider()

                        Text("Accessibility", style = MaterialTheme.typography.headlineSmall)

                        Row {

                            var slider by remember { mutableFloatStateOf(SettingsHolder.textScale.value) }

                            Text(
                                text = "UI Scale: ".plus(slider).plus("x"),
                                modifier = Modifier.align(Alignment.CenterVertically)
                            )
                            Slider(
                                value = slider,
                                steps = 3,
                                valueRange = .5f .. 2.5f ,
                                onValueChange = {
                                    slider = it
                                    SettingsHolder.setScale(it)
                                }
                            )
                        }

                        HorizontalDivider()

                        //DANGER
                        Text(
                            text = "DANGER ZONE",
                            style = MaterialTheme.typography.headlineSmall
                        )

                        PartiallyClickableText(
                            "Clear Settings?",
                            clickable = "CLEAR ALL SETTINGS",
                            onClick = onClear
                        )
                    }
                }
            }
            Column(modifier = Modifier.weight(if(DisplayManager.orientation.value == Orientation.Landscape) 3f / SettingsHolder.textScale.value else 1.5f / SettingsHolder.textScale.value)){ } //empty weight pusher
        }
    }
}