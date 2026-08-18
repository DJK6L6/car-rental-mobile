package com.driveway.mobile.rentalapp.data.network.dto

data class LoginResponse(
    val accessToken: String,
    val refreshToken: String,
    val customerId: Int?
)
