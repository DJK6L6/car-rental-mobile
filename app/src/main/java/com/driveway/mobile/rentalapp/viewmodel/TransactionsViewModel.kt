package com.driveway.mobile.rentalapp.viewmodel

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.core.net.toUri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.driveway.mobile.rentalapp.data.location.UserLocation
import com.driveway.mobile.rentalapp.data.network.RetrofitInstance
import com.driveway.mobile.rentalapp.data.network.dto.CreditCard
import com.driveway.mobile.rentalapp.data.network.dto.CustomerRef
import com.driveway.mobile.rentalapp.data.network.dto.PreReservationRequest
import com.driveway.mobile.rentalapp.data.network.dto.Transaction
import com.driveway.mobile.rentalapp.data.network.dto.Vehicle
import com.driveway.mobile.rentalapp.data.network.dto.VehicleRef
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.ZoneId

class TransactionsViewModel : ViewModel() {

    private val transactions = mutableStateListOf<Transaction>()
    private val errorMessage = mutableStateOf("")

    private val _transactionId = MutableStateFlow<Int?>(null)
    val transactionId: StateFlow<Int?> = _transactionId.asStateFlow()

    private val _currentTransaction = MutableStateFlow<Transaction?>(null)
    val confirmedTransaction: StateFlow<Transaction?> = _currentTransaction.asStateFlow()

    private val _vehicleState = MutableStateFlow<Vehicle?>(null)
    val vehicleState: StateFlow<Vehicle?> = _vehicleState.asStateFlow()

    private val _cards = MutableStateFlow<List<CreditCard>>(emptyList())
    val cards: StateFlow<List<CreditCard>> = _cards.asStateFlow()

    private val _endRentalResult = MutableSharedFlow<Result<Unit>>()
    val endRentalResult = _endRentalResult.asSharedFlow()

    private val _event = MutableSharedFlow<VehicleEvent>()
    val event = _event.asSharedFlow()

    private val _now = MutableStateFlow(System.currentTimeMillis())
    private val now: StateFlow<Long> = _now.asStateFlow()

    init {
        fetchTransactions()
        startNowTicker()
    }

    private fun fetchTransactions() {
        viewModelScope.launch {
            try {
                val result = RetrofitInstance.transactionsApi.getAllTransactions()
                transactions.clear()
                transactions.addAll(result)
            } catch (e: Exception) {
                errorMessage.value = "Fetch failed: ${e.localizedMessage}"
            }
        }
    }

    fun loadLatestTransaction(customerId: Int?) {
        viewModelScope.launch {
            val transaction = getLatestTransactionForCustomer(customerId)
            transaction?.let {
                _transactionId.value = it.transactionId
                _currentTransaction.value = it
            }
        }
    }

    private suspend fun getLatestTransactionForCustomer(customerId: Int?): Transaction? {
        return try {
            val transactions =
                RetrofitInstance.transactionsApi.getTransactionsByCustomerId(customerId)

            transactions
                .sortedByDescending { it.transactionId }
                .firstOrNull { it.status == "CONFIRMED" || it.status == "PENDING" }
        } catch (_: Exception) {
            Log.i("TransactionsViewModel", "No valid transaction found.")
            null
        }
    }

    fun loadVehicleById(vehicleId: Int) {
        viewModelScope.launch {
            try {
                val vehicle = RetrofitInstance.vehicleApi.getVehicleById(vehicleId)
                _vehicleState.value = vehicle
            } catch (e: Exception) {
                errorMessage.value = "Failed to load vehicle: ${e.localizedMessage}"
            }
        }
    }

    fun loadCreditCards(customerId: Int?) {
        viewModelScope.launch {
            try {
                customerId?.let { id ->
                    val result = RetrofitInstance.creditCardApi.getCreditCardsByCustomerId(id)
                    _cards.value = result
                }
            } catch (e: Exception) {
                errorMessage.value = "Failed to load cards: ${e.localizedMessage}"
            }
        }
    }

    fun addPreReservation(
        cardId: Int?,
        vehicleId: Int?,
        customerId: Int,
        onResult: (Int?) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val request = PreReservationRequest(
                    vehicle = VehicleRef(vehicleId ?: -1),
                    customer = CustomerRef(customerId)
                )

                val response =
                    RetrofitInstance.transactionsApi.addPreReservation(cardId ?: -1, request)

                if (response.isSuccessful) {
                    val id = response.body()
                    setTransactionId(id)
                    onResult(id)
                } else {
                    errorMessage.value = "Pre-reservation failed: ${response.errorBody()?.string()}"
                    onResult(null)
                }

            } catch (e: Exception) {
                errorMessage.value = "Pre-reservation failed: ${e.localizedMessage}"
                onResult(null)
            }
        }
    }

    fun confirmUserReservation(
        transactionId: Int,
        userLocation: UserLocation,
        onResult: (Result<Transaction>) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val response =
                    RetrofitInstance.transactionsApi.confirmReservation(transactionId, userLocation)
                if (response.isSuccessful) {
                    onResult(Result.success(response.body()!!))
                } else {
                    onResult(Result.failure(Exception("Error: ${response.errorBody()?.string()}")))
                }
            } catch (e: Exception) {
                onResult(Result.failure(e))
            }
        }
    }

    fun completeRental(transactionId: Int, userLocation: UserLocation) {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.transactionsApi.completeTransaction(
                    transactionId,
                    userLocation
                )
                if (response.isSuccessful && response.body() != null) {
                    _endRentalResult.emit(Result.success(Unit))
                } else {
                    _endRentalResult.emit(Result.failure(Exception("Transaction data is missing in the response")))
                }
            } catch (e: Exception) {
                _endRentalResult.emit(Result.failure(e))
            }
        }
    }

    fun setTransactionId(id: Int?) {
        _transactionId.value = id
    }

    fun setCurrentTransaction(transaction: Transaction) {
        _currentTransaction.value = transaction
    }

    private fun startNowTicker() {
        viewModelScope.launch {
            while (true) {
                _now.value = System.currentTimeMillis()
                delay(1000)
            }
        }
    }

    fun getRentalDurationText(rentalStartTime: Long?): StateFlow<String> {
        return now.map { currentTime ->
            rentalStartTime?.let { startTime ->
                val durationMillis = (currentTime - startTime).coerceAtLeast(0L)
                val totalMinutes = durationMillis / 1000 / 60
                val days = totalMinutes / (24 * 60)
                val hours = (totalMinutes % (24 * 60)) / 60
                val minutes = totalMinutes % 60

                buildString {
                    if (days > 0) append("${days}d ")
                    if (hours > 0 || days > 0) append("${hours}h ")
                    append("${minutes}m")
                }
            } ?: ""
        }.stateIn(viewModelScope, SharingStarted.Lazily, "")
    }

    fun openVehicleMap(vehicle: Vehicle, context: Context) {
        val gmmIntentUri =
            "geo:0,0?q=${vehicle.pickupLocation.latitude},${vehicle.pickupLocation.longitude}(${
                Uri.encode(vehicle.pickupLocation.street)
            })".toUri()
        val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(mapIntent)
        } catch (e: ActivityNotFoundException) {
            Log.e("openMap", "No map app found", e)
            viewModelScope.launch {
                _event.emit(VehicleEvent.NoMapApp)
            }
        }
    }

    fun getMaskedCardNumber(card: CreditCard): String {
        return "**** **** **** ${card.lastFourDigits}"
    }

    fun getFormattedExpiry(card: CreditCard): String {
        return try {
            val localDate = card.expiryDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate()
            val month = localDate.monthValue.toString().padStart(2, '0')
            val year = localDate.year.toString().takeLast(2)
            "$month/$year"
        } catch (_: Exception) {
            "Invalid date"
        }
    }

    sealed class VehicleEvent {
        data object NoMapApp : VehicleEvent()
    }
}
