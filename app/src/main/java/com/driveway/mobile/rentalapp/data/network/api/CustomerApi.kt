package com.driveway.mobile.rentalapp.data.network.api

import com.driveway.mobile.rentalapp.data.network.dto.Customer
import com.driveway.mobile.rentalapp.data.network.dto.PasswordChangeRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface CustomerApi {
    @GET("api/app/customers/{id}")
    suspend fun getCustomerById(@Path("id") id: Int): Customer

    @POST("api/app/customers/")
    suspend fun addCustomer(@Body customer: Customer): Customer

    @PATCH("api/app/customers/{id}/change-password")
    suspend fun changePassword(
        @Path("id") customerId: Int,
        @Body passwordChangeRequest: PasswordChangeRequest
    ): Response<Void>
}
