package com.driveway.mobile.rentalapp.ui.components.sections

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Button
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
import com.driveway.mobile.rentalapp.data.network.dto.CreditCard
import com.driveway.mobile.rentalapp.ui.components.settings.PaymentCardItem
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.viewmodel.TransactionsViewModel

@Composable
fun CreditCardSelector(
    cards: List<CreditCard>,
    viewModel: TransactionsViewModel,
    onCardSelected: (CreditCard) -> Unit,
    onAddCardClicked: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (cards.isEmpty()) {
            Text(
                text = stringResource(id = R.string.no_cards_available),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(16.dp)
            )

            Button(
                onClick = onAddCardClicked,
                modifier = Modifier.padding(16.dp)
            ) {
                Text(text = stringResource(id = R.string.add_credit_card))
            }

            return@Column
        }

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(cards.size) { index ->
                val card = cards[index]

                Box(
                    modifier = Modifier
                        .width(300.dp)
                        .clickable { onCardSelected(card) }
                        .animateContentSize()
                ) {
                    PaymentCardItem(
                        card = card,
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CreditCardSelectorPreview() {
    DriveWayTheme {
        CreditCardSelector(
            cards = PreviewData.getSampleCreditCardList(),
            onCardSelected = {},
            onAddCardClicked = {},
            viewModel = remember { TransactionsViewModel() }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CreditCardSelectorEmptyPreview() {
    DriveWayTheme {
        CreditCardSelector(
            cards = emptyList(),
            onCardSelected = {},
            onAddCardClicked = {},
            viewModel = remember { TransactionsViewModel() }
        )
    }
}
