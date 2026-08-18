package com.driveway.mobile.rentalapp.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.driveway.mobile.rentalapp.data.location.LocationHelper
import com.driveway.mobile.rentalapp.data.location.UserLocation
import com.driveway.mobile.rentalapp.data.network.dto.Vehicle
import com.driveway.mobile.rentalapp.ui.components.filter.FilterPanel
import com.driveway.mobile.rentalapp.ui.components.filter.VehicleBottomSheet
import com.driveway.mobile.rentalapp.ui.components.navigation.BottomBarWithNav
import com.driveway.mobile.rentalapp.ui.components.navigation.VehicleMap
import com.driveway.mobile.rentalapp.ui.components.sections.PopularCarsSection
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.utils.ResourceMapper
import com.driveway.mobile.rentalapp.viewmodel.LocalisationViewModel
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun LocalisationScreen(
    navController: NavController,
    previewActivePage: String? = null,
    viewModel: LocalisationViewModel,
    onVehicleClick: (Vehicle) -> Unit,
    onConfirm: () -> Unit,
    onSelectClick: (Vehicle) -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val context = LocalContext.current
    val locationHelper = remember { LocationHelper(context) }

    var userLocation by remember { mutableStateOf<UserLocation?>(null) }
    val cameraPositionState = rememberCameraPositionState()

    var showFilters by remember { mutableStateOf(false) }
    var selectedVehicle by remember { mutableStateOf<Vehicle?>(null) }
    var showVehicleSheet by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        val location = locationHelper.getCurrentLocation()
        location?.let {
            userLocation = it
            cameraPositionState.position = CameraPosition.fromLatLngZoom(
                LatLng(it.latitude, it.longitude),
                15f
            )
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (userLocation != null) {
            VehicleMap(
                cameraPositionState = cameraPositionState,
                vehicles = viewModel.vehicles.filter { !it.locked },
                onMarkerClick = {
                    selectedVehicle = it
                    showVehicleSheet = true
                }
            )
        }

        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(bottom = 18.dp)
                ) {
                    PopularCarsSection(
                        vehiclesProvider = viewModel,
                        onFilterClick = { showFilters = !showFilters },
                        showFilterButton = true,
                        onCarClick = { vehicle -> onVehicleClick(vehicle) }
                    )
                }
            }
            BottomBarWithNav(
                navController = navController,
                previewActivePage = previewActivePage
            )
        }

        if (showFilters) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colors.scrim.copy(alpha = 0.5f))
                    .pointerInput(Unit) { detectTapGestures(onPress = {}) }
            )
        }

        if (showVehicleSheet) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colors.scrim.copy(alpha = 0.5f))
                    .pointerInput(Unit) {
                        detectTapGestures(onPress = {
                            showVehicleSheet = false
                            selectedVehicle = null
                        })
                    }
            )
        }

        AnimatedVisibility(
            visible = showFilters,
            enter = fadeIn() + expandVertically(initialHeight = { 0 }),
            exit = fadeOut() + shrinkVertically(targetHeight = { 0 }),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.surface)
            ) {
                FilterPanel(
                    viewModel = viewModel,
                    onConfirm = onConfirm,
                    onClose = { showFilters = false }
                )
            }
        }

        AnimatedVisibility(
            visible = showVehicleSheet && selectedVehicle != null,
            enter = fadeIn() + expandVertically(initialHeight = { 0 }),
            exit = fadeOut() + shrinkVertically(targetHeight = { 0 }),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        ) {
            selectedVehicle?.let { vehicle ->
                VehicleBottomSheet(
                    vehicle = vehicle,
                    imageResId = ResourceMapper.getVehicleImageRes(vehicle),
                    onMoreInfoClick = {
                        showVehicleSheet = false
                        onVehicleClick(vehicle)
                    },
                    onSelectClick = {
                        showVehicleSheet = false
                        onSelectClick(vehicle)
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RentalScreenPreview() {
    DriveWayTheme {
        LocalisationScreen(
            navController = rememberNavController(),
            previewActivePage = "Localisation",
            viewModel = remember { LocalisationViewModel(initialVehicles = PreviewData.getSampleVehiclesList()) },
            onVehicleClick = {},
            onConfirm = {},
            onSelectClick = {},
        )
    }
}
