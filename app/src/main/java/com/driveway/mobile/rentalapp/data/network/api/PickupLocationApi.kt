package com.driveway.mobile.rentalapp.data.network.api

import com.driveway.mobile.rentalapp.data.network.dto.PickupLocation
import retrofit2.http.GET

interface PickupLocationApi {
    @GET("api/app/pickup_locations/")
    suspend fun getAllPickupLocations(): List<PickupLocation>
}
