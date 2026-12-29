```kotlin
@Composable
fun LoginScreen(viewModel: LoginViewModel = hiltViewModel(), modifier: Modifier = Modifier) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    LoginContent(state, viewModel::onEvent, modifier)
}

@Composable
internal fun LoginContent(state: LoginUiState, onEvent: (LoginEvent) -> Unit, modifier: Modifier = Modifier) {
    // Scaffold + state-specific content
}
```
