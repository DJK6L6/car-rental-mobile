package com.driveway.mobile.rentalapp.utils

import android.util.Log
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

object CreditCardUtils {
    fun detectCardType(cardNumber: String): String? {
        val sanitized = cardNumber.replace(" ", "")
        return when {
            sanitized.startsWith("4") && (sanitized.length == 13 || sanitized.length == 16) -> "Visa"
            sanitized.startsWith("5") && sanitized.length == 16 -> "Mastercard"
            sanitized.startsWith("34") || sanitized.startsWith("37") -> "American Express"
            else -> null
        }
    }

    fun formatCardNumberWithSpacesAndPlaceholder(digits: String): String {
        val padded = digits.padEnd(16, '_')
        return (0 until 4).joinToString(" ") { i ->
            padded.substring(i * 4, i * 4 + 4)
        }
    }

    fun formatExpiryWithPlaceholder(digits: String): String {
        val padded = digits.padEnd(4, '_')
        return "${padded.substring(0, 2)}/${padded.substring(2, 4)}"
    }

    fun formatExpiryToIsoDate(expiry: String): String? {
        return try {
            val sdf = SimpleDateFormat("MMyy", Locale.US)
            val date = sdf.parse(expiry) ?: return null

            val calendar = Calendar.getInstance().apply {
                time = date
                set(Calendar.DAY_OF_MONTH, getActualMaximum(Calendar.DAY_OF_MONTH))
            }

            val outputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            outputFormat.format(calendar.time)
        } catch (e: Exception) {
            Log.e("formatExpiry", "Invalid date format", e)
            null
        }
    }
}
