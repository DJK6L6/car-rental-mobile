package com.driveway.mobile.rentalapp.data.network.interceptor

import com.driveway.mobile.rentalapp.data.preferences.UserPreferences
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class LanguageInterceptor(private val userPreferences: UserPreferences) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val language = runBlocking {
            userPreferences.languageFlow.first()
        }

        val newRequest = chain.request().newBuilder()
            .addHeader("Accept-Language", language)
            .build()

        return chain.proceed(newRequest)
    }
}
