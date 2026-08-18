package com.driveway.mobile.rentalapp.ui.components.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun BottomBarWithNav(
    navController: NavController,
    previewActivePage: String? = null
) {
    val currentRoute =
        navController.currentBackStackEntryAsState().value?.destination?.route ?: "home"

    val activePage = previewActivePage ?: when (currentRoute) {
        "home" -> "Home"
        "notifications" -> "Notifications"
        "localisation" -> "Localisation"
        "profile" -> "Profile"
        else -> null
    }

    BottomBar(
        onHomeClick = { navController.navigate("home") },
        onNotificationsClick = { navController.navigate("notifications") },
        onLocationClick = { navController.navigate("localisation") },
        onProfileClick = { navController.navigate("profile") },
        activePage = activePage
    )
}
