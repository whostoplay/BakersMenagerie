import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document
import kotlinx.browser.localStorage

@OptIn(ExperimentalComposeUiApi::class)
fun main() {

    ComposeViewport(document.body!!) {
        val large = with(LocalDensity.current) {
            LocalWindowInfo.current.containerSize.width.toDp() > 1800.dp
        }

        val portrait = LocalWindowInfo.current.containerSize.width > LocalWindowInfo.current.containerSize.height


        App(
            sensorManager = null,
            isLarge = large,
            needsBackButton = true,
            isWebApp = true,
            isPortrait = portrait
        )
    }
}