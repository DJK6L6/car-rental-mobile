package com.driveway.mobile.rentalapp.utils

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.widget.Toast
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.enums.NotificationType
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private const val CHANNEL_ID = "notification_channel"

object NotificationUtils {

    fun showNotification(context: Context, title: String, message: String) {
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Default Notifications",
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Standard notifications"
        }

        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.createNotificationChannel(channel)

        val notification: Notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()

        with(NotificationManagerCompat.from(context)) {
            if (areNotificationsEnabled()) {
                notify(0, notification)
            } else {
                Toast.makeText(
                    context,
                    context.getString(R.string.notifications_disabled),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    fun getIconAndColor(type: NotificationType, colors: ColorScheme): Pair<ImageVector, Color> {
        return when (type) {
            NotificationType.SUCCESS -> Icons.Default.Check to colors.primary
            NotificationType.WARNING -> Icons.Default.Warning to colors.error
            NotificationType.INFO -> Icons.Default.Info to colors.secondary
            NotificationType.UNKNOWN -> Icons.Default.Info to colors.onSurfaceVariant
        }
    }

    fun formatTimestamp(timestamp: Long): String {
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        return sdf.format(Date(timestamp))
    }
}
