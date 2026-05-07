package com.unilibre.app_finanzas_raul.presentation.state

import com.unilibre.app_finanzas_raul.domain.model.Transaccion

/**
 * Estado de la UI para la pantalla de finanzas.
 * Representa toda la información que la UI necesita mostrar en un momento dado.
 */
data class FinanzasState(
    val transacciones: List<Transaccion> = emptyList(),
    val totalIngresos: Double = 0.0,
    val totalGastos: Double = 0.0,
    val balance: Double = 0.0,
    val isLoading: Boolean = false,
    val error: String? = null
)
