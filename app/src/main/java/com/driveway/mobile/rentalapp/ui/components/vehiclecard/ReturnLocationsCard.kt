package com.driveway.mobile.rentalapp.ui.components.vehiclecard

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Map
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.dto.PickupLocation
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.viewmodel.PickupLocationsViewModel

@Composable
fun ReturnLocationsCard(
    location: PickupLocation,
    viewModel: PickupLocationsViewModel
) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.event.collect { event ->
            when (event) {
                is PickupLocationsViewModel.Event.NoMapApp -> {
                    Toast.makeText(
                        context,
                        context.getString(R.string.no_map_app),
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = location.street,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = "${location.postalCode} ${location.city}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Button(
                onClick = {
                    viewModel.openReturnMap(location, context)
                },
                modifier = Modifier
                    .padding(start = 8.dp)
                    .height(48.dp)
            ) {
                Icon(
                    Icons.Default.Map,
                    contentDescription = stringResource(R.string.show_on_map),
                    tint = MaterialTheme.colorScheme.onPrimary
                )

                Spacer(modifier = Modifier.width(4.dp))

                Text(
                    stringResource(R.string.map),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ReturnLocationsCardPreview() {
    DriveWayTheme {
        ReturnLocationsCard(
            location = PreviewData.getSamplePickupLocation(),
            viewModel = remember { PickupLocationsViewModel() }
        )
    }
}
