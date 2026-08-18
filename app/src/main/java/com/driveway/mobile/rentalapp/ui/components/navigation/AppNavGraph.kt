package com.driveway.mobile.rentalapp.ui.components.navigation

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Brightness6
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.core.net.toUri
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.enums.NotificationType
import com.driveway.mobile.rentalapp.data.location.LocationHelper
import com.driveway.mobile.rentalapp.data.model.Notification
import com.driveway.mobile.rentalapp.data.model.SettingItem
import com.driveway.mobile.rentalapp.data.network.RetrofitInstance.authApi
import com.driveway.mobile.rentalapp.data.network.dto.LoginRequest
import com.driveway.mobile.rentalapp.data.network.viewmodel.AuthViewModel
import com.driveway.mobile.rentalapp.data.network.viewmodel.AuthViewModelFactory
import com.driveway.mobile.rentalapp.data.preferences.UserPreferences
import com.driveway.mobile.rentalapp.ui.screens.ActiveRentalScreen
import com.driveway.mobile.rentalapp.ui.screens.AddCreditCardScreen
import com.driveway.mobile.rentalapp.ui.screens.AllBrandsScreen
import com.driveway.mobile.rentalapp.ui.screens.AllCarsScreen
import com.driveway.mobile.rentalapp.ui.screens.BrandCarsScreen
import com.driveway.mobile.rentalapp.ui.screens.ChangePasswordScreen
import com.driveway.mobile.rentalapp.ui.screens.CreditCardScreen
import com.driveway.mobile.rentalapp.ui.screens.FilterCarsScreen
import com.driveway.mobile.rentalapp.ui.screens.HomeScreen
import com.driveway.mobile.rentalapp.ui.screens.LoadingScreen
import com.driveway.mobile.rentalapp.ui.screens.LocalisationScreen
import com.driveway.mobile.rentalapp.ui.screens.LoginScreen
import com.driveway.mobile.rentalapp.ui.screens.NotificationSettingsScreen
import com.driveway.mobile.rentalapp.ui.screens.NotificationsScreenWithData
import com.driveway.mobile.rentalapp.ui.screens.ProfileInfoScreen
import com.driveway.mobile.rentalapp.ui.screens.ProfileScreen
import com.driveway.mobile.rentalapp.ui.screens.RegistrationScreen
import com.driveway.mobile.rentalapp.ui.screens.RentalHistoryScreen
import com.driveway.mobile.rentalapp.ui.screens.ReturnLocationsListScreen
import com.driveway.mobile.rentalapp.ui.screens.SearchResultScreen
import com.driveway.mobile.rentalapp.ui.screens.SelectionScreen
import com.driveway.mobile.rentalapp.ui.screens.SettingsScreen
import com.driveway.mobile.rentalapp.ui.screens.VehicleCardScreen
import com.driveway.mobile.rentalapp.ui.screens.WelcomeScreen
import com.driveway.mobile.rentalapp.utils.NotificationUtils
import com.driveway.mobile.rentalapp.viewmodel.AddCreditCardViewModel
import com.driveway.mobile.rentalapp.viewmodel.AllBrandsViewModel
import com.driveway.mobile.rentalapp.viewmodel.AllCarsViewModel
import com.driveway.mobile.rentalapp.viewmodel.BrandCarsViewModel
import com.driveway.mobile.rentalapp.viewmodel.ChangePasswordViewModel
import com.driveway.mobile.rentalapp.viewmodel.CreditCardViewModel
import com.driveway.mobile.rentalapp.viewmodel.HomeViewModel
import com.driveway.mobile.rentalapp.viewmodel.LocalisationViewModel
import com.driveway.mobile.rentalapp.viewmodel.NotificationViewModel
import com.driveway.mobile.rentalapp.viewmodel.PickupLocationsViewModel
import com.driveway.mobile.rentalapp.viewmodel.ProfileViewModel
import com.driveway.mobile.rentalapp.viewmodel.RegistrationViewModel
import com.driveway.mobile.rentalapp.viewmodel.RentalHistoryViewModel
import com.driveway.mobile.rentalapp.viewmodel.TransactionsViewModel
import kotlinx.coroutines.launch

@Composable
fun AppNavGraph(
    context: Context = LocalContext.current,
    userPreferences: UserPreferences = remember { UserPreferences(context) }
) {
    val scope = rememberCoroutineScope()
    val navController = rememberNavController()

    val authViewModel: AuthViewModel = viewModel(
        factory = AuthViewModelFactory(userPreferences)
    )

    val customerId by authViewModel.customerId.collectAsState()
    val authState by authViewModel.authState.collectAsState()

    LaunchedEffect(authState) {
        when (authState) {
            null -> {
                navController.navigate("loading") {
                    popUpTo(navController.graph.startDestinationId) { inclusive = true }
                }
            }

            false -> {
                navController.navigate("welcome") {
                    popUpTo(navController.graph.startDestinationId) { inclusive = true }
                }
            }

            true -> {
                navController.navigate("home") {
                    popUpTo(navController.graph.startDestinationId) { inclusive = true }
                }
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = "loading"
    ) {
        composable("loading") {
            LoadingScreen()
        }

        composable("welcome") {
            WelcomeScreen(
                onLoginClick = { navController.navigate("login") },
                onRegisterClick = { navController.navigate("register") }
            )
        }

        composable("register") {
            val viewModel: RegistrationViewModel = viewModel()

            val isLoading = viewModel.isLoading
            LocalLifecycleOwner.current

            LaunchedEffect(Unit) {
                viewModel.registrationSuccess.collect { success ->
                    if (success) {
                        navController.navigate("login") {
                            popUpTo("register") { inclusive = true }
                        }
                    }
                }
            }

            RegistrationScreen(
                isLoading = isLoading,
                onSubmit = { input ->
                    viewModel.register(input, context)
                }
            )
        }

        composable("login") {
            val coroutineScope = rememberCoroutineScope()

            var isLoading by remember { mutableStateOf(false) }

            fun showLoginError() {
                Toast.makeText(
                    context,
                    context.getString(R.string.error_login_failed),
                    Toast.LENGTH_SHORT
                ).show()
            }

            LoginScreen(
                isLoading = isLoading,
                onLoginClicked = { email, password ->
                    isLoading = true

                    coroutineScope.launch {
                        try {
                            val response = authApi.login(LoginRequest(email, password))

                            if (response.isSuccessful) {
                                response.body()?.let { body ->
                                    if (body.accessToken.isNotEmpty() && body.refreshToken.isNotEmpty()) {
                                        val accessToken = body.accessToken
                                        val refreshToken = body.refreshToken
                                        val customerIdRes = body.customerId ?: 0

                                        userPreferences.saveJwtToken(accessToken)
                                        userPreferences.saveRefreshToken(refreshToken)
                                        userPreferences.login(email, customerIdRes)

                                        navController.navigate("home") {
                                            popUpTo("login") { inclusive = true }
                                        }
                                    } else {
                                        showLoginError()
                                    }
                                } ?: showLoginError()
                            } else {
                                showLoginError()
                            }
                        } catch (e: Exception) {
                            Log.e("LoginError", "Login failed", e)
                            showLoginError()
                        } finally {
                            isLoading = false
                        }
                    }
                }
            )
        }

        composable("home") {
            val homeViewModel: HomeViewModel = viewModel()
            val profileViewModel: ProfileViewModel = viewModel()

            customerId?.let { id ->
                LaunchedEffect(id) {
                    profileViewModel.loadCustomer(id)
                }

                HomeScreen(
                    navController = navController,
                    customerId = id,
                    onShowAllBrandsClick = { navController.navigate("all_brands") },
                    onBrandClick = { brand -> navController.navigate("brandCarSelect/${brand.brandName}") },
                    onShowAllCarsClick = { navController.navigate("all_cars") },
                    onCarClick = { vehicle -> navController.navigate("vehicle_details/${vehicle.vehicleId}") },
                    onActiveRentalClick = {
                        navController.navigate("active_rental/$customerId")
                    },
                    onUnlockVehicleClick = { vehicleId ->
                        navController.navigate("vehicle_details/$vehicleId?isLocked=true") {
                            popUpTo("home") { inclusive = false }
                            launchSingleTop = true
                        }
                    },
                    onSearchResultsClick = { query ->
                        navController.navigate("searchResults/${Uri.encode(query)}")
                    },
                    viewModel = homeViewModel
                )
            }
        }

        composable("notifications") {
            val notificationViewModel: NotificationViewModel = viewModel()

            NotificationsScreenWithData(
                navController = navController,
                notificationViewModel = notificationViewModel
            )
        }

        composable("localisation") {
            val localisationViewModel: LocalisationViewModel = viewModel()

            LocalisationScreen(
                navController = navController,
                previewActivePage = "localisation",
                viewModel = localisationViewModel,
                onVehicleClick = { vehicle ->
                    navController.navigate("vehicle_details/${vehicle.vehicleId}")
                },
                onConfirm = {
                    navController.navigate("filter_cars")
                },
                onSelectClick = { vehicle ->
                    navController.navigate("vehicle_details/${vehicle.vehicleId}?showCardSelector=true")

                }
            )
        }

        composable("profile") {
            val profileViewModel: ProfileViewModel = viewModel()

            val customer by profileViewModel.customer.collectAsState()

            customerId?.let {
                LaunchedEffect(it) {
                    profileViewModel.loadCustomer(it)
                }

                customer?.let { customerData ->
                    ProfileScreen(
                        customer = customerData,
                        navController = navController,
                        onDataClick = { navController.navigate("my_data_screen") },
                        onSettingsClick = { navController.navigate("settings") },
                        onServicesClick = { navController.navigate("services") },
                        onSupportClick = {
                            val intent = Intent(Intent.ACTION_SENDTO).apply {
                                data = "mailto:DriveWay@support.com".toUri()
                                putExtra(Intent.EXTRA_SUBJECT, "Support Request")
                                putExtra(Intent.EXTRA_TEXT, "Describe your issue here.")
                            }
                            context.startActivity(intent)
                        }
                    )
                } ?: LoadingScreen()
            } ?: LoadingScreen()
        }

        composable("filter_cars") { backStackEntry ->
            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry("localisation")
            }

            val localisationViewModel: LocalisationViewModel = viewModel(parentEntry)

            FilterCarsScreen(
                navController = navController,
                viewModel = localisationViewModel,
                onSelectCar = { vehicle -> navController.navigate("vehicle_details/${vehicle.vehicleId}") }
            )
        }

        composable(
            "searchResults/{query}",
            arguments = listOf(navArgument("query") { type = NavType.StringType })
        ) { backStackEntry ->
            val query = backStackEntry.arguments?.getString("query") ?: ""
            val homeViewModel: HomeViewModel = viewModel()

            SearchResultScreen(
                navController = navController,
                query = query,
                viewModel = homeViewModel,
                onClick = { vehicle -> navController.navigate("vehicle_details/${vehicle.vehicleId}") }
            )
        }

        composable("my_data_screen") {
            val profileViewModel: ProfileViewModel = viewModel()

            SettingsScreen(
                navController = navController,
                headerTitle = stringResource(R.string.my_data),
                settings = listOf(
                    SettingItem(
                        labelResId = R.string.my_data,
                        icon = Icons.Default.Person,
                        onClick = { navController.navigate("my_data") }
                    ),
                    SettingItem(
                        labelResId = R.string.change_password,
                        icon = Icons.Default.Lock,
                        onClick = { navController.navigate("change_password") }
                    ),
                    SettingItem(
                        labelResId = R.string.logout,
                        icon = Icons.AutoMirrored.Filled.ExitToApp,
                        onClick = {
                            scope.launch {
                                profileViewModel.logout()

                                Toast.makeText(
                                    context,
                                    context.getString(R.string.logged_out),
                                    Toast.LENGTH_SHORT
                                ).show()
                                navController.navigate("welcome") {
                                    popUpTo(navController.graph.startDestinationId) {
                                        inclusive = true
                                    }
                                }
                            }
                        }
                    )
                )
            )
        }

        composable("settings") {
            SettingsScreen(
                navController = navController,
                headerTitle = stringResource(R.string.settings),
                settings = listOf(
                    SettingItem(
                        labelResId = R.string.change_language,
                        icon = Icons.Default.Language,
                        onClick = { navController.navigate("language_settings") }
                    ),
                    SettingItem(
                        labelResId = R.string.change_theme,
                        icon = Icons.Default.Brightness6,
                        onClick = { navController.navigate("theme_settings") }
                    ),
                    SettingItem(
                        labelResId = R.string.notification_settings,
                        icon = Icons.Default.Notifications,
                        onClick = { navController.navigate("notification_settings") }
                    )
                )
            )
        }

        composable("notification_settings") {
            NotificationSettingsScreen(
                navController = navController,
                onOpenSettings = {
                    val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                        data = Uri.fromParts("package", context.packageName, null)
                    }
                    context.startActivity(intent)
                }
            )
        }

        composable("services") {
            SettingsScreen(
                navController = navController,
                headerTitle = stringResource(R.string.services),
                settings = listOf(
                    SettingItem(
                        labelResId = R.string.rental_history,
                        icon = Icons.Default.History,
                        onClick = { navController.navigate("rental_history") }
                    ),
                    SettingItem(
                        labelResId = R.string.payment_cards,
                        icon = Icons.Default.CreditCard,
                        onClick = { navController.navigate("credit_cards") }
                    )
                )
            )
        }

        composable("rental_history") {
            val rentalHistoryViewModel: RentalHistoryViewModel = viewModel()
            val transactions by rentalHistoryViewModel.transactions.collectAsState()

            LaunchedEffect(customerId) {
                customerId?.let { rentalHistoryViewModel.loadTransactions(it) }
            }

            if (transactions != null) {
                RentalHistoryScreen(
                    navController = navController,
                    transaction = transactions!!
                )
            } else {
                LoadingScreen()
            }
        }

        composable("credit_cards") {
            val creditCardViewModel: CreditCardViewModel = viewModel()
            val transactionsViewModel: TransactionsViewModel = viewModel()

            val cards by creditCardViewModel.creditCards.collectAsState()

            LaunchedEffect(customerId) {
                customerId?.let { creditCardViewModel.loadCreditCards(it) }
            }

            if (cards != null) {
                CreditCardScreen(
                    navController = navController,
                    card = cards!!,
                    onAddClick = { navController.navigate("add_credit_card") },
                    viewModel = transactionsViewModel
                )
            } else {
                LoadingScreen()
            }
        }

        composable("add_credit_card") {
            val profileViewModel: ProfileViewModel = viewModel()
            val addCreditCardViewModel: AddCreditCardViewModel = viewModel()

            val customer by profileViewModel.customer.collectAsState()

            LaunchedEffect(customerId) {
                customerId?.let { profileViewModel.loadCustomer(it) }
            }

            if (customer != null && customerId != null) {
                AddCreditCardScreen(
                    navController = navController,
                    viewModel = addCreditCardViewModel,
                    customerId = customerId!!
                )
            } else {
                LoadingScreen()
            }
        }


        composable("my_data") {
            val viewModel: ProfileViewModel = viewModel()
            val customer by viewModel.customer.collectAsState()

            LaunchedEffect(customerId) {
                customerId?.let { viewModel.loadCustomer(it) }
            }

            if (customer != null) {
                ProfileInfoScreen(
                    navController = navController,
                    customer = customer!!
                )
            } else {
                LoadingScreen()
            }
        }

        composable("change_password") {
            val changePasswordViewModel: ChangePasswordViewModel = viewModel()

            ChangePasswordScreen(
                navController = navController,
                viewModel = changePasswordViewModel
            )
        }

        composable("theme_settings") {
            val profileViewModel: ProfileViewModel = viewModel()

            SelectionScreen(
                headerTitle = stringResource(R.string.app_theme),
                title = stringResource(R.string.choose_theme),
                options = listOf(
                    Triple(stringResource(R.string.light_theme), "🌞", "light"),
                    Triple(stringResource(R.string.dark_theme), "🌙", "dark"),
                    Triple(stringResource(R.string.system_theme), "⚙️", "system")
                ),
                onOptionSelected = { selectedValue ->
                    profileViewModel.changeTheme(selectedValue)
                },
                navController = navController
            )
        }

        composable("language_settings") {
            SelectionScreen(
                headerTitle = stringResource(R.string.app_language),
                title = stringResource(R.string.choose_language),
                options = listOf(
                    Triple("Polski", "\uD83C\uDDF5\uD83C\uDDF1", "pl"),
                    Triple("English", "\uD83C\uDDEC\uD83C\uDDE7", "en")
                ),
                onOptionSelected = { langCode ->
                    scope.launch {
                        userPreferences.saveLanguage(langCode)

                        val activity = context as? Activity
                        activity?.recreate()
                    }
                },
                navController = navController
            )
        }

        composable("all_brands") {
            val allBrandsViewModel: AllBrandsViewModel = viewModel()

            AllBrandsScreen(
                navController = navController,
                viewModel = allBrandsViewModel,
                onBrandClick = { brand -> navController.navigate("brandCarSelect/${brand.brandName}") }
            )
        }

        composable("all_cars") {
            val allCarsViewModel: AllCarsViewModel = viewModel()

            AllCarsScreen(
                navController = navController,
                viewModel = allCarsViewModel,
                onCarClick = { vehicle -> navController.navigate("vehicle_details/${vehicle.vehicleId}") }
            )
        }

        composable(
            route = "vehicle_details/{vehicleId}?isLocked={isLocked}&showCardSelector={showCardSelector}",
            arguments = listOf(
                navArgument("vehicleId") { type = NavType.IntType },
                navArgument("isLocked") {
                    type = NavType.BoolType
                    defaultValue = false
                },
                navArgument("showCardSelector") {
                    type = NavType.BoolType
                    defaultValue = false
                }
            )
        ) { backStackEntry ->
            val transactionsViewModel: TransactionsViewModel = viewModel()
            val notificationViewModel: NotificationViewModel = viewModel()

            val vehicleId = backStackEntry.arguments?.getInt("vehicleId") ?: return@composable
            val isLocked = backStackEntry.arguments?.getBoolean("isLocked") ?: false
            val showCardSelector = backStackEntry.arguments?.getBoolean("showCardSelector") ?: false

            val transactionId by transactionsViewModel.transactionId.collectAsState()
            val vehicle by transactionsViewModel.vehicleState.collectAsState()
            val cards by transactionsViewModel.cards.collectAsState()

            LaunchedEffect(vehicleId) {
                transactionsViewModel.loadVehicleById(vehicleId)
            }

            LaunchedEffect(customerId) {
                transactionsViewModel.loadCreditCards(customerId)
                transactionsViewModel.loadLatestTransaction(customerId)
            }

            vehicle?.let { vehicleRes ->
                customerId?.let { customerId ->
                    VehicleCardScreen(
                        vehicle = vehicleRes,
                        card = cards,
                        isInitiallyLocked = isLocked,
                        isCardSelectorInitially = showCardSelector,
                        onBackPressed = {
                            navController.popBackStack()
                        },
                        onCardSelected = { selectedCard ->
                            if (!vehicleRes.locked) {
                                transactionsViewModel.addPreReservation(
                                    cardId = selectedCard.cardId,
                                    vehicleId = vehicleRes.vehicleId,
                                    customerId = customerId
                                ) { transactionId ->
                                    transactionId?.let { id ->
                                        transactionsViewModel.setTransactionId(id)
                                        Toast.makeText(
                                            context,
                                            context.getString(R.string.reserved_for_10_min_title),
                                            Toast.LENGTH_LONG
                                        ).show()

                                        val notification = Notification(
                                            title = context.getString(R.string.reserved_for_10_min_title),
                                            message = context.getString(R.string.reserved_for_10_min_message),
                                            timestamp = System.currentTimeMillis(),
                                            type = NotificationType.INFO
                                        )

                                        notificationViewModel.addNotification(notification)
                                        NotificationUtils.showNotification(
                                            context = context,
                                            title = notification.title,
                                            message = notification.message
                                        )
                                    } ?: run {
                                        val notification = Notification(
                                            title = context.getString(R.string.reservation_error_title),
                                            message = context.getString(R.string.reservation_error_message),
                                            timestamp = System.currentTimeMillis(),
                                            type = NotificationType.WARNING
                                        )

                                        notificationViewModel.addNotification(notification)
                                        NotificationUtils.showNotification(
                                            context = context,
                                            title = notification.title,
                                            message = notification.message
                                        )
                                    }
                                }
                            } else {
                                Toast.makeText(
                                    context,
                                    context.getString(R.string.vehicle_already_reserved),
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                        onConfirmReservation = { userLocation ->
                            if (transactionId != null) {
                                transactionsViewModel.confirmUserReservation(
                                    transactionId = transactionId!!,
                                    userLocation = userLocation
                                ) { result ->
                                    result.onSuccess { transaction ->
                                        Toast.makeText(
                                            context,
                                            context.getString(R.string.reservation_confirmed_title),
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        val notification = Notification(
                                            title = context.getString(R.string.reservation_confirmed_title),
                                            message = context.getString(R.string.reservation_confirmed_message),
                                            timestamp = System.currentTimeMillis(),
                                            type = NotificationType.SUCCESS
                                        )

                                        notificationViewModel.addNotification(notification)
                                        NotificationUtils.showNotification(
                                            context = context,
                                            title = notification.title,
                                            message = notification.message
                                        )

                                        transactionsViewModel.setCurrentTransaction(transaction)

                                        navController.navigate("active_rental/${customerId}") {
                                            popUpTo("home") { inclusive = true }
                                        }
                                    }.onFailure {
                                        Toast.makeText(
                                            context,
                                            context.getString(R.string.reservation_confirmation_error),
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        val notification = Notification(
                                            title = context.getString(R.string.reservation_error_title),
                                            message = context.getString(R.string.reservation_error_message),
                                            timestamp = System.currentTimeMillis(),
                                            type = NotificationType.WARNING
                                        )

                                        notificationViewModel.addNotification(notification)
                                        NotificationUtils.showNotification(
                                            context = context,
                                            title = notification.title,
                                            message = notification.message
                                        )
                                    }
                                }
                            } else {
                                Toast.makeText(
                                    context,
                                    context.getString(R.string.try_reserve_again),
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                        onAddCardClicked = { navController.navigate("add_credit_card") },
                        viewModel = transactionsViewModel
                    )
                } ?: LoadingScreen()
            } ?: LoadingScreen()
        }

        composable(
            route = "active_rental/{customerId}",
            arguments = listOf(navArgument("customerId") { type = NavType.IntType })
        ) {
            val transactionsViewModel: TransactionsViewModel = viewModel()
            val notificationViewModel: NotificationViewModel = viewModel()

            LaunchedEffect(customerId) {
                transactionsViewModel.loadLatestTransaction(customerId)
            }

            val confirmedTransaction by transactionsViewModel.confirmedTransaction.collectAsState()

            confirmedTransaction?.let { transaction ->

                ActiveRentalScreen(
                    transaction = transaction,
                    viewModel = transactionsViewModel,
                    onBackPressed = {
                        navController.navigate("home") {
                            popUpTo(0) { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    onEndRental = {
                        scope.launch {
                            val locationHelper = LocationHelper(context)
                            val userLocation = locationHelper.getCurrentLocation()

                            userLocation?.let {
                                transactionsViewModel.completeRental(
                                    transaction.transactionId!!,
                                    it
                                )
                            } ?: run {
                                Toast.makeText(
                                    context,
                                    context.getString(R.string.location_unavailable_message),
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    },
                    onMapClick = { navController.navigate("returnLocations") }
                )
            } ?: LoadingScreen()

            LaunchedEffect(Unit) {
                transactionsViewModel.endRentalResult.collect { result ->
                    if (result.isSuccess) {
                        val notification = Notification(
                            title = context.getString(R.string.compite_title),
                            message = context.getString(R.string.compite_message),
                            timestamp = System.currentTimeMillis(),
                            type = NotificationType.SUCCESS
                        )
                        notificationViewModel.addNotification(notification)
                        NotificationUtils.showNotification(
                            context = context,
                            title = notification.title,
                            message = notification.message
                        )
                        Toast.makeText(context, notification.title, Toast.LENGTH_SHORT).show()

                        navController.navigate("home") {
                            popUpTo(navController.graph.startDestinationId) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    } else {
                        Toast.makeText(
                            context,
                            context.getString(R.string.error_end_rental),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        }

        composable("returnLocations") {
            val pickupViewModel: PickupLocationsViewModel = viewModel()

            val locations by pickupViewModel.locations.collectAsState()

            ReturnLocationsListScreen(
                navController = navController,
                headerTitle = stringResource(R.string.return_locations),
                locations = locations,
                viewModel = pickupViewModel
            )
        }

        composable(
            route = "brandCarSelect/{selectedBrand}",
            arguments = listOf(navArgument("selectedBrand") {
                type = NavType.StringType
                nullable = true
            })
        ) { backStackEntry ->
            val brandCarsViewModel: BrandCarsViewModel = viewModel()
            val selectedBrand = backStackEntry.arguments?.getString("selectedBrand")

            LaunchedEffect(selectedBrand) {
                brandCarsViewModel.setSelectedBrand(selectedBrand)
            }

            BrandCarsScreen(
                navController = navController,
                viewModel = brandCarsViewModel,
                selectedBrand = selectedBrand,
                onCarClick = { vehicle -> navController.navigate("vehicle_details/${vehicle.vehicleId}") }
            )
        }
    }
}
