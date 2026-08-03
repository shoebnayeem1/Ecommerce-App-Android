package com.sho.ecommerce.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_session")

@Singleton
class SessionManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val dataStore = context.dataStore

    companion object {
        private val USER_TOKEN = stringPreferencesKey("user_token")
        private val PROFILE_IMAGE_URI = stringPreferencesKey("profile_image_uri")
    }

    suspend fun saveToken(token: String) {
        dataStore.edit { preferences ->
            preferences[USER_TOKEN] = token
        }
    }

    suspend fun saveProfileImage(uri: String) {
        dataStore.edit { preferences ->
            preferences[PROFILE_IMAGE_URI] = uri
        }
    }

    val getToken: Flow<String?> = dataStore.data.map { preferences ->
        preferences[USER_TOKEN]
    }

    val getProfileImage: Flow<String?> = dataStore.data.map { preferences ->
        preferences[PROFILE_IMAGE_URI]
    }

    suspend fun clearSession() {
        dataStore.edit { preferences ->
            preferences.remove(USER_TOKEN)
            preferences.remove(PROFILE_IMAGE_URI)
        }
    }
}
