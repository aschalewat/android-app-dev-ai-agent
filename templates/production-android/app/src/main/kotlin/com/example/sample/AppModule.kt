package com.example.sample

import com.example.sample.core.network.NetworkConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides @Singleton
    fun networkConfig(): NetworkConfig = object : NetworkConfig {
        override val baseUrl: String = BuildConfig.API_BASE_URL
        override val debugLogging: Boolean = BuildConfig.DEBUG
    }
}
