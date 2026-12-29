package com.example.sample.feature.authentication

import androidx.compose.runtime.Immutable
import com.example.sample.domain.model.AppError

@Immutable
data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val passwordVisible: Boolean = false,
    val emailError: AppError.Validation? = null,
    val passwordError: AppError.Validation? = null,
    /** Non-field error (credentials, network, server...). Cleared when the user edits any field. */
    val formError: AppError? = null,
) {
    val canSubmit: Boolean get() = !isLoading

    override fun toString(): String = "LoginUiState(email=$email, password=***, isLoading=$isLoading)"
}

sealed interface LoginEvent {
    data class EmailChanged(val value: String) : LoginEvent
    data class PasswordChanged(val value: String) : LoginEvent {
        override fun toString(): String = "PasswordChanged(***)"
    }
    data object TogglePasswordVisibility : LoginEvent
    data object Submit : LoginEvent
}

/** One-off effects (consumed once). */
sealed interface LoginEffect {
    data object LoggedIn : LoginEffect
}
