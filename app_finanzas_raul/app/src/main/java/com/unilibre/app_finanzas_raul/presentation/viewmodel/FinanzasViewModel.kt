package com.unilibre.app_finanzas_raul.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.unilibre.app_finanzas_raul.domain.model.Transaccion
import com.unilibre.app_finanzas_raul.domain.usecase.*
import com.unilibre.app_finanzas_raul.presentation.state.FinanzasState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel que gestiona el estado de la UI y la lógica de presentación.
 * ViewModel: Sobrevive a cambios de configuración y se comunica con los casos de uso.
 * StateFlow: Expone un flujo de estado observable para la UI de Compose.
 */
@HiltViewModel
class FinanzasViewModel @Inject constructor(
    private val obtenerTransaccionesUseCase: ObtenerTransaccionesUseCase,
    private val agregarTransaccionUseCase: AgregarTransaccionUseCase,
    private val eliminarTransaccionUseCase: EliminarTransaccionUseCase,
    private val obtenerBalanceUseCase: ObtenerBalanceUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(FinanzasState())
    val state: StateFlow<FinanzasState> = combine(
        obtenerTransaccionesUseCase(),
        obtenerBalanceUseCase.obtenerIngresos(),
        obtenerBalanceUseCase.obtenerGastos()
    ) { transacciones, ingresos, gastos ->
        FinanzasState(
            transacciones = transacciones,
            totalIngresos = ingresos,
            totalGastos = gastos,
            balance = ingresos - gastos
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = FinanzasState(isLoading = true)
    )

    fun agregarTransaccion(descripcion: String, monto: Double, tipo: String, categoria: String) {
        viewModelScope.launch {
            try {
                val nuevaTransaccion = Transaccion(
                    descripcion = descripcion,
                    monto = monto,
                    tipo = tipo,
                    categoria = categoria,
                    fecha = System.currentTimeMillis()
                )
                agregarTransaccionUseCase(nuevaTransaccion)
            } catch (e: Exception) {
                // Manejar error en el estado si es necesario
            }
        }
    }

    fun eliminarTransaccion(transaccion: Transaccion) {
        viewModelScope.launch {
            eliminarTransaccionUseCase(transaccion)
        }
    }
}
