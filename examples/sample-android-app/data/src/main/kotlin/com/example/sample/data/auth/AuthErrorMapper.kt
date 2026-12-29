package com.example.sample.data.auth

import com.example.sample.domain.model.AppError
import java.io.IOException
import java.net.SocketTimeoutException
import kotlinx.serialization.SerializationException

internal fun httpStatusToError(code: Int): AppError = when (code) {
    400, 401 -> AppError.InvalidCredentials // identical for unknown user and wrong password: no user enumeration
    423 -> AppError.AccountLocked
    else -> AppError.Server(code)
}

internal fun Throwable.toAppError(): AppError = when (this) {
    is SocketTimeoutException -> AppError.Timeout
    is IOException -> AppError.Network
    is SerializationException -> AppError.Unknown("malformed server response")
    else -> AppError.Unknown(this::class.simpleName)
}
