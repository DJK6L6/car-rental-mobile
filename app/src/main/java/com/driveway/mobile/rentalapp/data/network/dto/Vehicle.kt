package com.driveway.mobile.rentalapp.data.network.dto

data class Vehicle(
    val vehicleId: Int? = null,
    val color: String,
    val engineType: String,
    val engineCapacity: Double,
    val maxSpeed: Int,
    val year: Int,
    val numberOfSeats: Int,
    val locked: Boolean,
    val pickupLocation: PickupLocation,
    val priceCategory: PriceCategory,
    val classDetail: ClassDetail
)
