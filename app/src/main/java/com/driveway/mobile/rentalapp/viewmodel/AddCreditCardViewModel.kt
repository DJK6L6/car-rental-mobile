package com.driveway.mobile.rentalapp.viewmodel

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.RetrofitInstance.creditCardApi
import com.driveway.mobile.rentalapp.data.network.dto.CreditCardRequest
import com.driveway.mobile.rentalapp.utils.CreditCardUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AddCreditCardViewModel : ViewModel() {

    private val _cardNumber = MutableStateFlow("")
    val cardNumber: StateFlow<String> = _cardNumber

    private val _expiryDate = MutableStateFlow("")
    val expiryDate: StateFlow<String> = _expiryDate

    private val _cvv = MutableStateFlow("")
    val cvv: StateFlow<String> = _cvv

    fun onCardNumberChange(input: String) {
        val digits = input.filter { it.isDigit() }.take(16)
        _cardNumber.value = digits
    }

    fun onExpiryDateChange(input: String) {
        val digits = input.filter { it.isDigit() }.take(4)
        _expiryDate.value = digits
    }

    fun onCvvChange(input: String) {
        val digits = input.filter { it.isDigit() }.take(4)
        _cvv.value = digits
    }

    fun onSaveClick(
        context: Context,
        customerId: Int,
        onFinished: () -> Unit = {}
    ) {
        val cardNumber = _cardNumber.value
        val expiryDate = _expiryDate.value
        val cvv = _cvv.value

        val cardType = CreditCardUtils.detectCardType(cardNumber)
        val formattedExpiry = CreditCardUtils.formatExpiryToIsoDate(expiryDate)

        formattedExpiry?.let {
            val request = CreditCardRequest(
                customerId = customerId,
                cardType = cardType ?: "Unknown",
                expiryDate = it,
                cardNumber = cardNumber,
                cvv = cvv
            )

            addCreditCard(request) { success, _ ->
                Toast.makeText(
                    context,
                    if (success) context.getString(R.string.card_added_successfully)
                    else context.getString(R.string.card_add_failed),
                    Toast.LENGTH_SHORT
                ).show()

                if (success) onFinished()
            }
        } ?: run {
            Toast.makeText(
                context,
                context.getString(R.string.invalid_expiry_date),
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun addCreditCard(
        creditCardRequest: CreditCardRequest,
        callback: (Boolean, String?) -> Unit
    ) {
        viewModelScope.launch {
            try {
                creditCardApi.addCreditCard(creditCardRequest)
                callback(true, null)
            } catch (e: Exception) {
                callback(false, e.message)
            }
        }
    }
}

