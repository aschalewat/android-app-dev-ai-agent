package com.example.sample.data.auth.local

import android.content.Context
import android.util.Base64
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.sample.core.security.KeystoreCipher
import com.example.sample.data.auth.StoredAuth
import com.example.sample.data.auth.TokenStore
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

private val Context.authStore by preferencesDataStore(name = "auth_secure")

/** Persists auth state encrypted with a Keystore-held AES-GCM key. Only ciphertext touches disk. */
@Singleton
internal class KeystoreTokenStore @Inject constructor(
    @ApplicationContext private val context: Context,
    private val cipher: KeystoreCipher,
) : TokenStore {

    @Serializable
    private data class Payload(val userId: String, val email: String, val accessToken: String, val refreshToken: String)

    override val auth: Flow<StoredAuth?> = context.authStore.data.catch { emit(emptyPreferences()) }.map { prefs ->
        prefs[KEY]?.let { encoded ->
            runCatching {
                val p = Json.decodeFromString<Payload>(cipher.decrypt(Base64.decode(encoded, Base64.NO_WRAP)).decodeToString())
                StoredAuth(p.userId, p.email, p.accessToken, p.refreshToken)
            }.getOrNull() // unreadable/invalid ciphertext (e.g. key invalidated) => treated as logged out
        }
    }

    override suspend fun save(auth: StoredAuth) {
        val json = Json.encodeToString(Payload.serializer(), Payload(auth.userId, auth.email, auth.accessToken, auth.refreshToken))
        val blob = Base64.encodeToString(cipher.encrypt(json.encodeToByteArray()), Base64.NO_WRAP)
        context.authStore.edit { it[KEY] = blob }
    }

    override suspend fun clear() {
        context.authStore.edit { it.remove(KEY) }
    }

    private companion object { val KEY = stringPreferencesKey("auth_blob") }
}
