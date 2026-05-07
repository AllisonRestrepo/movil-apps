package com.unilibre.app_clima_raul.data.remote

import com.unilibre.app_clima_raul.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Interfaz de Retrofit para definir los puntos de enlace (endpoints) de la API de clima.
 * Retrofit es una librería para realizar peticiones HTTP de forma sencilla.
 */
interface WeatherApiService {
    @GET("weather")
    suspend fun getWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric",
        @Query("lang") lang: String = "es"
    ): WeatherResponse
}
