package com.example.sample.data.auth

import com.example.sample.domain.model.AppError
import com.example.sample.domain.model.Outcome
import com.example.sample.domain.model.Session
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okhttp3.mockwebserver.SocketPolicy
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit

class AuthRepositoryImplTest {
    private class FakeTokenStore : TokenStore {
        val state = MutableStateFlow<StoredAuth?>(null)
        override val auth = state
        override suspend fun save(auth: StoredAuth) { state.value = auth }
        override suspend fun clear() { state.value = null }
    }

    private lateinit var server: MockWebServer
    private lateinit var store: FakeTokenStore
    private lateinit var repo: AuthRepositoryImpl

    @Before fun setUp() {
        server = MockWebServer().also { it.start() }
        store = FakeTokenStore()
        val client = OkHttpClient.Builder().readTimeout(300, TimeUnit.MILLISECONDS).connectTimeout(1, TimeUnit.SECONDS).build()
        val json = Json { ignoreUnknownKeys = true }
        val api = Retrofit.Builder().baseUrl(server.url("/")).client(client)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build().create(AuthApi::class.java)
        repo = AuthRepositoryImpl(api, store)
    }

    @After fun tearDown() { server.shutdown() }

    private fun ok() = MockResponse().setResponseCode(200).setBody("""{"userId":"u1","accessToken":"a","refreshToken":"r","extra":1}""")

    @Test fun login_success_savesTokensAndReturnsSession() = runTest {
        server.enqueue(ok())
        assertEquals(Outcome.Success(Session("u1", "a@b.co")), repo.login("a@b.co", "password1"))
        assertEquals("a", store.state.value?.accessToken)
        assertEquals(Session("u1", "a@b.co"), repo.session.first())
        val req = server.takeRequest()
        assertEquals("/v1/auth/login", req.path)
        assertTrue(req.body.readUtf8().contains("a@b.co"))
    }

    @Test fun login_401_mapsToInvalidCredentials_andStoresNothing() = runTest {
        server.enqueue(MockResponse().setResponseCode(401).setBody("""{"error":"x"}"""))
        assertEquals(Outcome.Failure(AppError.InvalidCredentials), repo.login("a@b.co", "password1"))
        assertNull(store.state.value)
    }

    @Test fun login_423_mapsToAccountLocked() = runTest {
        server.enqueue(MockResponse().setResponseCode(423))
        assertEquals(Outcome.Failure(AppError.AccountLocked), repo.login("a@b.co", "password1"))
    }

    @Test fun login_500_mapsToServerError() = runTest {
        server.enqueue(MockResponse().setResponseCode(503))
        assertEquals(Outcome.Failure(AppError.Server(503)), repo.login("a@b.co", "password1"))
    }

    @Test fun login_malformedJson_mapsToUnknown_andStoresNothing() = runTest {
        server.enqueue(MockResponse().setResponseCode(200).setBody("{not json"))
        val result = repo.login("a@b.co", "password1")
        assertTrue(result is Outcome.Failure && result.error is AppError.Unknown)
        assertNull(store.state.value)
    }

    @Test fun login_missingFieldsInJson_mapsToUnknown() = runTest {
        server.enqueue(MockResponse().setResponseCode(200).setBody("""{"userId":"u1"}"""))
        val result = repo.login("a@b.co", "password1")
        assertTrue(result is Outcome.Failure && result.error is AppError.Unknown)
    }

    @Test fun login_readTimeout_mapsToTimeout() = runTest {
        server.enqueue(MockResponse().setSocketPolicy(SocketPolicy.NO_RESPONSE))
        assertEquals(Outcome.Failure(AppError.Timeout), repo.login("a@b.co", "password1"))
    }

    @Test fun login_connectionDropped_mapsToNetwork() = runTest {
        server.enqueue(MockResponse().setSocketPolicy(SocketPolicy.DISCONNECT_AT_START))
        val result = repo.login("a@b.co", "password1")
        assertTrue(result is Outcome.Failure && (result.error == AppError.Network || result.error == AppError.Timeout))
    }

    @Test fun logout_clearsStoreEvenWhenServerFails() = runTest {
        store.save(StoredAuth("u1", "a@b.co", "a", "r"))
        server.enqueue(MockResponse().setResponseCode(500))
        repo.logout()
        assertNull(store.state.value)
        assertNull(repo.session.first())
    }

    @Test fun logout_sendsBearerToken_andClearsLocalFirst() = runTest {
        store.save(StoredAuth("u1", "a@b.co", "ACCESS", "r"))
        server.enqueue(MockResponse().setResponseCode(204))
        repo.logout()
        assertEquals("Bearer ACCESS", server.takeRequest().getHeader("Authorization"))
        assertNull(store.state.value)
    }

    @Test fun logout_withoutStoredSession_makesNoRequest() = runTest {
        repo.logout()
        assertEquals(0, server.requestCount)
    }

    @Test fun logout_clearsStoreWhenOffline() = runTest {
        store.save(StoredAuth("u1", "a@b.co", "a", "r"))
        server.shutdown()
        repo.logout()
        assertNull(store.state.value)
    }

    @Test fun storedAuth_toString_doesNotLeakTokens() {
        val s = StoredAuth("u1", "a@b.co", "SECRET-ACCESS", "SECRET-REFRESH").toString()
        assertFalse(s.contains("SECRET"))
    }

    @Test fun loginRequest_toString_doesNotLeakPassword() {
        assertFalse(LoginRequest("a@b.co", "hunter2hunter2").toString().contains("hunter2"))
    }
}
