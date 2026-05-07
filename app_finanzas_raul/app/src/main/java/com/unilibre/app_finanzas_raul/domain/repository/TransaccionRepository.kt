package com.unilibre.app_finanzas_raul.domain.repository

import com.unilibre.app_finanzas_raul.domain.model.Transaccion
import kotlinx.coroutines.flow.Flow

/**
 * Interfaz del Repositorio de Transacciones.
 * Repository Pattern: Define las operaciones de datos de forma abstracta para el dominio.
 */
interface TransaccionRepository {
    fun obtenerTodas(): Flow<List<Transaccion>>
    fun obtenerIngresos(): Flow<List<Transaccion>>
    fun obtenerGastos(): Flow<List<Transaccion>>
    fun obtenerTotalIngresos(): Flow<Double>
    fun obtenerTotalGastos(): Flow<Double>
    suspend fun insertar(transaccion: Transaccion)
    suspend fun eliminar(transaccion: Transaccion)
}
