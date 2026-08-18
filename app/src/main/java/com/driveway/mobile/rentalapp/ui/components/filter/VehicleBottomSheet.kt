package com.driveway.mobile.rentalapp.ui.components.filter

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.dto.Vehicle
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme

@Composable
fun VehicleBottomSheet(
    vehicle: Vehicle,
    imageResId: Int,
    onMoreInfoClick: () -> Unit,
    onSelectClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.surface)
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = imageResId),
                contentDescription = "${vehicle.year} ${vehicle.classDetail.model.modelName}",
                modifier = Modifier
                    .weight(1f)
                    .height(100.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "${vehicle.classDetail.model.brand.brandName} ${vehicle.classDetail.model.modelName}",
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.onSurface
                )

                Text(
                    text = stringResource(id = R.string.year_label, vehicle.year),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.onSurfaceVariant
                )

                Text(
                    text = stringResource(
                        id = R.string.class_label,
                        vehicle.classDetail.className.className
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedButton(
                onClick = onMoreInfoClick,
                modifier = Modifier.weight(1f),
            ) {
                Text(stringResource(R.string.more_info))
            }

            Button(
                onClick = onSelectClick,
                modifier = Modifier.weight(1f),
            ) {
                Text(stringResource(R.string.select_vehicle))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VehicleBottomSheetPreview() {
    DriveWayTheme {
        VehicleBottomSheet(
            vehicle = PreviewData.getSampleVehicle(),
            imageResId = R.drawable.car_ford_focus,
            onMoreInfoClick = {},
            onSelectClick = {}
        )
    }
}
