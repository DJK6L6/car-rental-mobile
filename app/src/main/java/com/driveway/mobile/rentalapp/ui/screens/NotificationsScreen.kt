package com.driveway.mobile.rentalapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.enums.NotificationType
import com.driveway.mobile.rentalapp.data.model.Notification
import com.driveway.mobile.rentalapp.ui.components.navigation.BottomBarWithNav
import com.driveway.mobile.rentalapp.ui.components.notification.NotificationsList
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.viewmodel.NotificationViewModel

@Composable
fun NotificationsScreen(
    notifications: List<Notification>,
    previewActivePage: String? = null,
    onRemoveNotification: (Notification) -> Unit,
    navController: NavController
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            BottomBarWithNav(
                navController = navController,
                previewActivePage = previewActivePage
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Text(
                text = stringResource(id = R.string.notification),
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp
                ),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            NotificationsList(
                notifications = notifications,
                onRemoveNotification = onRemoveNotification
            )
        }
    }
}

@Composable
fun NotificationsScreenWithData(
    navController: NavController,
    notificationViewModel: NotificationViewModel = viewModel()
) {
    NotificationsScreen(
        notifications = notificationViewModel.notifications,
        onRemoveNotification = { notification ->
            notificationViewModel.removeNotification(notification)
        },
        navController = navController
    )
}

@Preview(showBackground = true)
@Composable
fun NotificationsScreenPreview() {
    val sampleNotifications = listOf(
        Notification(
            title = stringResource(id = R.string.reservation_confirmed_title),
            message = stringResource(id = R.string.reservation_confirmed_message),
            type = NotificationType.SUCCESS
        ),
    )

    DriveWayTheme {
        NotificationsScreen(
            notifications = sampleNotifications,
            previewActivePage = "Notifications",
            onRemoveNotification = {},
            navController = rememberNavController()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun NotificationsScreenEmptyPreview() {
    DriveWayTheme {
        NotificationsScreen(
            notifications = emptyList(),
            previewActivePage = "Notifications",
            onRemoveNotification = {},
            navController = rememberNavController()
        )
    }
}
