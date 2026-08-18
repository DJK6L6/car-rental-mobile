package com.driveway.mobile.rentalapp.data.repository

import com.driveway.mobile.rentalapp.data.network.dto.Vehicle

interface VehiclesProvider {
    val vehiclesList: List<Vehicle>
}
