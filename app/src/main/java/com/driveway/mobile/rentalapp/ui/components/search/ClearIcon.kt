package com.driveway.mobile.rentalapp.ui.components.search

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme

@Composable
fun ClearIcon(
    isNotEmpty: Boolean,
    onClearQuery: () -> Unit
) {
    if (isNotEmpty) {
        IconButton(onClick = { onClearQuery() }) {
            Icon(
                imageVector = Icons.Default.Clear,
                contentDescription = stringResource(id = R.string.clear_content_description),
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ClearIconPreview() {
    DriveWayTheme {
        ClearIcon(
            isNotEmpty = true,
            onClearQuery = {}
        )
    }
}
