package com.driveway.mobile.rentalapp.viewmodel

import android.content.Context
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.RetrofitInstance.customerApi
import com.driveway.mobile.rentalapp.data.network.dto.Customer
import com.driveway.mobile.rentalapp.data.network.dto.PasswordChangeRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ChangePasswordViewModel : ViewModel() {

    var currentPassword by mutableStateOf("")
        private set

    var newPassword by mutableStateOf("")
        private set

    var confirmPassword by mutableStateOf("")
        private set

    var message by mutableStateOf<String?>(null)
        private set

    private val _customer = MutableStateFlow<Customer?>(null)
    val customer: StateFlow<Customer?> = _customer

    fun onCurrentPasswordChange(value: String) {
        currentPassword = value
    }

    fun onNewPasswordChange(value: String) {
        newPassword = value
    }

    fun onConfirmPasswordChange(value: String) {
        confirmPassword = value
    }

    fun clearMessage() {
        message = null
    }

    fun changePassword(
        context: Context,
    ) {
        if (newPassword != confirmPassword) {
            message = context.getString(R.string.passwords_do_not_match)
            return
        }

        viewModelScope.launch {
            val customerId = _customer.value?.customerId ?: run {
                message = context.getString(R.string.no_logged_in_user)
                return@launch
            }

            try {
                val request = PasswordChangeRequest(
                    currentPassword = currentPassword,
                    newPassword = newPassword
                )

                val response = customerApi.changePassword(customerId, request)

                message = if (response.isSuccessful) {
                    context.getString(R.string.password_changed)
                } else {
                    context.getString(R.string.incorrect_password)
                }

            } catch (e: Exception) {
                Log.e("changePassword", "Network error occurred", e)
                message = context.getString(R.string.network_error)
            }
        }
    }
}
