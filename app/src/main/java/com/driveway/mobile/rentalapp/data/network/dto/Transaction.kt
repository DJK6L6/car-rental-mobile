package com.driveway.mobile.rentalapp.data.network.dto

import java.util.Date

data class Transaction(
    val transactionId: Int? = null,
    val vehicle: Vehicle,
    val customer: Customer,
    val pickupDate: Date,
    val returnDate: Date?,
    val status: String,
    val actualPrice: Double,
    val payments: List<Payment>,
    val reservationExpiresAt: Date?
)
