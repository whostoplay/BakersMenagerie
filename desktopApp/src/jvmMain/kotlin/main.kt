import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPlacement
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {

    val windowState = rememberWindowState(placement = WindowPlacement.Fullscreen)
    val portrait = windowState.size.height > windowState.size.width
    val isLarge = windowState.size.width > 1800.dp
    
    Window(title = "Baker's Menagerie", onCloseRequest = ::exitApplication, state = windowState) {
        MainView(
            isLarge = isLarge,
            portrait = portrait,
        ){
            exitApplication()
        }
    }
}