package com.driveway.mobile.rentalapp.utils

import android.content.Context
import com.driveway.mobile.rentalapp.data.preferences.UserPreferences
import kotlinx.coroutines.runBlocking
import java.util.Locale

object LocaleUtils {
    private fun updateLocale(context: Context, languageCode: String): Context {
        val locale = Locale.forLanguageTag(languageCode)
        Locale.setDefault(locale)
        val config = context.resources.configuration
        config.setLocale(locale)
        return context.createConfigurationContext(config)
    }

    fun attachBaseContext(newBase: Context): Context {
        val userPreferences = UserPreferences(newBase)
        val languageCode = runBlocking {
            userPreferences.getLanguage() ?: "pl"
        }
        return updateLocale(newBase, languageCode)
    }
}
