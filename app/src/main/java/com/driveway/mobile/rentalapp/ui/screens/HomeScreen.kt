package com.driveway.mobile.rentalapp.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.dto.Brand
import com.driveway.mobile.rentalapp.data.network.dto.Transaction
import com.driveway.mobile.rentalapp.data.network.dto.Vehicle
import com.driveway.mobile.rentalapp.ui.components.info.ActiveCarRentalBanner
import com.driveway.mobile.rentalapp.ui.components.navigation.BottomBarWithNav
import com.driveway.mobile.rentalapp.ui.components.search.SearchBar
import com.driveway.mobile.rentalapp.ui.components.sections.BrandSelector
import com.driveway.mobile.rentalapp.ui.components.sections.PopularCarsSection
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    customerId: Int,
    onShowAllBrandsClick: () -> Unit,
    onBrandClick: (Brand) -> Unit,
    onShowAllCarsClick: () -> Unit,
    onCarClick: (Vehicle) -> Unit,
    onActiveRentalClick: () -> Unit,
    onUnlockVehicleClick: (vehicleId: Int) -> Unit,
    onSearchResultsClick: (query: String) -> Unit,
    viewModel: HomeViewModel
) {
    val context = LocalContext.current

    val query by viewModel.searchQuery
    val locationPermissionGranted by viewModel.locationPermissionGranted
    val notificationPermissionGranted by viewModel.notificationPermissionGranted
    val message by viewModel.message.collectAsState()

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        viewModel.setNotificationPermission(granted)
    }

    val locationPermissionsLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val fine = permissions[Manifest.permission.ACCESS_FINE_LOCATION] ?: false
        val coarse = permissions[Manifest.permission.ACCESS_COARSE_LOCATION] ?: false
        viewModel.setLocationPermission(fine, coarse)
    }

    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED

            if (!granted) {
                notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            } else {
                viewModel.setNotificationPermission(true)
            }
        } else {
            viewModel.setNotificationPermission(true)
        }
    }

    LaunchedEffect(notificationPermissionGranted) {
        if (notificationPermissionGranted && !locationPermissionGranted) {
            val fine = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED

            val coarse = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED

            if (!fine && !coarse) {
                locationPermissionsLauncher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            } else {
                viewModel.setLocationPermission(fine, coarse)
            }
        }
    }

    LaunchedEffect(message) {
        message?.let { resId ->
            Toast.makeText(context, context.getString(resId), Toast.LENGTH_LONG).show()
            viewModel.clearMessage()
        }
    }

    val confirmedTransaction by produceState<Transaction?>(
        initialValue = null,
        key1 = customerId
    ) {
        value = viewModel.getLatestTransactionForCustomer(customerId)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            BottomBarWithNav(navController = navController)
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            confirmedTransaction?.let { transaction ->
                when (transaction.status) {
                    "CONFIRMED" -> {
                        ActiveCarRentalBanner(
                            isVisible = true,
                            text = stringResource(id = R.string.active_car_rental_message),
                            onClick = onActiveRentalClick
                        )
                    }

                    "PENDING" -> {
                        ActiveCarRentalBanner(
                            isVisible = true,
                            text = stringResource(id = R.string.unlock_vehicle),
                            onClick = {
                                transaction.vehicle.vehicleId?.let { vehicleId ->
                                    onUnlockVehicleClick(vehicleId)
                                }
                            }
                        )
                    }
                }
            }

            SearchBar(
                query = query,
                onQueryChanged = { viewModel.updateSearchQuery(it) },
                onClearQuery = { viewModel.clearSearchQuery() },
                onSearchClick = {
                    onSearchResultsClick(query)
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            BrandSelector(
                viewModel = viewModel,
                onShowMoreClick = onShowAllBrandsClick,
                onBrandClick = onBrandClick
            )

            Spacer(modifier = Modifier.height(24.dp))

            PopularCarsSection(
                vehiclesProvider = viewModel,
                showFilterButton = false,
                onShowMoreClick = onShowAllCarsClick,
                onCarClick = onCarClick
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    DriveWayTheme {
        HomeScreen(
            navController = rememberNavController(),
            customerId = 1,
            onShowAllBrandsClick = {},
            onBrandClick = {},
            onShowAllCarsClick = {},
            onCarClick = {},
            onActiveRentalClick = {},
            onUnlockVehicleClick = {},
            onSearchResultsClick = {},
            viewModel = remember {
                HomeViewModel(
                    PreviewData.getSampleBrandsList(),
                    PreviewData.getSampleVehiclesList()
                )
            }
        )
    }
}
