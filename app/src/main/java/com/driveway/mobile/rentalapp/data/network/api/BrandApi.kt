package com.driveway.mobile.rentalapp.data.network.api

import com.driveway.mobile.rentalapp.data.network.dto.Brand
import retrofit2.http.GET

interface BrandApi {
    @GET("api/app/brands/")
    suspend fun getAllBrands(): List<Brand>
}
