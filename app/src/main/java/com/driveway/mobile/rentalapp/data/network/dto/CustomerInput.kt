package com.driveway.mobile.rentalapp.data.network.dto

data class CustomerInput(
    val firstName: String,
    val lastName: String,
    val email: String,
    val password: String,
    val phone: String,
    val dateOfBirth: String,
    val street: String,
    val city: String,
    val postalCode: String,
    val province: String,
    val drivingLicense: String
)
