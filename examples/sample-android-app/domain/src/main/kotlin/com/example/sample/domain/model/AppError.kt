package com.example.sample.domain.model

/** Expected failures crossing layer boundaries. Library exceptions never leak past the data layer. */
sealed interface AppError {
    data object InvalidCredentials : AppError
    data object AccountLocked : AppError
    data object Network : AppError
    data object Timeout : AppError
    data class Server(val code: Int) : AppError
    data class Validation(val field: Field, val reason: Reason) : AppError
    data class Unknown(val message: String? = null) : AppError

    enum class Field { EMAIL, PASSWORD }
    enum class Reason { EMPTY, INVALID_FORMAT, TOO_SHORT }
}

/** Explicit success/failure result; avoids exceptions for expected failures. */
sealed interface Outcome<out T> {
    data class Success<T>(val value: T) : Outcome<T>
    data class Failure(val error: AppError) : Outcome<Nothing>
}

inline fun <T, R> Outcome<T>.map(transform: (T) -> R): Outcome<R> = when (this) {
    is Outcome.Success -> Outcome.Success(transform(value))
    is Outcome.Failure -> this
}
