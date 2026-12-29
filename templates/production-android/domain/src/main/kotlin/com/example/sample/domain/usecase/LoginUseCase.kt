package com.example.sample.domain.usecase

import com.example.sample.domain.model.Outcome
import com.example.sample.domain.model.Session
import com.example.sample.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(private val repository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String): Outcome<Session> {
        CredentialValidator.validateEmail(email)?.let { return Outcome.Failure(it) }
        CredentialValidator.validatePassword(password)?.let { return Outcome.Failure(it) }
        return repository.login(email.trim(), password)
    }
}
