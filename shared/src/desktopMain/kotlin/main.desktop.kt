import androidx.compose.runtime.Composable


@Composable
fun MainView(
    onClose: () -> Unit
) {
    App(
        sensorManager = null, isLarge = true, onClose = onClose)
}