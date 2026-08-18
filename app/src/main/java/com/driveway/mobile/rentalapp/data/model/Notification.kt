package com.driveway.mobile.rentalapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.driveway.mobile.rentalapp.data.enums.NotificationType

@Entity(tableName = "notifications")
data class Notification(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val message: String,
    val type: NotificationType,
    val timestamp: Long = System.currentTimeMillis()
)
