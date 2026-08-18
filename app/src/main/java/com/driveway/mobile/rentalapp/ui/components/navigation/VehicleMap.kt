package com.driveway.mobile.rentalapp.ui.components.navigation

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.driveway.mobile.rentalapp.data.network.dto.Vehicle
import com.driveway.mobile.rentalapp.utils.MapUtils
import com.driveway.mobile.rentalapp.utils.ResourceMapper
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.CameraPositionState
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState

@Composable
fun VehicleMap(
    cameraPositionState: CameraPositionState,
    vehicles: List<Vehicle>,
    onMarkerClick: (Vehicle) -> Unit
) {
    val context = LocalContext.current

    GoogleMap(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .padding(top = 24.dp, bottom = 96.dp),
        cameraPositionState = cameraPositionState,
        properties = MapProperties(isMyLocationEnabled = true),
        uiSettings = MapUiSettings(
            myLocationButtonEnabled = true,
            compassEnabled = true,
            zoomControlsEnabled = false
        )
    ) {
        vehicles.forEach { vehicle ->
            val icon = remember(vehicle) {
                MapUtils.convertDrawableToIcon(
                    context = context,
                    resId = ResourceMapper.getVehicleImageRes(vehicle),
                    maxSizePx = 300
                )
            }

            Marker(
                state = MarkerState(
                    position = LatLng(
                        vehicle.pickupLocation.latitude,
                        vehicle.pickupLocation.longitude
                    )
                ),
                icon = icon,
                onClick = {
                    onMarkerClick(vehicle)
                    true
                }
            )
        }
    }
}
