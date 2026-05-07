package com.unilibre.app_finanzas_raul.domain.usecase

import com.unilibre.app_finanzas_raul.domain.model.Transaccion
import com.unilibre.app_finanzas_raul.domain.repository.TransaccionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Casos de uso para las transacciones.
 * Clean Architecture: Contienen la lógica de negocio de la aplicación.
 */

class ObtenerTransaccionesUseCase @Inject constructor(
    private val repository: TransaccionRepository
) {
    operator fun invoke(): Flow<List<Transaccion>> = repository.obtenerTodas()
}

class AgregarTransaccionUseCase @Inject constructor(
    private val repository: TransaccionRepository
) {
    suspend operator fun invoke(transaccion: Transaccion) {
        // Validaciones de negocio
        if (transaccion.descripcion.isBlank()) {
            throw Exception("La descripción es obligatoria")
        }
        if (transaccion.monto <= 0) {
            throw Exception("El monto debe ser mayor a 0")
        }
        if (transaccion.categoria.isBlank()) {
            throw Exception("La categoría es obligatoria")
        }
        repository.insertar(transaccion)
    }
}

class EliminarTransaccionUseCase @Inject constructor(
    private val repository: TransaccionRepository
) {
    suspend operator fun invoke(transaccion: Transaccion) {
        repository.eliminar(transaccion)
    }
}

class ObtenerBalanceUseCase @Inject constructor(
    private val repository: TransaccionRepository
) {
    fun obtenerIngresos(): Flow<Double> = repository.obtenerTotalIngresos()
    fun obtenerGastos(): Flow<Double> = repository.obtenerTotalGastos()
}
