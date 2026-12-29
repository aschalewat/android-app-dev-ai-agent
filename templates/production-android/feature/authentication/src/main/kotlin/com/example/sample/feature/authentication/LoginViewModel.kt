package com.example.sample.feature.authentication

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sample.domain.model.AppError
import com.example.sample.domain.model.Outcome
import com.example.sample.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val login: LoginUseCase,
    private val savedState: SavedStateHandle,
) : ViewModel() {

    // Only the email survives process death. The password is deliberately never persisted.
    private val _uiState = MutableStateFlow(LoginUiState(email = savedState[KEY_EMAIL] ?: ""))
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    private val _effects = Channel<LoginEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.EmailChanged -> {
                savedState[KEY_EMAIL] = event.value
                _uiState.update { it.copy(email = event.value, emailError = null, formError = null) }
            }
            is LoginEvent.PasswordChanged ->
                _uiState.update { it.copy(password = event.value, passwordError = null, formError = null) }
            LoginEvent.TogglePasswordVisibility -> _uiState.update { it.copy(passwordVisible = !it.passwordVisible) }
            LoginEvent.Submit -> submit()
        }
    }

    private fun submit() {
        val current = _uiState.value
        if (current.isLoading) return // ignore double taps
        _uiState.update { it.copy(isLoading = true, formError = null, emailError = null, passwordError = null) }
        viewModelScope.launch {
            when (val result = login(current.email, current.password)) {
                is Outcome.Success -> {
                    _uiState.update { it.copy(isLoading = false, password = "") }
                    _effects.send(LoginEffect.LoggedIn)
                }
                is Outcome.Failure -> _uiState.update { it.withError(result.error) }
            }
        }
    }

    private fun LoginUiState.withError(error: AppError): LoginUiState = when {
        error is AppError.Validation && error.field == AppError.Field.EMAIL -> copy(isLoading = false, emailError = error)
        error is AppError.Validation -> copy(isLoading = false, passwordError = error)
        else -> copy(isLoading = false, formError = error)
    }

    private companion object { const val KEY_EMAIL = "email" }
}
