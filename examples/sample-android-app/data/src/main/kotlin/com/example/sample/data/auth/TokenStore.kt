package com.example.sample.data.auth

import kotlinx.coroutines.flow.Flow

/** Persisted authentication state. Implementations MUST encrypt at rest (see core:security KeystoreTokenStore). */
data class StoredAuth(
    val userId: String,
    val email: String,
    val accessToken: String,
    val refreshToken: String,
) {
    override fun toString(): String = "StoredAuth(userId=$userId, email=$email, tokens=***)"
}

interface TokenStore {
    val auth: Flow<StoredAuth?>
    suspend fun save(auth: StoredAuth)
    suspend fun clear()
}
