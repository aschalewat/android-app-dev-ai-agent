package com.example.sample.data.auth

import com.example.sample.domain.model.AppError
import com.example.sample.domain.model.Outcome
import com.example.sample.domain.model.Session
import com.example.sample.domain.repository.AuthRepository
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

internal class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApi,
    private val store: TokenStore,
) : AuthRepository {

    override val session: Flow<Session?> = store.auth.map { it?.let { a -> Session(a.userId, a.email) } }

    override suspend fun login(email: String, password: String): Outcome<Session> = try {
        val response = api.login(LoginRequest(email, password))
        val body = response.body()
        if (response.isSuccessful && body != null) {
            store.save(StoredAuth(body.userId, email, body.accessToken, body.refreshToken))
            Outcome.Success(Session(body.userId, email))
        } else if (response.isSuccessful) {
            Outcome.Failure(AppError.Unknown("empty response body"))
        } else {
            Outcome.Failure(httpStatusToError(response.code()))
        }
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Outcome.Failure(e.toAppError())
    }

    override suspend fun logout() {
        // 1) Capture the token, 2) ALWAYS erase local credentials first (works offline, survives cancellation),
        // 3) best-effort server-side revoke with the captured token.
        val token = runCatching { store.auth.first()?.accessToken }.getOrNull()
        withContext(NonCancellable) { store.clear() }
        if (token == null) return
        try {
            api.logout("Bearer $token")
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            // ignored on purpose: the local session is already gone; a failed revoke is retried by token expiry server-side
        }
    }
}
