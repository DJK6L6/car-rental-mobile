package com.driveway.mobile.rentalapp.viewmodel

import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.RetrofitInstance.customerApi
import com.driveway.mobile.rentalapp.data.network.dto.Customer
import com.driveway.mobile.rentalapp.data.network.dto.CustomerInput
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class RegistrationViewModel : ViewModel() {

    var isLoading by mutableStateOf(false)
        private set

    private val _registrationSuccess = MutableSharedFlow<Boolean>()
    val registrationSuccess = _registrationSuccess.asSharedFlow()

    fun register(input: CustomerInput, context: Context) {
        viewModelScope.launch {
            isLoading = true
            try {
                val customer = Customer(
                    firstName = input.firstName,
                    lastName = input.lastName,
                    email = input.email,
                    password = input.password,
                    phone = input.phone,
                    dateOfBirth = input.dateOfBirth,
                    street = input.street,
                    city = input.city,
                    postalCode = input.postalCode,
                    province = input.province,
                    drivingLicense = input.drivingLicense
                )

                customerApi.addCustomer(customer)

                _registrationSuccess.emit(true)
            } catch (e: Exception) {
                Log.e("Registration", "Registration failed", e)

                Toast.makeText(
                    context,
                    context.getString(R.string.registration_failed),
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                isLoading = false
            }
        }
    }
}
