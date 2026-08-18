package com.driveway.mobile.rentalapp.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.util.Locale

class UserPreferences(private val context: Context) {
    companion object {
        private val Context.dataStore by preferencesDataStore(name = "user_prefs")

        val LOGGED_IN_EMAIL = stringPreferencesKey("logged_in_email")
        val THEME_PREF = stringPreferencesKey("theme_pref")
        val LANGUAGE_PREF = stringPreferencesKey("language_pref")
        val CUSTOMER_ID = intPreferencesKey("customer_id")
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val JWT_TOKEN = stringPreferencesKey("jwt_token")
        val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
    }

    val loggedInEmailFlow: Flow<String?> = context.dataStore.data
        .map { prefs -> prefs[LOGGED_IN_EMAIL] }

    val themeFlow: Flow<String> = context.dataStore.data
        .map { prefs -> prefs[THEME_PREF] ?: "system" }

    val languageFlow: Flow<String> = context.dataStore.data
        .map { prefs -> prefs[LANGUAGE_PREF] ?: Locale.getDefault().language }

    val customerIdFlow: Flow<Int?> = context.dataStore.data
        .map { prefs -> prefs[CUSTOMER_ID] }

    suspend fun login(email: String, customerId: Int) {
        context.dataStore.edit { prefs ->
            prefs[LOGGED_IN_EMAIL] = email
            prefs[CUSTOMER_ID] = customerId
            prefs[IS_LOGGED_IN] = true
        }
    }

    suspend fun logout() {
        context.dataStore.edit { prefs ->
            prefs.remove(LOGGED_IN_EMAIL)
            prefs.remove(CUSTOMER_ID)
            prefs.remove(JWT_TOKEN)
            prefs.remove(REFRESH_TOKEN)
            prefs[IS_LOGGED_IN] = false
        }
    }

    suspend fun getCustomerId(): Int? {
        val prefs = context.dataStore.data.first()
        return prefs[CUSTOMER_ID]
    }

    suspend fun saveTheme(theme: String) {
        context.dataStore.edit { prefs -> prefs[THEME_PREF] = theme }
    }

    suspend fun saveLanguage(languageCode: String) {
        context.dataStore.edit { prefs -> prefs[LANGUAGE_PREF] = languageCode }
    }

    suspend fun saveJwtToken(token: String) {
        context.dataStore.edit { prefs -> prefs[JWT_TOKEN] = token }
    }

    suspend fun getJwtToken(): String? {
        val prefs = context.dataStore.data.first()
        return prefs[JWT_TOKEN]
    }

    suspend fun saveRefreshToken(token: String) {
        context.dataStore.edit { prefs -> prefs[REFRESH_TOKEN] = token }
    }

    suspend fun getRefreshToken(): String? {
        val prefs = context.dataStore.data.first()
        return prefs[REFRESH_TOKEN]
    }

    suspend fun getLanguage(): String? {
        val prefs = context.dataStore.data.first()
        return prefs[LANGUAGE_PREF]
    }
}
