package com.driveway.mobile.rentalapp.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.driveway.mobile.rentalapp.data.network.RetrofitInstance
import com.driveway.mobile.rentalapp.data.network.dto.Transaction
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RentalHistoryViewModel(application: Application) : AndroidViewModel(application) {
    private val transactionsApi = RetrofitInstance.transactionsApi

    private val _transactions = MutableStateFlow<List<Transaction>?>(null)
    val transactions: StateFlow<List<Transaction>?> = _transactions

    fun loadTransactions(customerId: Int) {
        viewModelScope.launch {
            try {
                val transactionList = transactionsApi.getTransactionsByCustomerId(customerId)
                val filteredList = transactionList.filter { transaction ->
                    transaction.status != "CANCELED"
                }

                _transactions.value = filteredList
            } catch (e: Exception) {
                Log.e("RentalHistoryViewModel", "Failed to load transactions", e)
                _transactions.value = emptyList()
            }
        }
    }
}
