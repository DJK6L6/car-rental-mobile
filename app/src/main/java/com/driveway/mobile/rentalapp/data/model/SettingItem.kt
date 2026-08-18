package com.driveway.mobile.rentalapp.data.model

import androidx.compose.ui.graphics.vector.ImageVector

data class SettingItem(
    val labelResId: Int,
    val icon: ImageVector,
    val onClick: () -> Unit
)
