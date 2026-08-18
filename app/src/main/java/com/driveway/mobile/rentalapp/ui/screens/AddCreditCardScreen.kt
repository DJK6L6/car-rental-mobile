package com.driveway.mobile.rentalapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.ui.components.navigation.HeaderWithBackButton
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.utils.CreditCardUtils
import com.driveway.mobile.rentalapp.viewmodel.AddCreditCardViewModel

@Composable
fun AddCreditCardScreen(
    navController: NavController,
    viewModel: AddCreditCardViewModel,
    customerId: Int
) {
    val context = LocalContext.current

    val cardNumber by viewModel.cardNumber.collectAsState()
    val expiryDate by viewModel.expiryDate.collectAsState()
    val cvv by viewModel.cvv.collectAsState()

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HeaderWithBackButton(
                title = stringResource(R.string.add_credit_card),
                navController = navController
            )

            OutlinedTextField(
                value = CreditCardUtils.formatCardNumberWithSpacesAndPlaceholder(cardNumber),
                onValueChange = viewModel::onCardNumberChange,
                label = { Text(stringResource(R.string.card_number)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            OutlinedTextField(
                value = CreditCardUtils.formatExpiryWithPlaceholder(expiryDate),
                onValueChange = viewModel::onExpiryDateChange,
                label = { Text(stringResource(R.string.expiry_date)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            OutlinedTextField(
                value = cvv,
                onValueChange = viewModel::onCvvChange,
                label = { Text(stringResource(R.string.cvv)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
            )

            Button(
                onClick = {
                    viewModel.onSaveClick(
                        context = context,
                        customerId = customerId
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp)
                    .height(48.dp)
            ) {
                Text(text = stringResource(R.string.save))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddCreditCardScreenPreview() {
    DriveWayTheme {
        AddCreditCardScreen(
            navController = rememberNavController(),
            viewModel = remember { AddCreditCardViewModel() },
            customerId = 1
        )
    }
}
