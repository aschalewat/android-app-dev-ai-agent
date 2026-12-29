```kotlin
fun provideOkHttp(auth: AuthInterceptor, authenticator: TokenAuthenticator) = OkHttpClient.Builder()
  .connectTimeout(15, TimeUnit.SECONDS).readTimeout(30, TimeUnit.SECONDS)
  .addInterceptor(auth).authenticator(authenticator).build()
```
