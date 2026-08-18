package com.driveway.mobile.rentalapp.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.driveway.mobile.rentalapp.data.network.RetrofitInstance
import com.driveway.mobile.rentalapp.data.network.dto.Vehicle
import kotlinx.coroutines.launch

class BrandCarsViewModel(
    initialVehicles: List<Vehicle> = emptyList(),
) : ViewModel() {
    
    private val cars = mutableStateOf(initialVehicles)
    private val selectedBrand = mutableStateOf<String?>(null)

    val filteredVehicles: State<List<Vehicle>> = derivedStateOf {
        val brand = selectedBrand.value
        val vehiclesList = cars.value
        vehiclesList.filter { vehicle ->
            val brandMatch = brand?.let {
                vehicle.classDetail.model.brand.brandName == it
            } ?: true

            val unlocked = !vehicle.locked

            brandMatch && unlocked
        }
    }

    init {
        if (initialVehicles.isEmpty()) {
            fetchVehicles()
        }
    }

    private fun fetchVehicles() {
        viewModelScope.launch {
            try {
                val vehiclesFromApi = RetrofitInstance.vehicleApi.getAllVehicles()
                cars.value = vehiclesFromApi
            } catch (e: Exception) {
                Log.e("BrandCarsViewModel", "Failed to load vehicles", e)
            }
        }
    }

    fun setSelectedBrand(brand: String?) {
        selectedBrand.value = brand
    }
}
