package com.driveway.mobile.rentalapp.data.network.api

import com.driveway.mobile.rentalapp.data.network.dto.CreditCard
import com.driveway.mobile.rentalapp.data.network.dto.CreditCardRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface CreditCardApi {
    @GET("api/app/credit_cards/customer/{customerId}")
    suspend fun getCreditCardsByCustomerId(@Path("customerId") customerId: Int): List<CreditCard>

    @POST("api/app/credit_cards/")
    suspend fun addCreditCard(@Body creditCardRequest: CreditCardRequest): CreditCardRequest
}
