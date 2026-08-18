package com.driveway.mobile.rentalapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.dto.Customer
import com.driveway.mobile.rentalapp.ui.components.info.InfoSection
import com.driveway.mobile.rentalapp.ui.components.navigation.HeaderWithBackButton
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun ProfileInfoScreen(
    navController: NavController,
    customer: Customer,
) {
    val dateOfBirth = customer.dateOfBirth
    val formattedDate = LocalDate.parse(dateOfBirth).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))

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
                title = stringResource(R.string.my_data),
                navController = navController
            )

            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                InfoSection(
                    titleRes = R.string.basic_info,
                    items = listOf(
                        R.string.first_name_label to customer.firstName,
                        R.string.last_name_label to customer.lastName,
                        R.string.birth_date_label to formattedDate
                    )
                )

                InfoSection(
                    titleRes = R.string.contact_info,
                    items = listOf(
                        R.string.email_label to customer.email,
                        R.string.phone_label to customer.phone,
                    )
                )

                InfoSection(
                    titleRes = R.string.my_address,
                    items = listOf(
                        R.string.address_label to customer.street,
                        R.string.city_label to customer.city,
                        R.string.postal_code_label to customer.postalCode,
                        R.string.province_label to customer.province,
                    )
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewProfileInfoScreen() {
    DriveWayTheme {
        ProfileInfoScreen(
            navController = rememberNavController(),
            customer = PreviewData.getSampleCustomer()
        )
    }
}
