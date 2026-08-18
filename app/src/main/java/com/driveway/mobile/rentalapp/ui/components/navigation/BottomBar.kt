package com.driveway.mobile.rentalapp.ui.components.navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme

@Composable
fun BottomBarIcon(
    imageVector: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    isActive: Boolean = false
) {
    val colors = MaterialTheme.colorScheme

    Box(
        modifier = Modifier
            .size(56.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = imageVector,
            contentDescription = contentDescription,
            modifier = Modifier.size(24.dp),
            tint = if (isActive) colors.primary else colors.onSurfaceVariant
        )
    }
}

@Composable
fun BottomBar(
    onHomeClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    onLocationClick: () -> Unit,
    onProfileClick: () -> Unit,
    activePage: String?
) {
    val colors = MaterialTheme.colorScheme

    BottomAppBar(
        containerColor = colors.surface,
        tonalElevation = 8.dp,
        contentPadding = PaddingValues(horizontal = 16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            BottomBarIcon(
                imageVector = Icons.Default.Home,
                contentDescription = stringResource(id = R.string.home_page),
                onClick = onHomeClick,
                isActive = activePage == "Home"
            )

            BottomBarIcon(
                imageVector = Icons.Default.Notifications,
                contentDescription = stringResource(id = R.string.notifications),
                onClick = onNotificationsClick,
                isActive = activePage == "Notifications"
            )

            BottomBarIcon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = stringResource(id = R.string.location),
                onClick = onLocationClick,
                isActive = activePage == "Location"
            )

            BottomBarIcon(
                imageVector = Icons.Default.Person,
                contentDescription = stringResource(id = R.string.profile),
                onClick = onProfileClick,
                isActive = activePage == "Profile"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BottomBarPreview() {
    DriveWayTheme {
        BottomBar(
            onHomeClick = {},
            onNotificationsClick = {},
            onLocationClick = {},
            onProfileClick = {},
            activePage = "Home"
        )
    }
}
