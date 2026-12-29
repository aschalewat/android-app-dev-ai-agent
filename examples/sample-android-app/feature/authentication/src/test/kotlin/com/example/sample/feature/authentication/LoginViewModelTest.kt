package com.example.sample.feature.authentication

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.example.sample.core.testing.MainDispatcherRule
import com.example.sample.domain.model.AppError
import com.example.sample.domain.model.Outcome
import com.example.sample.domain.model.Session
import com.example.sample.domain.repository.AuthRepository
import com.example.sample.domain.usecase.LoginUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test

class LoginViewModelTest {
    @get:Rule val mainRule = MainDispatcherRule()
    private val repo = mockk<AuthRepository>()
    private fun vm(saved: SavedStateHandle = SavedStateHandle()) = LoginViewModel(LoginUseCase(repo), saved)

    @Test fun submit_success_emitsLoggedInEffect_andClearsPassword() = runTest {
        coEvery { repo.login("a@b.co", "password1") } returns Outcome.Success(Session("u", "a@b.co"))
        val vm = vm()
        vm.onEvent(LoginEvent.EmailChanged("a@b.co")); vm.onEvent(LoginEvent.PasswordChanged("password1"))
        vm.effects.test {
            vm.onEvent(LoginEvent.Submit)
            assertEquals(LoginEffect.LoggedIn, awaitItem())
        }
        assertEquals("", vm.uiState.value.password)
        assertFalse(vm.uiState.value.isLoading)
    }

    @Test fun submit_invalidCredentials_showsFormError_andStopsLoading() = runTest {
        coEvery { repo.login(any(), any()) } returns Outcome.Failure(AppError.InvalidCredentials)
        val vm = vm()
        vm.onEvent(LoginEvent.EmailChanged("a@b.co")); vm.onEvent(LoginEvent.PasswordChanged("password1"))
        vm.onEvent(LoginEvent.Submit)
        assertEquals(AppError.InvalidCredentials, vm.uiState.value.formError)
        assertFalse(vm.uiState.value.isLoading)
    }

    @Test fun submit_emptyEmail_showsFieldError_withoutCallingRepository() = runTest {
        val vm = vm()
        vm.onEvent(LoginEvent.PasswordChanged("password1"))
        vm.onEvent(LoginEvent.Submit)
        assertNotNull(vm.uiState.value.emailError)
        coVerify(exactly = 0) { repo.login(any(), any()) }
    }

    @Test fun editingField_clearsErrors() = runTest {
        coEvery { repo.login(any(), any()) } returns Outcome.Failure(AppError.Network)
        val vm = vm()
        vm.onEvent(LoginEvent.EmailChanged("a@b.co")); vm.onEvent(LoginEvent.PasswordChanged("password1"))
        vm.onEvent(LoginEvent.Submit)
        assertEquals(AppError.Network, vm.uiState.value.formError)
        vm.onEvent(LoginEvent.PasswordChanged("password12"))
        assertNull(vm.uiState.value.formError)
    }

    @Test fun email_isRestoredFromSavedState_butPasswordIsNot() = runTest {
        val saved = SavedStateHandle(mapOf("email" to "restored@b.co"))
        val vm = vm(saved)
        assertEquals("restored@b.co", vm.uiState.value.email)
        assertEquals("", vm.uiState.value.password)
    }
}
