package com.driveway.mobile.rentalapp.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.driveway.mobile.rentalapp.data.database.AppDatabase
import com.driveway.mobile.rentalapp.data.model.Notification
import kotlinx.coroutines.launch

class NotificationViewModel(application: Application) : AndroidViewModel(application) {
    
    private val dao = AppDatabase.getDatabase(application).notificationDao()
    val notifications = mutableStateListOf<Notification>()

    init {
        viewModelScope.launch {
            notifications.addAll(dao.getAll())
        }
    }

    fun addNotification(notification: Notification) {
        viewModelScope.launch {
            dao.insert(notification)
            notifications.add(0, notification)
        }
    }

    fun removeNotification(notification: Notification) {
        viewModelScope.launch {
            dao.delete(notification)
            notifications.remove(notification)
        }
    }
}
