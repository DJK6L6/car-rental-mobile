package com.driveway.mobile.rentalapp.data.network.dto

data class Customer(
    val customerId: Int? = null,
    val firstName: String,
    val lastName: String,
    val phone: String,
    val email: String,
    val password: String,
    val drivingLicense: String,
    val dateOfBirth: String,
    val street: String,
    val city: String,
    val postalCode: String,
    val province: String
)
