package com.driveway.mobile.rentalapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.dto.CreditCard
import com.driveway.mobile.rentalapp.ui.components.navigation.HeaderWithBackButton
import com.driveway.mobile.rentalapp.ui.components.settings.AddButton
import com.driveway.mobile.rentalapp.ui.components.settings.PaymentCardItem
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.viewmodel.TransactionsViewModel

@Composable
fun CreditCardScreen(
    navController: NavController,
    card: List<CreditCard>,
    onAddClick: () -> Unit,
    viewModel: TransactionsViewModel
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                HeaderWithBackButton(
                    title = stringResource(R.string.my_cards_title),
                    navController = navController
                )

                Spacer(modifier = Modifier.height(8.dp))

                if (card.isEmpty()) {
                    Text(
                        text = stringResource(R.string.no_cards),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(16.dp)
                    )
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(card) { card ->
                            PaymentCardItem(card, viewModel)
                        }
                    }
                }
            }

            AddButton(
                onClick = onAddClick,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CardListScreenPreview() {
    DriveWayTheme {
        CreditCardScreen(
            navController = rememberNavController(),
            card = PreviewData.getSampleCreditCardList(),
            onAddClick = {},
            viewModel = remember { TransactionsViewModel() }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CardListScreenEmptyPreview() {
    DriveWayTheme {
        CreditCardScreen(
            navController = rememberNavController(),
            card = emptyList(),
            onAddClick = {},
            viewModel = remember { TransactionsViewModel() }
        )
    }
}
