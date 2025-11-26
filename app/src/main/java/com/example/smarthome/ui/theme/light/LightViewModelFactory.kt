package com.example.smarthome.ui.theme.light

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.smarthome.data.LightRepository

class LightViewModelFactory(
    private val repository: LightRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LightViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LightViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
