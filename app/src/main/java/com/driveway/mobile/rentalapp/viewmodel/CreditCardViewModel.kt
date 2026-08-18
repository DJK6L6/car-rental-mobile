package com.driveway.mobile.rentalapp.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.driveway.mobile.rentalapp.data.network.RetrofitInstance
import com.driveway.mobile.rentalapp.data.network.dto.CreditCard
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CreditCardViewModel(application: Application) : AndroidViewModel(application) {
    private val creditCardApi = RetrofitInstance.creditCardApi

    private val _creditCards = MutableStateFlow<List<CreditCard>?>(null)
    val creditCards: StateFlow<List<CreditCard>?> = _creditCards

    fun loadCreditCards(customerId: Int) {
        viewModelScope.launch {
            try {
                val cardList = creditCardApi.getCreditCardsByCustomerId(customerId)
                _creditCards.value = cardList
            } catch (e: Exception) {
                Log.e("CreditCardViewModel", "Failed to load credit cards", e)
                _creditCards.value = emptyList()
            }
        }
    }
}
