package com.driveway.mobile.rentalapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.dto.PickupLocation
import com.driveway.mobile.rentalapp.ui.components.navigation.HeaderWithBackButton
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.viewmodel.PickupLocationsViewModel
import com.driveway.mobile.rentalapp.ui.components.vehiclecard.ReturnLocationsCard

@Composable
fun ReturnLocationsListScreen(
    navController: NavController,
    headerTitle: String,
    locations: List<PickupLocation>,
    viewModel: PickupLocationsViewModel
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

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(locations) { location ->
                    ReturnLocationsCard(location = location, viewModel = viewModel)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ReturnLocationsListScreenPreview() {
    DriveWayTheme {
        ReturnLocationsListScreen(
            navController = rememberNavController(),
            headerTitle = stringResource(R.string.return_locations),
            locations = PreviewData.getSamplePickupLocationList(),
            viewModel = remember { PickupLocationsViewModel() }
        )
    }
}
