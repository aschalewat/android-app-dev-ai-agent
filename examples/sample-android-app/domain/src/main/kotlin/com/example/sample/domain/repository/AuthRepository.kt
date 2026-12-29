package com.example.sample.domain.repository

import com.example.sample.domain.model.Outcome
import com.example.sample.domain.model.Session
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    /** Emits the current session, or null when logged out. */
    val session: Flow<Session?>

    suspend fun login(email: String, password: String): Outcome<Session>

    /** Clears the session and all stored tokens. */
    suspend fun logout()
}
