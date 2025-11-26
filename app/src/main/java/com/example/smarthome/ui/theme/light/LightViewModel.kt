package com.example.smarthome.ui.theme.light


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarthome.data.LightRepository
import com.example.smarthome.data.local.LightEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay

class LightViewModel(private val repository: LightRepository) : ViewModel() {

    private val _lights = MutableStateFlow<List<LightEntity>>(emptyList())
    val lights: StateFlow<List<LightEntity>> = _lights

    val lightSummaries = repository.getLightSummaries()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    init {
        observeLightsFromDB()
        startGlobalTimer()
    }

    /** ================================================
     *  Escuchar cambios EN VIVO desde Room
     * ================================================ */
    private fun observeLightsFromDB() {
        viewModelScope.launch {
            repository.getAllLightsFlow().collect { list ->
                _lights.value = list
            }
        }
    }

    fun addLight(name: String, isOn: Boolean, timeOn: Long) {
        viewModelScope.launch {
            repository.insertLight(
                LightEntity(
                    name = name,
                    isOn = isOn,
                    timeOn = timeOn,
                    turnedOnTimestamp = if (isOn) System.currentTimeMillis() else null
                )
            )
        }
    }


    fun deleteLight(light: LightEntity) {
        viewModelScope.launch {
            repository.deleteLight(light)
        }
    }

    /** ================================================
     *  Encender / Apagar luz
     * ================================================ */
    fun toggleLight(light: LightEntity) {
        viewModelScope.launch {

            val now = System.currentTimeMillis()

            val updated = if (!light.isOn) {
                // ENCENDIENDO
                light.copy(
                    isOn = true,
                    turnedOnTimestamp = now,
                    timeOn = 0L,        // 🔥 Reiniciar contador al encender
                    runtimeTick = 0L
                )
            } else {
                // APAGANDO
                light.copy(
                    isOn = false,
                    turnedOnTimestamp = null,
                    timeOn = 0L,        // 🔥 Reiniciar cuando se apaga
                    runtimeTick = 0L
                )
            }

            repository.updateLight(updated)
        }
    }

    /** ================================================
     *  Timer global que solo ACTUALIZA EL runtimeTick
     * ================================================ */
    private fun startGlobalTimer() {
        viewModelScope.launch {
            while (true) {
                delay(1000)
                val now = System.currentTimeMillis()

                // 🔥 NO tocamos Room, solo actualizamos la copia local en memoria
                _lights.value = _lights.value.map { light ->
                    if (light.isOn && light.turnedOnTimestamp != null) {
                        light.copy(
                            runtimeTick = (now - light.turnedOnTimestamp) / 1000
                        )
                    } else {
                        light.copy(runtimeTick = 0L)
                    }
                }
            }
        }
    }
}

