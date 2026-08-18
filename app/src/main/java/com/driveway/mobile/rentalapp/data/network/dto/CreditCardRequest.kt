package com.driveway.mobile.rentalapp.data.network.dto

data class CreditCardRequest(
    val customerId: Int,
    val cardType: String,
    val expiryDate: String,
    val cardNumber: String,
    val cvv: String
)
