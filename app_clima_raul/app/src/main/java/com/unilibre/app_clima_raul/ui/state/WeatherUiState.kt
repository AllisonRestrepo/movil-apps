package com.unilibre.app_clima_raul.ui.state

import com.unilibre.app_clima_raul.data.model.WeatherResponse

/**
 * Sealed class que representa los diferentes estados de la UI.
 * Un 'sealed class' es una clase restringida que define un conjunto fijo de subclases.
 * Es ideal para manejar estados Loading, Success y Error.
 */
sealed class WeatherUiState {
    object Loading : WeatherUiState()
    data class Success(val weather: WeatherResponse) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
    object Idle : WeatherUiState() // Estado inicial antes de buscar
}
