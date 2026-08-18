package com.driveway.mobile.rentalapp.utils

import android.content.Context
import android.graphics.Canvas
import androidx.core.content.ContextCompat
import androidx.core.graphics.createBitmap
import com.google.android.gms.maps.model.BitmapDescriptor
import com.google.android.gms.maps.model.BitmapDescriptorFactory

object MapUtils {
    fun convertDrawableToIcon(context: Context, resId: Int, maxSizePx: Int): BitmapDescriptor {
        val drawable =
            ContextCompat.getDrawable(context, resId)
                ?: return BitmapDescriptorFactory.defaultMarker()

        val scale = maxSizePx.toFloat() / maxOf(drawable.intrinsicWidth, drawable.intrinsicHeight)

        val width = (drawable.intrinsicWidth * scale).toInt()
        val height = (drawable.intrinsicHeight * scale).toInt()

        drawable.setBounds(0, 0, width, height)

        val bitmap = createBitmap(width, height)
        val canvas = Canvas(bitmap)
        drawable.draw(canvas)

        return BitmapDescriptorFactory.fromBitmap(bitmap)
    }
}
