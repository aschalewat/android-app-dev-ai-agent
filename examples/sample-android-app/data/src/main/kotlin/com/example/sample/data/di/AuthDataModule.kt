package com.example.sample.data.di

import com.example.sample.data.auth.AuthApi
import com.example.sample.data.auth.AuthRepositoryImpl
import com.example.sample.data.auth.TokenStore
import com.example.sample.data.auth.local.KeystoreTokenStore
import com.example.sample.domain.repository.AuthRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
internal abstract class AuthBindingsModule {
    @Binds @Singleton abstract fun authRepository(impl: AuthRepositoryImpl): AuthRepository
    @Binds @Singleton abstract fun tokenStore(impl: KeystoreTokenStore): TokenStore
}

@Module
@InstallIn(SingletonComponent::class)
internal object AuthApiModule {
    @Provides @Singleton fun authApi(retrofit: Retrofit): AuthApi = retrofit.create(AuthApi::class.java)
}
