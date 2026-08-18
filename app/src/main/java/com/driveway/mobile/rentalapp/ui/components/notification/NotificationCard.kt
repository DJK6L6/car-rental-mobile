package com.driveway.mobile.rentalapp.ui.components.notification

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.enums.NotificationType
import com.driveway.mobile.rentalapp.data.model.Notification
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.utils.NotificationUtils

@Composable
fun NotificationCard(
    notification: Notification,
    onCloseClick: (Notification) -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val (icon, iconColor) = NotificationUtils.getIconAndColor(notification.type, colors)
    val timestamp = NotificationUtils.formatTimestamp(notification.timestamp)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
            .clip(RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(12.dp),
        border = BorderStroke(1.dp, colors.outline),
        colors = CardDefaults.cardColors(containerColor = colors.surface)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier
                    .size(40.dp)
                    .padding(end = 16.dp),
                tint = iconColor
            )

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = notification.title,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                    fontSize = 18.sp,
                    color = colors.onSurface
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = notification.message,
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 14.sp,
                    color = colors.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = timestamp,
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 12.sp,
                    color = colors.onSurfaceVariant
                )
            }

            IconButton(onClick = { onCloseClick(notification) }) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = stringResource(id = R.string.close_notification),
                    tint = colors.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NotificationCardPreviewWithoutViewModel() {
    val notification = Notification(
        title = stringResource(id = R.string.reservation_confirmed_title),
        message = stringResource(id = R.string.reservation_confirmed_message),
        type = NotificationType.SUCCESS,
        timestamp = System.currentTimeMillis()
    )

    DriveWayTheme {
        NotificationCard(
            notification = notification,
            onCloseClick = {}
        )
    }
}
