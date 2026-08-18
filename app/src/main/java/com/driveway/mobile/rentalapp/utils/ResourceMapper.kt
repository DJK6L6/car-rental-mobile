package com.driveway.mobile.rentalapp.utils

import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.dto.Brand
import com.driveway.mobile.rentalapp.data.network.dto.CreditCard
import com.driveway.mobile.rentalapp.data.network.dto.Vehicle

object ResourceMapper {
    fun getVehicleImageRes(vehicle: Vehicle): Int {
        return when (vehicle.classDetail.model.brand.brandName to vehicle.classDetail.model.modelName) {
            "Audi" to "A4" -> R.drawable.car_audi_a4
            "BMW" to "320i" -> R.drawable.car_bmw_320i
            "Ford" to "Focus" -> R.drawable.car_ford_focus
            "Ford" to "Mustang" -> R.drawable.car_ford_mustang
            "Toyota" to "Camry" -> R.drawable.car_toyota_camry
            "Toyota" to "Corolla" -> R.drawable.car_toyota_corolla
            else -> R.drawable.no_image
        }
    }

    fun getBrandLogoRes(brand: Brand): Int {
        return when (brand.brandName) {
            "Audi" -> R.drawable.logo_audi
            "BMW" -> R.drawable.logo_bmw
            "Ford" -> R.drawable.logo_ford
            "Toyota" -> R.drawable.logo_toyota
            "Mercedes" -> R.drawable.logo_mercedes
            else -> R.drawable.no_image
        }
    }

    fun getCardLogo(cardType: CreditCard): Int {
        return when (cardType.cardType.lowercase()) {
            "visa" -> R.drawable.card_visa
            "mastercard" -> R.drawable.card_mastercard
            "american express", "amex" -> R.drawable.card_amex
            else -> R.drawable.no_image
        }
    }
}