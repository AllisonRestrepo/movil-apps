package com.unilibre.lista_tareas_raul.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * EXPLICACIÓN ACADÉMICA:
 * Cómo se pasan argumentos a través del NavController:
 * - En la definición del NavHost, se añade un marcador en la ruta: "detalle/{tareaId}".
 * - Al navegar, se reemplaza "{tareaId}" por el valor real.
 * - En el destino, se recupera desde el objeto 'backStackEntry.arguments'.
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleTareaScreen(
    tareaId: String?,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle de Tarea") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "ID de la Tarea:", style = MaterialTheme.typography.labelLarge)
                Text(
                    text = tareaId ?: "No encontrado",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Aquí podrías mostrar más detalles cargados desde una base de datos o ViewModel usando este ID.",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}
