import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(title = "Baker's Menagerie", onCloseRequest = ::exitApplication) {
        MainView()
    }
}