package com.driveway.mobile.rentalapp.data.network.api

import com.driveway.mobile.rentalapp.data.network.dto.LoginRequest
import com.driveway.mobile.rentalapp.data.network.dto.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("api/app/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @POST("api/app/auth/refresh-token")
    suspend fun refreshToken(@Body request: Map<String, String>): Response<Map<String, String>>
}
