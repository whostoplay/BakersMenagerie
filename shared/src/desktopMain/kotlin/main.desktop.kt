import androidx.compose.runtime.Composable


@Composable
fun MainView(
    onClose: () -> Unit
) {
    App(
        onClose = onClose
    )
}