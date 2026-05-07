package com.unilibre.app_finanzas_raul.domain.model

/**
 * Modelo de dominio para una transacción.
 * Clean Architecture: El dominio es independiente de las capas externas (Data/UI).
 */
data class Transaccion(
    val id: Int? = null,
    val descripcion: String,
    val monto: Double,
    val tipo: String,
    val categoria: String,
    val fecha: Long
)
