package com.driveway.mobile.rentalapp.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.ui.components.navigation.HeaderWithBackButton
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme

@Composable
fun SelectionScreen(
    headerTitle: String,
    title: String,
    options: List<Triple<String, String, String>>,
    onOptionSelected: (String) -> Unit,
    navController: NavController,
) {
    val context = LocalContext.current
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp),
        ) {
            HeaderWithBackButton(
                title = headerTitle,
                navController = navController
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )

            options.forEach { (label, icon, value) ->
                TextButton(
                    onClick = {
                        onOptionSelected(value)
                        Toast.makeText(
                            context,
                            context.getString(R.string.selection_made, label),
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            icon,
                            fontSize = 28.sp,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Text(
                            label,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SelectionPreview() {
    val languages = listOf(
        Triple("Polski", "\uD83C\uDDF5\uD83C\uDDF1", "pl"),
        Triple("English", "\uD83C\uDDEC\uD83C\uDDE7", "en"),
    )

    DriveWayTheme {
        SelectionScreen(
            headerTitle = stringResource(id = R.string.app_language),
            title = stringResource(id = R.string.choose_language),
            options = languages,
            onOptionSelected = {},
            navController = rememberNavController(),
        )
    }
}
