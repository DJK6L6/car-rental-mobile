package com.driveway.mobile.rentalapp.data.network.interceptor

import android.util.Log
import com.driveway.mobile.rentalapp.data.network.api.AuthApi
import com.driveway.mobile.rentalapp.data.preferences.UserPreferences
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(
    private val userPreferences: UserPreferences,
    private val refreshApi: AuthApi
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        var request = chain.request()

        val token = runBlocking { userPreferences.getJwtToken() }

        token?.takeIf { it.isNotEmpty() }?.let { authToken ->
            request = request.newBuilder()
                .addHeader("Authorization", "Bearer $authToken")
                .build()
        }

        val response = chain.proceed(request)

        if (response.code == 401) {
            response.close()

            val refreshToken = runBlocking { userPreferences.getRefreshToken() }

            refreshToken?.takeIf { it.isNotEmpty() }?.let { rToken ->
                val refreshResponse = runBlocking {
                    try {
                        refreshApi.refreshToken(mapOf("refreshToken" to rToken))
                    } catch (e: Exception) {
                        Log.e("AuthInterceptor", "Token refresh failed: ${e.localizedMessage}", e)
                        null
                    }
                }

                refreshResponse?.let { response ->
                    if (response.isSuccessful) {
                        val newTokens = response.body()
                        val newAccessToken = newTokens?.get("accessToken")
                        val newRefreshToken = newTokens?.get("refreshToken")

                        newAccessToken?.takeIf { it.isNotEmpty() }?.let { accessToken ->
                            newRefreshToken?.takeIf { it.isNotEmpty() }?.let { refreshToken ->
                                runBlocking {
                                    userPreferences.saveJwtToken(accessToken)
                                    userPreferences.saveRefreshToken(refreshToken)
                                }

                                val newRequest = request.newBuilder()
                                    .removeHeader("Authorization")
                                    .addHeader("Authorization", "Bearer $accessToken")
                                    .build()

                                return chain.proceed(newRequest)
                            }
                        }
                    } else {
                        runBlocking { userPreferences.logout() }
                    }
                }
            }
        }

        return response
    }
}
