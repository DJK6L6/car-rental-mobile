package com.driveway.mobile.rentalapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Help
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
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
import com.driveway.mobile.rentalapp.data.network.dto.Customer
import com.driveway.mobile.rentalapp.ui.components.navigation.BottomBarWithNav
import com.driveway.mobile.rentalapp.ui.components.profile.ProfileHeader
import com.driveway.mobile.rentalapp.ui.components.profile.ProfileSettingItem
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme

@Composable
fun ProfileScreen(
    navController: NavController,
    previewActivePage: String? = null,
    customer: Customer,
    onDataClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onServicesClick: () -> Unit,
    onSupportClick: () -> Unit,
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
                .padding(
                    top = 32.dp,
                    start = 16.dp,
                    end = 16.dp,
                    bottom = paddingValues.calculateBottomPadding()
                )
        ) {
            ProfileHeader(customer = customer)

            Spacer(modifier = Modifier.height(24.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(28.dp),
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                ProfileSettingItem(
                    label = stringResource(R.string.my_data),
                    icon = Icons.Default.Person,
                    onClick = onDataClick
                )

                ProfileSettingItem(
                    label = stringResource(R.string.settings),
                    icon = Icons.Default.Settings,
                    onClick = onSettingsClick
                )

                ProfileSettingItem(
                    label = stringResource(R.string.services),
                    icon = Icons.Default.Build,
                    onClick = onServicesClick
                )

                ProfileSettingItem(
                    label = stringResource(R.string.support),
                    icon = Icons.AutoMirrored.Filled.Help,
                    onClick = onSupportClick
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    DriveWayTheme {
        ProfileScreen(
            navController = rememberNavController(),
            previewActivePage = "Profile",
            customer = PreviewData.getSampleCustomer(),
            onDataClick = {},
            onSettingsClick = {},
            onServicesClick = {},
            onSupportClick = {},
        )
    }
}
