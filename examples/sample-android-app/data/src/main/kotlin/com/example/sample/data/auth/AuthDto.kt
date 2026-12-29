package com.example.sample.data.auth

import kotlinx.serialization.Serializable

@Serializable
internal data class LoginRequest(val email: String, val password: String) {
    // Never include the password in logs/toString.
    override fun toString(): String = "LoginRequest(email=$email, password=***)"
}

@Serializable
internal data class LoginResponse(val userId: String, val accessToken: String, val refreshToken: String) {
    override fun toString(): String = "LoginResponse(userId=$userId, tokens=***)"
}
