package com.driveway.mobile.rentalapp.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.driveway.mobile.rentalapp.data.network.RetrofitInstance
import com.driveway.mobile.rentalapp.data.network.dto.Brand
import kotlinx.coroutines.launch

class AllBrandsViewModel(
    initialBrands: List<Brand> = emptyList(),
) : ViewModel() {

    var brands = mutableStateOf(initialBrands)
        private set

    init {
        fetchBrands()
    }

    private fun fetchBrands() {
        viewModelScope.launch {
            try {
                val brandsFromApi = RetrofitInstance.brandApi.getAllBrands()
                brands.value = brandsFromApi
            } catch (e: Exception) {
                Log.e("AllBrandsViewModel", "Failed to load brands", e)
            }
        }
    }
}