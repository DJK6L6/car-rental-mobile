package com.driveway.mobile.rentalapp.data.network.dto

data class PickupLocation(
    val pickupLocationId: Int? = null,
    val street: String,
    val city: String,
    val postalCode: String,
    val province: String,
    val latitude: Double,
    val longitude: Double
)
