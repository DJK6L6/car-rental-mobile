package com.driveway.mobile.rentalapp.ui.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.location.LocationHelper
import com.driveway.mobile.rentalapp.data.location.UserLocation
import com.driveway.mobile.rentalapp.data.network.dto.CreditCard
import com.driveway.mobile.rentalapp.data.network.dto.Vehicle
import com.driveway.mobile.rentalapp.ui.components.sections.CreditCardSelector
import com.driveway.mobile.rentalapp.ui.components.vehiclecard.VehicleDetailsCard
import com.driveway.mobile.rentalapp.ui.components.vehiclecard.VehicleHeader
import com.driveway.mobile.rentalapp.ui.components.vehiclecard.VehicleLocationCard
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.utils.ResourceMapper
import com.driveway.mobile.rentalapp.viewmodel.TransactionsViewModel
import kotlinx.coroutines.launch

@Composable
fun VehicleCardScreen(
    vehicle: Vehicle,
    card: List<CreditCard>,
    onBackPressed: () -> Unit,
    onCardSelected: (CreditCard) -> Unit,
    onConfirmReservation: (UserLocation) -> Unit,
    isInitiallyLocked: Boolean = false,
    isCardSelectorInitially: Boolean = false,
    onAddCardClicked: () -> Unit,
    viewModel: TransactionsViewModel
) {
    val imageResId = ResourceMapper.getVehicleImageRes(vehicle)
    val colors = MaterialTheme.colorScheme
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    BackHandler(onBack = { onBackPressed() })

    var isLocked by remember { mutableStateOf(isInitiallyLocked) }
    var showCardSelector by remember { mutableStateOf(isCardSelectorInitially) }

    val buttonText =
        if (!isLocked) stringResource(R.string.select_vehicle) else stringResource(R.string.unlock_vehicle)

    val buttonContainerColor = if (!isLocked) colors.primary else colors.secondary

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .background(colors.background)
        ) {
            VehicleHeader(imageResId, vehicle, onBackPressed)

            VehicleDetailsCard(vehicle)

            VehicleLocationCard(vehicle, viewModel)
        }

        Button(
            onClick = {
                if (!isLocked) {
                    showCardSelector = true
                } else {
                    coroutineScope.launch {
                        val locationHelper = LocationHelper(context)
                        val userLocation = locationHelper.getCurrentLocation()

                        userLocation?.let {
                            onConfirmReservation(it)
                        } ?: run {
                            Toast.makeText(
                                context,
                                context.getString(R.string.location_unavailable_message),
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, bottom = 24.dp)
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = buttonContainerColor
            )
        ) {
            Text(
                text = buttonText,
                color = colors.onPrimary
            )
        }

        if (showCardSelector) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colors.scrim.copy(alpha = 0.5f))
                    .pointerInput(Unit) {
                        detectTapGestures(onTap = {
                            showCardSelector = false
                        })
                    }
            )
        }

        AnimatedVisibility(
            visible = showCardSelector,
            enter = fadeIn() + expandVertically(expandFrom = Alignment.Bottom),
            exit = fadeOut() + shrinkVertically(shrinkTowards = Alignment.Bottom),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .background(colors.surface)
                    .padding(vertical = 16.dp)
            ) {
                CreditCardSelector(
                    cards = card,
                    onCardSelected = { selectedCard ->
                        isLocked = true
                        showCardSelector = false
                        onCardSelected(selectedCard)
                    },
                    onAddCardClicked = onAddCardClicked,
                    viewModel = viewModel
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VehicleFlyerPreview() {
    DriveWayTheme {
        VehicleCardScreen(
            vehicle = PreviewData.getSampleVehicle(),
            onBackPressed = {},
            card = PreviewData.getSampleCreditCardList(),
            onCardSelected = {},
            onConfirmReservation = {},
            onAddCardClicked = {},
            viewModel = remember { TransactionsViewModel() }
        )
    }
}
