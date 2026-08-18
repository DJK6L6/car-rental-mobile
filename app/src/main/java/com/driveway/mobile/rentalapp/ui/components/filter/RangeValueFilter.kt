package com.driveway.mobile.rentalapp.ui.components.filter

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme

@Composable
fun RangeValueFilter(
    label: String,
    valueRange: ClosedFloatingPointRange<Float>,
    initialValue: ClosedFloatingPointRange<Float>,
    valueFormatter: (ClosedFloatingPointRange<Float>) -> String,
    onValueChange: (ClosedFloatingPointRange<Float>) -> Unit
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "$label: ${valueFormatter(initialValue)}",
            fontSize = 14.sp,
            color = colors.onSurfaceVariant
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            RangeSlider(
                value = initialValue,
                onValueChange = onValueChange,
                valueRange = valueRange,
                colors = SliderDefaults.colors(
                    thumbColor = colors.primary,
                    activeTrackColor = colors.primary,
                    inactiveTrackColor = colors.surfaceVariant
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(16.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RentalPeriodFilterPreview() {
    DriveWayTheme {
        RangeValueFilter(
            label = stringResource(R.string.rental_price),
            valueRange = 50f..500f,
            initialValue = 50f..500f,
            valueFormatter = { range -> "${range.start.toInt()} - ${range.endInclusive.toInt()} PLN" },
            onValueChange = {}
        )
    }
}
