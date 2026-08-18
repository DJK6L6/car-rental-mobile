package com.driveway.mobile.rentalapp.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.dto.Transaction
import com.driveway.mobile.rentalapp.ui.components.vehiclecard.RentalDurationCard
import com.driveway.mobile.rentalapp.ui.components.vehiclecard.VehicleDetailsCard
import com.driveway.mobile.rentalapp.ui.components.vehiclecard.VehicleHeader
import com.driveway.mobile.rentalapp.ui.components.vehiclecard.VehicleReturnLocationCard
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.utils.ResourceMapper
import com.driveway.mobile.rentalapp.viewmodel.TransactionsViewModel

@Composable
fun ActiveRentalScreen(
    transaction: Transaction,
    viewModel: TransactionsViewModel,
    onBackPressed: () -> Unit,
    onEndRental: () -> Unit,
    onMapClick: () -> Unit
) {
    val vehicle = transaction.vehicle
    val imageResId = ResourceMapper.getVehicleImageRes(vehicle)
    val rentalStartTime = transaction.pickupDate.time
    val colors = MaterialTheme.colorScheme

    BackHandler(onBack = onBackPressed)

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .background(colors.background)
        ) {
            VehicleHeader(imageResId, vehicle, onBackPressed)

            VehicleDetailsCard(vehicle)

            RentalDurationCard(rentalStartTime, viewModel)

            VehicleReturnLocationCard(onMapClick)
        }

        Button(
            onClick = onEndRental,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, bottom = 24.dp)
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colors.primary
            )
        ) {
            Text(
                text = stringResource(R.string.end_rental),
                color = colors.onPrimary
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ActiveRentalScreenPreview() {
    DriveWayTheme {
        ActiveRentalScreen(
            transaction = PreviewData.getSampleTransaction(),
            viewModel = remember { TransactionsViewModel() },
            onBackPressed = {},
            onEndRental = {},
            onMapClick = {}
        )
    }
}
