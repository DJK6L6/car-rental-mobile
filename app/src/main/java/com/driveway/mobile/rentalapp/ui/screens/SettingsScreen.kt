package com.driveway.mobile.rentalapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.model.SettingItem
import com.driveway.mobile.rentalapp.ui.components.navigation.HeaderWithBackButton
import com.driveway.mobile.rentalapp.ui.components.profile.ProfileSettingItem
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme

@Composable
fun SettingsScreen(
    navController: NavController,
    headerTitle: String,
    settings: List<SettingItem>
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            HeaderWithBackButton(
                title = headerTitle,
                navController = navController
            )

            settings.forEach { setting ->
                ProfileSettingItem(
                    label = stringResource(setting.labelResId),
                    icon = setting.icon,
                    onClick = setting.onClick
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsScreenPreview() {
    val sampleSettings = listOf(
        SettingItem(
            labelResId = R.string.my_data,
            icon = Icons.Default.Person,
            onClick = {}
        ),
        SettingItem(
            labelResId = R.string.change_password,
            icon = Icons.Default.Lock,
            onClick = {}
        ),
        SettingItem(
            labelResId = R.string.logout,
            icon = Icons.AutoMirrored.Filled.ExitToApp,
            onClick = {}
        )
    )

    DriveWayTheme {
        SettingsScreen(
            navController = rememberNavController(),
            headerTitle = stringResource(R.string.my_data),
            settings = sampleSettings
        )
    }
}
