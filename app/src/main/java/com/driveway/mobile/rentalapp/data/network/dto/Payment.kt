package com.driveway.mobile.rentalapp.data.network.dto

data class Payment(
    val paymentId: Int? = null,
    val paymentDate: String? = null,
    val paymentAmount: Double? = null,
    val creditCards: CreditCard
)
