package com.example.sample.feature.authentication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.contentType
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.sample.core.designsystem.Spacing
import com.example.sample.domain.model.AppError
import com.example.sample.domain.model.AppError.Field
import com.example.sample.domain.model.AppError.Reason

object LoginTags {
    const val EMAIL = "login_email"
    const val PASSWORD = "login_password"
    const val SUBMIT = "login_submit"
    const val FORM_ERROR = "login_form_error"
}

@Composable
fun LoginScreen(onLoggedIn: () -> Unit, modifier: Modifier = Modifier, viewModel: LoginViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(viewModel) {
        viewModel.effects.collect { if (it is LoginEffect.LoggedIn) onLoggedIn() }
    }
    LoginContent(state = state, onEvent = viewModel::onEvent, modifier = modifier)
}

@Composable
internal fun LoginContent(state: LoginUiState, onEvent: (LoginEvent) -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(Spacing.lg),
        verticalArrangement = Arrangement.spacedBy(Spacing.md),
    ) {
        Text(stringResource(R.string.auth_title), style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(
            value = state.email,
            onValueChange = { onEvent(LoginEvent.EmailChanged(it)) },
            label = { Text(stringResource(R.string.auth_email)) },
            isError = state.emailError != null,
            supportingText = state.emailError?.let { { Text(stringResource(it.messageRes())) } },
            singleLine = true,
            enabled = !state.isLoading,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
            modifier = Modifier.fillMaxWidth().testTag(LoginTags.EMAIL).semantics { contentType = ContentType.EmailAddress },
        )
        OutlinedTextField(
            value = state.password,
            onValueChange = { onEvent(LoginEvent.PasswordChanged(it)) },
            label = { Text(stringResource(R.string.auth_password)) },
            isError = state.passwordError != null,
            supportingText = state.passwordError?.let { { Text(stringResource(it.messageRes())) } },
            singleLine = true,
            enabled = !state.isLoading,
            visualTransformation = if (state.passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { onEvent(LoginEvent.Submit) }),
            trailingIcon = {
                TextButton(onClick = { onEvent(LoginEvent.TogglePasswordVisibility) }) {
                    Text(stringResource(if (state.passwordVisible) R.string.auth_hide_password else R.string.auth_show_password))
                }
            },
            modifier = Modifier.fillMaxWidth().testTag(LoginTags.PASSWORD).semantics { contentType = ContentType.Password },
        )
        state.formError?.let {
            Text(
                stringResource(it.messageRes()),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.testTag(LoginTags.FORM_ERROR),
            )
        }
        Button(
            onClick = { onEvent(LoginEvent.Submit) },
            enabled = state.canSubmit,
            modifier = Modifier.fillMaxWidth().testTag(LoginTags.SUBMIT),
        ) {
            if (state.isLoading) {
                val desc = stringResource(R.string.auth_loading)
                CircularProgressIndicator(Modifier.semantics { contentDescription = desc })
            } else {
                Text(stringResource(R.string.auth_submit))
            }
        }
    }
}

internal fun AppError.messageRes(): Int = when (this) {
    is AppError.Validation -> when (field to reason) {
        Field.EMAIL to Reason.EMPTY -> R.string.auth_error_email_empty
        Field.EMAIL to Reason.INVALID_FORMAT -> R.string.auth_error_email_invalid
        Field.PASSWORD to Reason.EMPTY -> R.string.auth_error_password_empty
        else -> R.string.auth_error_password_short
    }
    AppError.InvalidCredentials -> R.string.auth_error_credentials
    AppError.AccountLocked -> R.string.auth_error_locked
    AppError.Network -> R.string.auth_error_network
    AppError.Timeout -> R.string.auth_error_timeout
    is AppError.Server -> R.string.auth_error_server
    is AppError.Unknown -> R.string.auth_error_unknown
}
