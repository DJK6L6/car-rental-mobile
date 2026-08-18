package com.driveway.mobile.rentalapp.ui.components.notification

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.enums.NotificationType
import com.driveway.mobile.rentalapp.data.model.Notification
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme

@Composable
fun NotificationsList(
    notifications: List<Notification>,
    onRemoveNotification: (Notification) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        if (notifications.isEmpty()) {
            item {
                Text(
                    text = stringResource(id = R.string.no_notifications),
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            items(notifications) { notification ->
                NotificationCard(
                    notification = notification,
                    onCloseClick = onRemoveNotification
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NotificationsListPreview() {
    val sampleNotifications = listOf(
        Notification(
            title = stringResource(id = R.string.reservation_confirmed_title),
            message = stringResource(id = R.string.reservation_confirmed_message),
            type = NotificationType.SUCCESS
        ),
        Notification(
            title = stringResource(id = R.string.reserved_for_10_min_title),
            message = stringResource(id = R.string.reserved_for_10_min_message),
            type = NotificationType.INFO
        ),
        Notification(
            title = stringResource(id = R.string.reservation_cancelled_title),
            message = stringResource(id = R.string.reservation_cancelled_message),
            type = NotificationType.WARNING
        )
    )

    DriveWayTheme {
        NotificationsList(
            notifications = sampleNotifications,
            onRemoveNotification = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun NotificationsListEmptyPreview() {
    DriveWayTheme {
        NotificationsList(
            notifications = emptyList(),
            onRemoveNotification = {}
        )
    }
}
