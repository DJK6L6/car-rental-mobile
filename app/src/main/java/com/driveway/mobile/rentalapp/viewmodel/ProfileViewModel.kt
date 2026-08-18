package com.driveway.mobile.rentalapp.viewmodel

import android.app.Application
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.driveway.mobile.rentalapp.data.network.RetrofitInstance.customerApi
import com.driveway.mobile.rentalapp.data.network.dto.Customer
import com.driveway.mobile.rentalapp.data.preferences.UserPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProfileViewModel(application: Application) : AndroidViewModel(application) {

    private val _customer = MutableStateFlow<Customer?>(null)
    val customer: StateFlow<Customer?> = _customer

    private val _userProfile = MutableStateFlow<Customer?>(null)


    fun loadCustomer(customerId: Int) {
        viewModelScope.launch {
            _customer.value = customerApi.getCustomerById(customerId)
        }
    }

    private val userPreferences = UserPreferences(application)

    val themeFlow = userPreferences.themeFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "system")

    private val _isLoggedOut = mutableStateOf(false)


    init {
        loadUserProfile()
    }

    fun changeTheme(theme: String) {
        viewModelScope.launch {
            userPreferences.saveTheme(theme)
        }
    }

    fun logout() {
        viewModelScope.launch {
            userPreferences.logout()
            _isLoggedOut.value = true
        }
    }

    private fun loadUserProfile() {
        viewModelScope.launch {
            try {
                userPreferences.getCustomerId()?.let { customerId ->
                    val profile = customerApi.getCustomerById(customerId)
                    _userProfile.value = profile
                }
            } catch (e: Exception) {
                Log.e("ProfileViewModel", "Error while fetching profile", e)
            }
        }
    }
}
