package com.driveway.mobile.rentalapp.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.RetrofitInstance
import com.driveway.mobile.rentalapp.data.network.dto.Brand
import com.driveway.mobile.rentalapp.data.network.dto.Transaction
import com.driveway.mobile.rentalapp.data.network.dto.Vehicle
import com.driveway.mobile.rentalapp.data.repository.VehiclesProvider
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    initialBrands: List<Brand> = emptyList(),
    initialVehicles: List<Vehicle> = emptyList(),
) : ViewModel(), VehiclesProvider {

    override val vehiclesList: List<Vehicle>
        get() = cars.value

    private val _now = MutableStateFlow(System.currentTimeMillis())

    init {
        viewModelScope.launch {
            while (true) {
                _now.value = System.currentTimeMillis()
                delay(1000)
            }
        }
    }

    private val cars = mutableStateOf(initialVehicles)

    var searchQuery = mutableStateOf("")
        private set

    var brands = mutableStateOf(initialBrands)
        private set

    private var allVehicles = mutableStateOf(initialVehicles)
    var filteredVehicles = mutableStateOf(initialVehicles)
        private set

    var isLoading = mutableStateOf(false)
        private set

    private val transactions = mutableStateListOf<Transaction>()
    private val errorMessage = mutableStateOf("")

    private val vehicles = mutableStateListOf<Vehicle>()

    val notificationPermissionGranted = mutableStateOf(false)
    val locationPermissionGranted = mutableStateOf(false)

    private val _message = MutableStateFlow<Int?>(null)
    val message: StateFlow<Int?> = _message

    init {
        if (initialBrands.isEmpty()) fetchBrands()
        if (initialVehicles.isEmpty()) fetchVehicles()
        fetchTransactions()
        fetchAllVehicles()
    }

    private fun fetchVehicles() {
        viewModelScope.launch {
            isLoading.value = true
            try {
                val vehiclesFromApi = RetrofitInstance.vehicleApi.getAllVehicles()
                allVehicles.value = vehiclesFromApi
                cars.value = vehiclesFromApi
                filteredVehicles.value = vehiclesFromApi
            } catch (e: Exception) {
                Log.e("MainViewModel", "Failed to load vehicles", e)
            } finally {
                isLoading.value = false
            }
        }
    }

    private fun fetchBrands() {
        viewModelScope.launch {
            try {
                val brandsFromApi = RetrofitInstance.brandApi.getAllBrands()
                brands.value = brandsFromApi
            } catch (e: Exception) {
                Log.e("MainViewModel", "Failed to load brands", e)
            }
        }
    }

    fun updateSearchQuery(query: String) {
        searchQuery.value = query
        performSearch()
    }

    fun clearSearchQuery() {
        searchQuery.value = ""
        performSearch()
    }

    private fun performSearch() {
        val query = searchQuery.value.trim().lowercase()
        if (query.isBlank()) {
            filteredVehicles.value = allVehicles.value
        } else {
            val queryParts = query.split("\\s+".toRegex())
            filteredVehicles.value = allVehicles.value.filter { vehicle ->
                val brand = vehicle.classDetail.model.brand.brandName.lowercase()
                val model = vehicle.classDetail.model.modelName.lowercase()
                queryParts.all { part ->
                    brand.contains(part) || model.contains(part)
                }
            }
        }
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

    suspend fun getLatestTransactionForCustomer(customerId: Int): Transaction? {
        return try {
            val transactions =
                RetrofitInstance.transactionsApi.getTransactionsByCustomerId(customerId)

            transactions
                .sortedByDescending { it.transactionId }
                .firstOrNull { it.status == "CONFIRMED" || it.status == "PENDING" }
        } catch (e: Exception) {
            Log.e("MainViewModel", "Error fetching transactions: ${e.message}")
            null
        }
    }

    private fun fetchAllVehicles() {
        viewModelScope.launch {
            try {
                val result = RetrofitInstance.vehicleApi.getAllVehicles()
                vehicles.clear()
                vehicles.addAll(result)
            } catch (e: Exception) {
                errorMessage.value = "Failed to load vehicles: ${e.localizedMessage}"
            }
        }
    }

    fun setNotificationPermission(granted: Boolean) {
        notificationPermissionGranted.value = granted
        if (!granted) {
            _message.value = R.string.notification_permission_required
        }
    }

    fun setLocationPermission(fine: Boolean, coarse: Boolean) {
        val granted = fine || coarse
        locationPermissionGranted.value = granted
        if (!granted) {
            _message.value = R.string.location_required_message
        }
    }

    fun clearMessage() {
        _message.value = null
    }
}
