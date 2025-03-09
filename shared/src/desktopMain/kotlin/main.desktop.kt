import androidx.compose.runtime.Composable


@Composable
fun MainView(
    isLarge : Boolean,
    portrait : Boolean,
    onClose: () -> Unit
) {
    App(
        sensorManager = null,
        isLarge = isLarge,
        isPortrait =  portrait,
        needsBackButton = true,
        onClose = onClose
    )
}