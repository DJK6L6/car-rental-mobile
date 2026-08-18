package com.driveway.mobile.rentalapp.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.dto.Vehicle
import com.driveway.mobile.rentalapp.ui.components.navigation.HeaderWithBackButton
import com.driveway.mobile.rentalapp.ui.components.search.VehicleItemSearch
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.viewmodel.HomeViewModel

@Composable
fun SearchResultScreen(
    navController: NavController,
    query: String,
    viewModel: HomeViewModel,
    onClick: (Vehicle) -> Unit
) {
    val isLoading = viewModel.isLoading.value

    LaunchedEffect(query, isLoading) {
        if (!isLoading) {
            viewModel.updateSearchQuery(query)
        }
    }

    val results = viewModel.filteredVehicles.value

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                HeaderWithBackButton(
                    title = stringResource(R.string.search_results_title),
                    navController = navController
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = stringResource(id = R.string.search_query_text, query),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(8.dp)
                )

                if (results.isEmpty()) {
                    Text(
                        text = stringResource(id = R.string.no_results),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(8.dp)
                    )
                } else {
                    LazyColumn {
                        items(results.filter { !it.locked }) { vehicle ->
                            VehicleItemSearch(
                                vehicle = vehicle,
                                onClick = onClick
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SearchResultScreenPreview() {
    DriveWayTheme {
        SearchResultScreen(
            navController = rememberNavController(),
            query = "Ford",
            viewModel = remember { HomeViewModel(initialVehicles = PreviewData.getSampleVehiclesList()) },
            onClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SearchResultScreenEmptyPreview() {
    DriveWayTheme {
        SearchResultScreen(
            navController = rememberNavController(),
            query = "Ford",
            viewModel = remember { HomeViewModel() },
            onClick = {}
        )
    }
}
