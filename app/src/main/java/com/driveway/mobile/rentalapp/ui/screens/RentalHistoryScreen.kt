package com.driveway.mobile.rentalapp.ui.screens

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.dto.Transaction
import com.driveway.mobile.rentalapp.ui.components.navigation.HeaderWithBackButton
import com.driveway.mobile.rentalapp.ui.components.settings.HistoryCarItem
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme

@Composable
fun RentalHistoryScreen(
    navController: NavController,
    transaction: List<Transaction>
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            HeaderWithBackButton(
                title = stringResource(R.string.rental_history),
                navController = navController
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (transaction.isEmpty()) {
                Text(
                    text = stringResource(R.string.no_transactions),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(16.dp)
                )
            } else {
                LazyColumn {
                    items(transaction) { transaction ->
                        HistoryCarItem(transaction = transaction)
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RentalHistoryScreenPreview() {
    DriveWayTheme {
        RentalHistoryScreen(
            navController = rememberNavController(),
            transaction = PreviewData.getSampleTransactionList()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RentalHistoryScreenEmptyPreview() {
    DriveWayTheme {
        RentalHistoryScreen(
            navController = rememberNavController(),
            transaction = emptyList()
        )
    }
}
