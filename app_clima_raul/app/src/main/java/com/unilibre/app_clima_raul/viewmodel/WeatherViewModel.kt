package com.unilibre.app_clima_raul.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.unilibre.app_clima_raul.data.repository.WeatherRepository
import com.unilibre.app_clima_raul.ui.state.WeatherUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * El ViewModel es el corazón de la arquitectura MVVM.
 * Se encarga de gestionar los datos de la UI y de comunicarse con el Repositorio.
 * Sobrevive a cambios de configuración (como rotar la pantalla).
 */
class WeatherViewModel(private val repository: WeatherRepository) : ViewModel() {

    // MutableStateFlow para manejar el estado interno de la UI
    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Idle)
    
    // StateFlow expuesto a la UI (lectura únicamente)
    // StateFlow es un flujo de datos que siempre emite el último valor a sus recolectores.
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    // Flujo de ciudades recientes desde el repositorio
    val recentCities = repository.getRecentCities().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    /**
     * Función para obtener el clima de una ciudad.
     * Usa viewModelScope.launch para ejecutar la corrutina en el hilo adecuado.
     */
    fun getWeather(city: String) {
        if (city.isBlank()) return

        viewModelScope.launch {
            _uiState.value = WeatherUiState.Loading
            try {
                val result = repository.getWeather(city)
                _uiState.value = WeatherUiState.Success(result)
            } catch (e: Exception) {
                _uiState.value = WeatherUiState.Error("No se pudo obtener el clima: ${e.message}")
            }
        }
    }
}

/**
 * Factory para instanciar el ViewModel con sus dependencias.
 */
class WeatherViewModelFactory(private val repository: WeatherRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(WeatherViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return WeatherViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
