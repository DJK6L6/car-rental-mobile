package com.driveway.mobile.rentalapp.data.network.dto

import java.util.Date

data class CreditCard(
    val cardId: Int? = null,
    val customer: Customer,
    val lastFourDigits: String,
    val cardType: String,
    val expiryDate: Date
)
