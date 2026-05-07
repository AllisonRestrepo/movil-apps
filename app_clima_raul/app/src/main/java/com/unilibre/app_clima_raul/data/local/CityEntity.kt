package com.unilibre.app_clima_raul.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad de Room para persistir el historial de ciudades buscadas.
 */
@Entity(tableName = "search_history")
data class CityEntity(
    @PrimaryKey val cityName: String,
    val timestamp: Long = System.currentTimeMillis()
)
