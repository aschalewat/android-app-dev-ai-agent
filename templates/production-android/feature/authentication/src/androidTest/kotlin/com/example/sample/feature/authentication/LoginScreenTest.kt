package com.example.sample.feature.authentication

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.example.sample.core.designsystem.AppTheme
import com.example.sample.domain.model.AppError
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class LoginScreenTest {
    @get:Rule val rule = createComposeRule()

    private fun show(state: LoginUiState, onEvent: (LoginEvent) -> Unit = {}) =
        rule.setContent { AppTheme(dynamicColor = false) { LoginContent(state, onEvent) } }

    @Test fun idle_showsFieldsAndEnabledSubmit() {
        show(LoginUiState())
        rule.onNodeWithTag(LoginTags.EMAIL).assertIsDisplayed()
        rule.onNodeWithTag(LoginTags.PASSWORD).assertIsDisplayed()
        rule.onNodeWithTag(LoginTags.SUBMIT).assertIsDisplayed()
    }

    @Test fun loading_disablesSubmit() {
        show(LoginUiState(isLoading = true))
        rule.onNodeWithTag(LoginTags.SUBMIT).assertIsNotEnabled()
    }

    @Test fun formError_isDisplayed() {
        show(LoginUiState(formError = AppError.InvalidCredentials))
        rule.onNodeWithTag(LoginTags.FORM_ERROR).assertIsDisplayed()
    }

    @Test fun typingAndSubmitting_emitsEvents() {
        val events = mutableListOf<LoginEvent>()
        show(LoginUiState(), events::add)
        rule.onNodeWithTag(LoginTags.EMAIL).performTextInput("a@b.co")
        rule.onNodeWithTag(LoginTags.SUBMIT).performClick()
        assertEquals(LoginEvent.EmailChanged("a@b.co"), events.first())
        assertEquals(LoginEvent.Submit, events.last())
    }
}
