package com.driveway.mobile.rentalapp.data.network.api

import com.driveway.mobile.rentalapp.data.location.UserLocation
import com.driveway.mobile.rentalapp.data.network.dto.PreReservationRequest
import com.driveway.mobile.rentalapp.data.network.dto.Transaction
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface TransactionsApi {
    @GET("api/app/transactions/")
    suspend fun getAllTransactions(): List<Transaction>

    @GET("api/app/transactions/customer/{customerId}")
    suspend fun getTransactionsByCustomerId(@Path("customerId") customerId: Int?): List<Transaction>

    @POST("api/app/transactions/prereservation/{cardId}")
    suspend fun addPreReservation(
        @Path("cardId") cardId: Int?,
        @Body preReservationRequest: PreReservationRequest
    ): Response<Int>

    @PATCH("api/app/transactions/{transactionId}/confirm")
    suspend fun confirmReservation(
        @Path("transactionId") transactionId: Int,
        @Body userLocation: UserLocation
    ): Response<Transaction>

    @PATCH("api/app/transactions/{transactionId}/complete")
    suspend fun completeTransaction(
        @Path("transactionId") transactionId: Int,
        @Body userLocation: UserLocation
    ): Response<Transaction>
}
