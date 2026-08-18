package com.driveway.mobile.rentalapp.viewmodel

import android.util.Log
import androidx.compose.runtime.derivedStateOf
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
import kotlinx.coroutines.launch

class LocalisationViewModel(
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

    val filters = listOf(
        Triple("vehicle_type", R.string.filter_vehicle_type, R.array.filter_vehicle_type_options),
        Triple("brand", R.string.filter_brand, R.array.filter_brand_options)
    )

    private val cars = mutableStateOf(initialVehicles)
    val selectedOptions = mutableStateOf(
        mapOf<String, Set<String>>(
            "vehicle_type" to emptySet(),
            "brand" to emptySet()
        )
    )

    val yearRange = mutableStateOf(2010f..2025f)
    val priceRange = mutableStateOf(50f..500f)

    private var brands = mutableStateOf(initialBrands)

    private var allVehicles = mutableStateOf(initialVehicles)
    private var filteredVehicles = mutableStateOf(initialVehicles)

    private var isLoading = mutableStateOf(false)

    private val transactions = mutableStateListOf<Transaction>()
    private val errorMessage = mutableStateOf("")

    val vehicles = mutableStateListOf<Vehicle>()

    init {
        if (initialBrands.isEmpty()) fetchBrands()
        if (initialVehicles.isEmpty()) fetchVehicles()
        fetchTransactions()
        fetchAllVehicles()
    }

    fun updateYearRange(newRange: ClosedFloatingPointRange<Float>) {
        yearRange.value = newRange
        applyFilters()
    }

    fun updatePriceRange(newRange: ClosedFloatingPointRange<Float>) {
        priceRange.value = newRange
        applyFilters()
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

    fun updateFilterOption(filter: String, option: String, isChecked: Boolean) {
        val currentSelection = selectedOptions.value[filter] ?: emptySet()
        selectedOptions.value = selectedOptions.value.toMutableMap().apply {
            this[filter] = if (isChecked) currentSelection + option else currentSelection - option
        }
        applyFilters()
    }

    private fun applyFilters() {
        val selectedTypes = selectedOptions.value["vehicle_type"].orEmpty()
        val selectedBrandsSet = selectedOptions.value["brand"].orEmpty()
        val yearRangeVal = yearRange.value
        val priceRangeVal = priceRange.value

        filteredVehicles.value = allVehicles.value.filter { vehicle ->
            val matchesType =
                selectedTypes.isEmpty() || selectedTypes.contains(vehicle.classDetail.className.className)
            val matchesBrand =
                selectedBrandsSet.isEmpty() || selectedBrandsSet.contains(vehicle.classDetail.model.brand.brandName)
            val matchesYear = vehicle.year.toFloat() in yearRangeVal
            val matchesPrice = vehicle.priceCategory.price in priceRangeVal
            val unlocked = !vehicle.locked

            matchesType && matchesBrand && matchesYear && matchesPrice && unlocked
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

    val filteredCars = derivedStateOf {
        val vehicles = cars.value
        val selectedTypes = selectedOptions.value["vehicle_type"].orEmpty()
        val selectedBrands = selectedOptions.value["brand"].orEmpty()
        val yearRangeValue = yearRange.value
        val priceRangeValue = priceRange.value

        vehicles.filter { vehicle ->
            val matchesType =
                selectedTypes.isEmpty() || selectedTypes.contains(vehicle.classDetail.className.className)
            val matchesBrand =
                selectedBrands.isEmpty() || selectedBrands.contains(vehicle.classDetail.model.brand.brandName)
            val matchesYear = vehicle.year.toFloat() in yearRangeValue
            val matchesPrice = vehicle.priceCategory.price in priceRangeValue
            val unlocked = !vehicle.locked

            matchesType && matchesBrand && matchesYear && matchesPrice && unlocked
        }
    }
}
