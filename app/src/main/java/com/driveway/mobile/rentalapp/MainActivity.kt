package com.driveway.mobile.rentalapp

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.driveway.mobile.rentalapp.data.network.RetrofitInstance
import com.driveway.mobile.rentalapp.data.preferences.UserPreferences
import com.driveway.mobile.rentalapp.ui.components.navigation.AppNavGraph
import com.driveway.mobile.rentalapp.ui.preview.PreviewData
import com.driveway.mobile.rentalapp.ui.screens.HomeScreen
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.utils.LocaleUtils
import com.driveway.mobile.rentalapp.viewmodel.HomeViewModel
import com.driveway.mobile.rentalapp.viewmodel.ProfileViewModel

class MainActivity : ComponentActivity() {

    private val profileViewModel: ProfileViewModel by viewModels()
    private lateinit var userPreferences: UserPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        userPreferences = UserPreferences(applicationContext)
        RetrofitInstance.init(applicationContext, userPreferences)

        enableEdgeToEdge()

        setContent {
            val theme by profileViewModel.themeFlow.collectAsState()

            val isDarkTheme = when (theme) {
                "light" -> false
                "dark" -> true
                else -> isSystemInDarkTheme()
            }

            DriveWayTheme(darkTheme = isDarkTheme) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavGraph(
                        userPreferences = userPreferences
                    )
                }
            }
        }
    }

    override fun attachBaseContext(newBase: Context) {
        val context = LocaleUtils.attachBaseContext(newBase)
        super.attachBaseContext(context)
    }
}


@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    DriveWayTheme {
        HomeScreen(
            navController = rememberNavController(),
            customerId = 1,
            onShowAllBrandsClick = {},
            onBrandClick = {},
            onShowAllCarsClick = {},
            onCarClick = {},
            onActiveRentalClick = {},
            onUnlockVehicleClick = {},
            onSearchResultsClick = {},
            viewModel = remember {
                HomeViewModel(
                    PreviewData.getSampleBrandsList(),
                    PreviewData.getSampleVehiclesList()
                )
            }
        )
    }
}
