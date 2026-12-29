package com.example.sample.domain.usecase

import com.example.sample.domain.model.AppError
import com.example.sample.domain.model.AppError.Field
import com.example.sample.domain.model.AppError.Reason

/** Client-side validation for UX only; the server remains authoritative. */
object CredentialValidator {
    const val MIN_PASSWORD_LENGTH = 8
    private val emailRegex = Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]{2,}$") // deliberately permissive: the server is authoritative

    fun validateEmail(email: String): AppError.Validation? = when {
        email.isBlank() -> AppError.Validation(Field.EMAIL, Reason.EMPTY)
        email.trim().length > MAX_EMAIL_LENGTH || !emailRegex.matches(email.trim()) ->
            AppError.Validation(Field.EMAIL, Reason.INVALID_FORMAT)
        else -> null
    }

    fun validatePassword(password: String): AppError.Validation? = when {
        password.isEmpty() -> AppError.Validation(Field.PASSWORD, Reason.EMPTY)
        password.length < MIN_PASSWORD_LENGTH -> AppError.Validation(Field.PASSWORD, Reason.TOO_SHORT)
        else -> null
    }

    private const val MAX_EMAIL_LENGTH = 254
}
