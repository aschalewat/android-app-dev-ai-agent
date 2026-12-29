package com.example.sample.core.network

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.Multibinds
import okhttp3.Interceptor

/** Declares the (possibly empty) interceptor set so feature modules can contribute with @IntoSet. */
@Module
@InstallIn(SingletonComponent::class)
abstract class InterceptorSetModule {
    @Multibinds abstract fun interceptors(): Set<Interceptor>
}
