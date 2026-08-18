package com.driveway.mobile.rentalapp.data.network.api

import com.driveway.mobile.rentalapp.data.network.dto.Vehicle
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path

interface VehicleApi {
    @GET("api/app/vehicles/")
    suspend fun getAllVehicles(
        @Header("Accept-Language") language: String? = null
    ): List<Vehicle>

    @GET("api/app/vehicles/{vehicleId}")
    suspend fun getVehicleById(
        @Path("vehicleId") vehicleId: Int,
        @Header("Accept-Language") language: String? = null
    ): Vehicle
}
