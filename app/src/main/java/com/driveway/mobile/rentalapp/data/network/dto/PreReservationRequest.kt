package com.driveway.mobile.rentalapp.data.network.dto

data class PreReservationRequest(
    val vehicle: VehicleRef,
    val customer: CustomerRef
)
