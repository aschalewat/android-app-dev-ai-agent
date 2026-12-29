```kotlin
@HiltViewModel
class LoginViewModel @Inject constructor(private val login: LoginUseCase) : ViewModel() {
    private val _state = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _state.asStateFlow()
    fun onEvent(e: LoginEvent) { when (e) { is LoginEvent.Submit -> submit() ; else -> Unit } }
}
```
