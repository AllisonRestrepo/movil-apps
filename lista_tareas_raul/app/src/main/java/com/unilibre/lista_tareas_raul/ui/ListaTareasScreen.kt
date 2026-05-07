package com.unilibre.lista_tareas_raul.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.unilibre.lista_tareas_raul.model.Tarea
import java.util.UUID

/**
 * EXPLICACIÓN ACADÉMICA:
 * 1. remember vs rememberSaveable:
 *    - 'remember' mantiene el estado durante las recomposiciones (re-renderizados).
 *    - 'rememberSaveable' sobrevive a la recreación de la actividad (ej. rotar pantalla),
 *      guardando el estado en un Bundle automáticamente.
 * 
 * 2. State Hoisting (Elevación de estado):
 *    - En este ejercicio, el estado de la lista se maneja en 'ListaTareasScreen' y se pasa 
 *      hacia abajo a 'TareaItem' mediante eventos (callbacks). Esto hace que los componentes
 *      hijos sean "stateless", facilitando su prueba y reutilización.
 * 
 * 3. LazyColumn vs Column:
 *    - 'Column' renderiza todos sus elementos de una vez. 'LazyColumn' solo renderiza
 *      los que son visibles en pantalla, ahorrando memoria y CPU en listas largas.
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaTareasScreen(
    onNavigateToDetail: (String) -> Unit
) {
    // Lista reactiva que permite a Compose observar cambios de elementos (añadir/quitar)
    val listaTareas = remember { mutableStateListOf<Tarea>() }
    var mostrarDialogo by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Añade tus tareas pendientes!") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { mostrarDialogo = true }) {
                Icon(Icons.Default.Add, contentDescription = "Nueva Tarea")
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            if (listaTareas.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No hay tareas. ¡Añade una!", style = MaterialTheme.typography.bodyLarge)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 80.dp) // Espacio para el FAB
                ) {
                    items(
                        items = listaTareas,
                        key = { it.id } // Importante para animaciones y optimización
                    ) { tarea ->
                        // Bonus: Swipe-to-delete (Deslizar para eliminar)
                        val dismissState = rememberSwipeToDismissBoxState(
                            confirmValueChange = {
                                if (it == SwipeToDismissBoxValue.EndToStart) {
                                    listaTareas.remove(tarea)
                                    true
                                } else false
                            }
                        )

                        SwipeToDismissBox(
                            state = dismissState,
                            backgroundContent = {
                                val color by animateColorAsState(
                                    when (dismissState.targetValue) {
                                        SwipeToDismissBoxValue.EndToStart -> Color.Red.copy(alpha = 0.8f)
                                        else -> Color.Transparent
                                    }, label = "background"
                                )
                                Box(
                                    Modifier
                                        .fillMaxSize()
                                        .background(color)
                                        .padding(horizontal = 20.dp),
                                    contentAlignment = Alignment.CenterEnd
                                ) {
                                    Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color.White)
                                }
                            },
                            enableDismissFromStartToEnd = false
                        ) {
                            TareaItem(
                                tarea = tarea,
                                onToggleComplete = {
                                    val index = listaTareas.indexOf(tarea)
                                    if (index != -1) {
                                        listaTareas[index] = tarea.copy(estaCompletada = !tarea.estaCompletada)
                                    }
                                },
                                onDelete = { listaTareas.remove(tarea) },
                                onClick = { onNavigateToDetail(tarea.id) }
                            )
                        }
                    }
                }
            }
        }

        if (mostrarDialogo) {
            AgregarTareaDialog(
                onDismiss = { mostrarDialogo = false },
                onConfirm = { titulo ->
                    listaTareas.add(Tarea(id = UUID.randomUUID().toString(), titulo = titulo))
                    mostrarDialogo = false
                }
            )
        }
    }
}

@Composable
fun TareaItem(
    tarea: Tarea,
    onToggleComplete: () -> Unit,
    onDelete: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = tarea.estaCompletada,
                onCheckedChange = { onToggleComplete() }
            )
            Text(
                text = tarea.titulo,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp),
                style = MaterialTheme.typography.bodyLarge.copy(
                    textDecoration = if (tarea.estaCompletada) TextDecoration.LineThrough else TextDecoration.None
                )
            )
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = MaterialTheme.colorScheme.error)
            }
        }
    }
}

@Composable
fun AgregarTareaDialog(
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var textoTarea by remember { mutableStateOf("") }
    // Validación: botón habilitado solo si hay texto
    val esValido = textoTarea.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Añadir Tarea") },
        text = {
            OutlinedTextField(
                value = textoTarea,
                onValueChange = { textoTarea = it },
                label = { Text("¿Qué hay que hacer?") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(textoTarea) },
                enabled = esValido
            ) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}
