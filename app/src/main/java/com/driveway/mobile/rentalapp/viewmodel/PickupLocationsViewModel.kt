package com.driveway.mobile.rentalapp.viewmodel

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.core.net.toUri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.driveway.mobile.rentalapp.data.network.RetrofitInstance
import com.driveway.mobile.rentalapp.data.network.dto.PickupLocation
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PickupLocationsViewModel : ViewModel() {

    private val _locations = MutableStateFlow<List<PickupLocation>>(emptyList())
    val locations: StateFlow<List<PickupLocation>> = _locations.asStateFlow()

    private val _event = MutableSharedFlow<Event>()
    val event = _event.asSharedFlow()

    sealed class Event {
        data object NoMapApp : Event()
    }

    init {
        fetchPickupLocations()
    }

    private fun fetchPickupLocations() {
        viewModelScope.launch {
            try {
                _locations.value = RetrofitInstance.pickupLocationApi.getAllPickupLocations()
            } catch (e: Exception) {
                Log.e("ReturnLocationsVM", "Error fetching return locations", e)
            }
        }
    }

    fun openReturnMap(location: PickupLocation, context: Context) {
        val gmmIntentUri =
            "geo:0,0?q=${location.latitude},${location.longitude}(${Uri.encode(location.street)})".toUri()
        val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(mapIntent)
        } catch (e: ActivityNotFoundException) {
            Log.e("openMap", "No map app found", e)
            viewModelScope.launch {
                _event.emit(Event.NoMapApp)
            }
        }
    }
}
