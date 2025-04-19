package com.menagerie.bakers.view


import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import bakersmenagerie.composeapp.generated.resources.Res
import bakersmenagerie.composeapp.generated.resources.chef
import bakersmenagerie.composeapp.generated.resources.history_android
import bakersmenagerie.composeapp.generated.resources.tune
import com.menagerie.bakers.Device
import com.menagerie.bakers.DisplayManager
import com.menagerie.bakers.SettingsHolder
import com.menagerie.bakers.Size
import com.menagerie.bakers.model.TipType
import com.menagerie.bakers.model.tipsTricksAndHelpers
import org.jetbrains.compose.resources.painterResource

@Composable
fun HomeScreen(
    onGo: () -> Unit,
    onSurprise: () -> Unit,
    onClose: () -> Unit,
) {
    val text = "Recipes"
    HeaderText(text, onGo, onSurprise, onClose)
}

@Composable
fun HeaderText(
    text: String,
    onGo: () -> Unit,
    onSurprise: () -> Unit,
    onClose: () -> Unit,
) {

    val header = when(DisplayManager.size.value){
        Size.Small -> MaterialTheme.typography.headlineMedium
        Size.Medium -> MaterialTheme.typography.headlineLarge
        Size.Large -> MaterialTheme.typography.headlineLarge
    }

    val lowHead = when(DisplayManager.size.value) {
        Size.Small -> MaterialTheme.typography.headlineSmall
        Size.Medium -> MaterialTheme.typography.headlineSmall
        Size.Large -> MaterialTheme.typography.headlineSmall
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Spacer(modifier = Modifier.fillMaxWidth())
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 10.dp)
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            TipTrickOrHelper(tipsTricksAndHelpers.random())
            Spacer(modifier = Modifier.weight(1f))
            Text (
                text = "Baker's Menagerie",
                style = header,
                textAlign = TextAlign.Center
            )
           Text (
                text = "An Allbright Family Cookbook",
                style = lowHead,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.weight(1f))
           Button(
                modifier = Modifier.padding(12.dp),
                onClick = onGo
            ) {
                Text(text = text, style = MaterialTheme.typography.bodySmall)
            }
            if(DisplayManager.device.value == Device.Web)
            {
                Button(
                    modifier = Modifier.padding(12.dp),
                    onClick = onSurprise
                ){
                    Text("Surprise Me!", style = MaterialTheme.typography.bodySmall)
                }
            }
            if(DisplayManager.device.value == Device.Desktop)
            {
                Button(modifier = Modifier.padding(12.dp),
                    onClick = onClose
                ) {
                    Text("Close", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
fun TipTrickOrHelper(string: String)
{
    val type: TipType
    val text: String

    if(string.contains("REMINDER"))
    {
        text = string.removePrefix("REMINDER-")
        type = TipType.Reminder
    }
    else if(string.contains("TIP"))
    {
        text = string.removePrefix("TIP-")
        type = TipType.Tip
    }
    else {
        text = string.removePrefix("TRICK-")
        type = TipType.Trick
    }

    val size = when (DisplayManager.size.value) {
        Size.Small -> 20.dp
        Size.Medium -> 25.dp
        Size.Large -> 30.dp
    }

    Row (modifier = Modifier.padding(12.dp)) {
        Icon(painter = painterResource(when (type) {
            TipType.Reminder -> Res.drawable.tune
            TipType.Tip -> Res.drawable.history_android
            TipType.Helper -> Res.drawable.chef
            TipType.Trick -> Res.drawable.chef
        }), contentDescription = "", modifier = Modifier.align(Alignment.CenterVertically).padding(end = 4.dp).size(size * SettingsHolder.textScale.value))
        Text(text = text, modifier = Modifier.align(Alignment.CenterVertically))
    }
}