package com.unilibre.app_clima_raul.data.repository

import com.unilibre.app_clima_raul.data.local.CityDao
import com.unilibre.app_clima_raul.data.local.CityEntity
import com.unilibre.app_clima_raul.data.model.WeatherResponse
import com.unilibre.app_clima_raul.data.remote.WeatherApiService
import kotlinx.coroutines.flow.Flow

/**
 * El Repositorio es una capa de abstracción que decide de dónde obtener los datos.
 * Actúa como mediador entre la API (Retrofit) y la base de datos local (Room).
 */
class WeatherRepository(
    private val apiService: WeatherApiService,
    private val cityDao: CityDao
) {
    private val apiKey = "0ce47231cdfbc73f940ff03328507a4d"

    suspend fun getWeather(city: String): WeatherResponse {
        val response = apiService.getWeather(city, apiKey)
        // Si la petición es exitosa, guardamos la ciudad en el historial
        cityDao.insertCity(CityEntity(city))
        return response
    }

    fun getRecentCities(): Flow<List<CityEntity>> = cityDao.getRecentCities()
}
