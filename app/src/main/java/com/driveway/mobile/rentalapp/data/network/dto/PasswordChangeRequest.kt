package com.driveway.mobile.rentalapp.data.network.dto

data class PasswordChangeRequest(
    val currentPassword: String,
    val newPassword: String
)
