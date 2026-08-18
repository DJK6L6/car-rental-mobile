package com.driveway.mobile.rentalapp.ui.components.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.dto.Vehicle
import com.driveway.mobile.rentalapp.data.repository.VehiclesProvider
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.viewmodel.HomeViewModel

@Composable
fun PopularCarsSection(
    vehiclesProvider: VehiclesProvider,
    onFilterClick: () -> Unit = {},
    showFilterButton: Boolean = true,
    onShowMoreClick: () -> Unit = {},
    onCarClick: (Vehicle) -> Unit
) {
    val vehicles = vehiclesProvider.vehiclesList
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Text(
                text = stringResource(R.string.popular_models),
                fontSize = 18.sp,
                color = colors.onBackground,
                fontWeight = FontWeight.Bold,
                style = typography.titleMedium
            )

            Spacer(modifier = Modifier.weight(1f))

            if (showFilterButton) {
                FilterButton(
                    onClick = onFilterClick,
                )
            } else {
                TextButton(onClick = onShowMoreClick) {
                    Text(
                        text = stringResource(R.string.show_more),
                        color = colors.primary
                    )
                }
            }
        }

        if (showFilterButton) {
            Spacer(modifier = Modifier.height(8.dp))
        }

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(vehicles.filter { !it.locked }) { vehicle ->
                PopularCarItem(
                    vehicle = vehicle,
                    onClick = { onCarClick(vehicle) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PopularCarsSectionPreview() {
    DriveWayTheme {
        PopularCarsSection(
            vehiclesProvider = remember { HomeViewModel(initialVehicles = PreviewData.getSampleVehiclesList()) },
            onFilterClick = {},
            showFilterButton = true,
            onShowMoreClick = {},
            onCarClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PopularCarsSectionPreview_2() {
    DriveWayTheme {
        PopularCarsSection(
            vehiclesProvider = remember { HomeViewModel(initialVehicles = PreviewData.getSampleVehiclesList()) },
            onFilterClick = {},
            showFilterButton = false,
            onShowMoreClick = {},
            onCarClick = {}
        )
    }
}
