package com.driveway.mobile.rentalapp.ui.components.vehiclecard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EventSeat
import androidx.compose.material.icons.filled.LocalGasStation
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.dto.Vehicle
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme

@Composable
fun VehicleDetailsCard(
    vehicle: Vehicle
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .wrapContentSize(),
        elevation = CardDefaults.cardElevation(6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Text(
                text = "${vehicle.classDetail.model.brand.brandName} ${vehicle.classDetail.model.modelName} (${vehicle.year})",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = vehicle.priceCategory.className.className,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    text = stringResource(
                        R.string.price_per_day,
                        vehicle.priceCategory.price.toString()
                    ),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                InfoSquare(
                    icon = Icons.Default.Speed,
                    title = stringResource(R.string.speed),
                    value = "${vehicle.maxSpeed}"
                )

                InfoSquare(
                    icon = Icons.Default.LocalGasStation,
                    title = stringResource(R.string.fuel),
                    value = vehicle.engineType
                )

                InfoSquare(
                    icon = Icons.Default.EventSeat,
                    title = stringResource(R.string.seats),
                    value = vehicle.numberOfSeats.toString()
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VehicleDetailsCardPreview() {
    DriveWayTheme {
        VehicleDetailsCard(
            vehicle = PreviewData.getSampleVehicle()
        )
    }
}
