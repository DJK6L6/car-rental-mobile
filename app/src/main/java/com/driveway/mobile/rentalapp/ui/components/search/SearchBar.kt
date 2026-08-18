package com.driveway.mobile.rentalapp.ui.components.search

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme

@Composable
fun SearchBar(
    query: String,
    onQueryChanged: (String) -> Unit,
    onClearQuery: () -> Unit,
    onSearchClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme

    TextField(
        value = query,
        onValueChange = onQueryChanged,
        label = { Text(text = stringResource(id = R.string.search_label)) },
        placeholder = { Text(text = stringResource(id = R.string.search_placeholder)) },
        leadingIcon = { SearchIcon(onSearchClick) },
        trailingIcon = { ClearIcon(query.isNotEmpty(), onClearQuery) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(colors.surface, RoundedCornerShape(16.dp))
            .shadow(4.dp, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        singleLine = true
    )
}

@Preview(showBackground = true)
@Composable
fun SearchBarPreview() {
    DriveWayTheme {
        SearchBar(
            query = "Ford",
            onQueryChanged = {},
            onClearQuery = {},
            onSearchClick = {}
        )
    }
}
