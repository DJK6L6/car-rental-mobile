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

class AllCarsViewModel(
    initialVehicles: List<Vehicle> = emptyList(),
) : ViewModel() {
    
    private val cars = mutableStateOf(initialVehicles)

    val filteredVehicles: State<List<Vehicle>> = derivedStateOf {
        val vehiclesList = cars.value
        vehiclesList.filter { vehicle ->
            val unlocked = !vehicle.locked
            unlocked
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
                Log.e("AllCarsViewModel", "Failed to load vehicles", e)
            }
        }
    }
}
