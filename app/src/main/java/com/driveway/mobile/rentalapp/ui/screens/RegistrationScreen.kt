package com.driveway.mobile.rentalapp.ui.screens

import android.app.DatePickerDialog
import android.util.Patterns
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.dto.CustomerInput
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import java.util.Calendar

@Composable
fun RegistrationScreen(
    isLoading: Boolean = false,
    onSubmit: (CustomerInput) -> Unit
) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var dateOfBirthDisplay by remember { mutableStateOf("") }
    var dateOfBirthSend by remember { mutableStateOf("") }
    var street by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var postalCode by remember { mutableStateOf("") }
    var province by remember { mutableStateOf("") }
    var drivingLicense by remember { mutableStateOf("") }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
            .imePadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo",
            modifier = Modifier
                .statusBarsPadding()
                .height(200.dp)
                .shadow(16.dp, shape = RoundedCornerShape(16.dp))
        )

        Text(
            text = stringResource(id = R.string.registration_title),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        CustomOutlinedTextField(firstName, { firstName = it }, R.string.first_name_label)

        CustomOutlinedTextField(lastName, { lastName = it }, R.string.last_name_label)

        CustomOutlinedTextField(email, { email = it }, R.string.email_label)

        CustomOutlinedTextField(
            password,
            { password = it },
            R.string.password_label,
            visualTransformation = PasswordVisualTransformation()
        )

        CustomOutlinedTextField(phone, { phone = it }, R.string.phone_label)

        CustomOutlinedTextField(
            value = dateOfBirthDisplay,
            onValueChange = { dateOfBirthDisplay = it },
            labelResId = R.string.date_of_birth_label,
            readOnly = true,
            trailingIcon = {
                IconButton(onClick = {
                    val calendar = Calendar.getInstance()
                    val year = calendar.get(Calendar.YEAR)
                    val month = calendar.get(Calendar.MONTH)
                    val day = calendar.get(Calendar.DAY_OF_MONTH)

                    DatePickerDialog(
                        context,
                        { _, selectedYear, selectedMonth, selectedDay ->
                            dateOfBirthDisplay = "%02d-%02d-%04d".format(
                                selectedDay,
                                selectedMonth + 1,
                                selectedYear
                            )

                            dateOfBirthSend = "%04d-%02d-%02d".format(
                                selectedYear,
                                selectedMonth + 1,
                                selectedDay
                            )

                        },
                        year, month, day
                    ).show()
                }) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = stringResource(id = R.string.select_date),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        )

        CustomOutlinedTextField(street, { street = it }, R.string.street_label)

        CustomOutlinedTextField(city, { city = it }, R.string.city_label)

        CustomOutlinedTextField(postalCode, { postalCode = it }, R.string.postal_code_label)

        CustomOutlinedTextField(province, { province = it }, R.string.province_label)

        CustomOutlinedTextField(
            drivingLicense,
            { drivingLicense = it },
            R.string.driving_license_label
        )
        Spacer(Modifier.height(8.dp))

        Button(
            onClick = {
                val isEmailValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()
                val isPasswordValid = password.length >= 10

                if (firstName.isNotBlank() &&
                    lastName.isNotBlank() &&
                    email.isNotBlank() &&
                    password.isNotBlank() &&
                    isEmailValid &&
                    isPasswordValid
                ) {
                    onSubmit(
                        CustomerInput(
                            firstName, lastName, email, password,
                            phone, dateOfBirthSend, street, city,
                            postalCode, province, drivingLicense
                        )
                    )
                } else {
                    val errorMessage = when {
                        firstName.isBlank() || lastName.isBlank() ||
                                email.isBlank() || password.isBlank() ->
                            context.getString(R.string.error_empty_fields)

                        !isEmailValid ->
                            context.getString(R.string.error_invalid_email)

                        !isPasswordValid ->
                            context.getString(R.string.error_short_password)

                        else -> context.getString(R.string.error_unknown)
                    }

                    Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()
                }
            },
            enabled = !isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .clip(RoundedCornerShape(25.dp))
                .shadow(4.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(24.dp),
                    strokeWidth = 2.dp
                )
            } else {
                Text(stringResource(R.string.register_button))
            }
        }
    }
}

@Composable
fun CustomOutlinedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    labelResId: Int,
    singleLine: Boolean = true,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    readOnly: Boolean = false,
    trailingIcon: @Composable (() -> Unit)? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(stringResource(labelResId)) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = singleLine,
        visualTransformation = visualTransformation,
        readOnly = readOnly,
        trailingIcon = trailingIcon
    )
}

@Preview(showBackground = true)
@Composable
fun RegistrationScreenPreview() {
    DriveWayTheme {
        RegistrationScreen(
            isLoading = true,
            onSubmit = {}
        )
    }
}
