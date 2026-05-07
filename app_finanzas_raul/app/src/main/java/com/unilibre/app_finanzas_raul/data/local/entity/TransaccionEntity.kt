package com.unilibre.app_finanzas_raul.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room Entity que representa una transacción en la base de datos.
 * Room es una biblioteca de persistencia que proporciona una capa de abstracción sobre SQLite.
 */
@Entity(tableName = "transacciones")
data class TransaccionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val descripcion: String,
    val monto: Double,
    val tipo: String, // "Ingreso" o "Gasto"
    val categoria: String,
    val fecha: Long
)
