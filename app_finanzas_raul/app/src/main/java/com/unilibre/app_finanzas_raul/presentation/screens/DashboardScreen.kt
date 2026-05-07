package com.unilibre.app_finanzas_raul.presentation.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.unilibre.app_finanzas_raul.presentation.components.TarjetaResumen
import com.unilibre.app_finanzas_raul.presentation.components.TransaccionItem
import com.unilibre.app_finanzas_raul.presentation.theme.FinanzasTheme
import com.unilibre.app_finanzas_raul.presentation.theme.GastoColor
import com.unilibre.app_finanzas_raul.presentation.theme.IngresoColor
import com.unilibre.app_finanzas_raul.presentation.viewmodel.FinanzasViewModel

/**
 * Pantalla principal que muestra el resumen financiero y la lista de transacciones.
 * @Composable: Indica que esta función es un componente de UI reactivo.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: FinanzasViewModel,
    onNavigateToFormulario: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis Finanzas", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToFormulario) {
                Icon(Icons.Default.Add, contentDescription = "Nueva Transacción")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // Resumen Financiero
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TarjetaResumen(
                    titulo = "Ingresos",
                    monto = state.totalIngresos,
                    icono = Icons.AutoMirrored.Filled.TrendingUp,
                    colorMonto = IngresoColor,
                    modifier = Modifier.weight(1f)
                )
                TarjetaResumen(
                    titulo = "Gastos",
                    monto = state.totalGastos,
                    icono = Icons.AutoMirrored.Filled.TrendingDown,
                    colorMonto = GastoColor,
                    modifier = Modifier.weight(1f)
                )
            }
            
            TarjetaResumen(
                titulo = "Balance Total",
                monto = state.balance,
                icono = Icons.Default.AccountBalanceWallet,
                colorMonto = if (state.balance >= 0) Color(0xFF1976D2) else GastoColor,
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = "Transacciones Recientes",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(16.dp),
                fontWeight = FontWeight.Bold
            )

            // Lista de Transacciones
            AnimatedVisibility(
                visible = state.transacciones.isNotEmpty(),
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(
                        items = state.transacciones,
                        key = { it.id ?: 0 }
                    ) { transaccion ->
                        TransaccionItem(
                            transaccion = transaccion,
                            onDelete = { viewModel.eliminarTransaccion(transaccion) }
                        )
                    }
                }
            }

            if (state.transacciones.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No hay transacciones aún.", color = Color.Gray)
                }
            }
        }
    }
}
