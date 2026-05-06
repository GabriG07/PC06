package com.example.pc06

import android.graphics.Bitmap
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class AppViewModel : ViewModel() {

    // Foto
    var photoBitmap by mutableStateOf<Bitmap?>(null)
        private set

    // Localização
    var latitude by mutableStateOf<Double?>(null)
        private set

    var longitude by mutableStateOf<Double?>(null)
        private set

    var isLoadingLocation by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun setPhoto(bitmap: Bitmap) {
        photoBitmap = bitmap
    }

    fun setLocation(lat: Double, lon: Double) {
        latitude = lat
        longitude = lon
        isLoadingLocation = false
        errorMessage = null
    }

    fun setLoadingState(value: Boolean) {
        isLoadingLocation = value
    }

    fun setError(message: String) {
        errorMessage = message
        isLoadingLocation = false
    }
}
