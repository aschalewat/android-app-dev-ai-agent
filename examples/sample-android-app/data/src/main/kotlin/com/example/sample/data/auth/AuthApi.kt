package com.example.sample.data.auth

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

internal interface AuthApi {
    @POST("v1/auth/login")
    suspend fun login(@Body body: LoginRequest): Response<LoginResponse>

    @POST("v1/auth/logout")
    suspend fun logout(@Header("Authorization") bearer: String): Response<Unit>
}
