package com.driveway.mobile.rentalapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import com.driveway.mobile.rentalapp.data.network.dto.Brand
import com.driveway.mobile.rentalapp.ui.components.navigation.BottomBarWithNav
import com.driveway.mobile.rentalapp.ui.components.navigation.HeaderWithBackButton
import com.driveway.mobile.rentalapp.ui.components.sections.BrandBox
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.viewmodel.AllBrandsViewModel

@Composable
fun AllBrandsScreen(
    navController: NavController,
    viewModel: AllBrandsViewModel,
    onBrandClick: (Brand) -> Unit
) {
    val brands = viewModel.brands.value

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
                .padding(16.dp)
        ) {
            HeaderWithBackButton(
                title = stringResource(R.string.all_brands),
                navController = navController
            )

            Spacer(modifier = Modifier.height(4.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(brands) { brand ->
                    BrandBox(
                        brand = brand,
                        onClick = { onBrandClick(brand) }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AllBrandsScreenPreview() {
    DriveWayTheme {
        AllBrandsScreen(
            navController = rememberNavController(),
            viewModel = remember { AllBrandsViewModel(PreviewData.getSampleBrandsList()) },
            onBrandClick = {}
        )
    }
}
