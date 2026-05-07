package com.unilibre.app_clima_raul.data.model

import com.google.gson.annotations.SerializedName

/**
 * Modelo de datos para la respuesta de la API de clima.
 * Representa la estructura JSON de OpenWeatherMap.
 */
data class WeatherResponse(
    val main: Main,
    val weather: List<Weather>,
    val wind: Wind,
    val name: String // Ciudad
)

data class Main(
    val temp: Double,
    val humidity: Int
)

data class Weather(
    val description: String,
    val icon: String
)

data class Wind(
    val speed: Double
)
