package com.unilibre.app_finanzas_raul.data.repository

import com.unilibre.app_finanzas_raul.data.local.dao.TransaccionDao
import com.unilibre.app_finanzas_raul.domain.model.Transaccion
import com.unilibre.app_finanzas_raul.domain.repository.TransaccionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Implementación del Repositorio de Transacciones.
 * Aquí se conecta el DAO con el dominio, transformando los datos según sea necesario.
 */
class TransaccionRepositoryImpl @Inject constructor(
    private val dao: TransaccionDao
) : TransaccionRepository {

    override fun obtenerTodas(): Flow<List<Transaccion>> {
        return dao.obtenerTodas().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun obtenerIngresos(): Flow<List<Transaccion>> {
        return dao.obtenerIngresos().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun obtenerGastos(): Flow<List<Transaccion>> {
        return dao.obtenerGastos().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun obtenerTotalIngresos(): Flow<Double> {
        return dao.obtenerTotalIngresos().map { it ?: 0.0 }
    }

    override fun obtenerTotalGastos(): Flow<Double> {
        return dao.obtenerTotalGastos().map { it ?: 0.0 }
    }

    override suspend fun insertar(transaccion: Transaccion) {
        dao.insertar(transaccion.toEntity())
    }

    override suspend fun eliminar(transaccion: Transaccion) {
        dao.eliminar(transaccion.toEntity())
    }
}
