package com.example.sample.domain.usecase

import com.example.sample.domain.model.AppError
import com.example.sample.domain.model.AppError.Field
import com.example.sample.domain.model.AppError.Reason
import com.example.sample.domain.model.Outcome
import com.example.sample.domain.model.Session
import com.example.sample.domain.repository.AuthRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class LoginUseCaseTest {
    private val repo = mockk<AuthRepository>(relaxed = true)
    private val useCase = LoginUseCase(repo)

    @Test
    fun invoke_validCredentials_delegatesWithTrimmedEmail() = runTest {
        val session = Session("u1", "a@b.co")
        coEvery { repo.login("a@b.co", "password1") } returns Outcome.Success(session)
        assertEquals(Outcome.Success(session), useCase("  a@b.co ", "password1"))
    }

    @Test
    fun invoke_blankEmail_failsValidationWithoutCallingRepository() = runTest {
        assertEquals(Outcome.Failure(AppError.Validation(Field.EMAIL, Reason.EMPTY)), useCase("  ", "password1"))
        coVerify(exactly = 0) { repo.login(any(), any()) }
    }

    @Test
    fun invoke_malformedEmail_failsValidation() = runTest {
        assertEquals(Outcome.Failure(AppError.Validation(Field.EMAIL, Reason.INVALID_FORMAT)), useCase("not-an-email", "password1"))
    }

    @Test
    fun invoke_shortPassword_failsValidation() = runTest {
        assertEquals(Outcome.Failure(AppError.Validation(Field.PASSWORD, Reason.TOO_SHORT)), useCase("a@b.co", "short"))
    }

    @Test
    fun invoke_emptyPassword_failsValidation() = runTest {
        assertEquals(Outcome.Failure(AppError.Validation(Field.PASSWORD, Reason.EMPTY)), useCase("a@b.co", ""))
    }

    @Test
    fun invoke_repositoryReportsInvalidCredentials_propagatesError() = runTest {
        coEvery { repo.login(any(), any()) } returns Outcome.Failure(AppError.InvalidCredentials)
        assertEquals(Outcome.Failure(AppError.InvalidCredentials), useCase("a@b.co", "password1"))
    }

    @Test
    fun invoke_repositoryReportsNetworkError_propagatesError() = runTest {
        coEvery { repo.login(any(), any()) } returns Outcome.Failure(AppError.Network)
        assertEquals(Outcome.Failure(AppError.Network), useCase("a@b.co", "password1"))
    }
}
