package com.unilibre.app_finanzas_raul.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Description
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.unilibre.app_finanzas_raul.presentation.theme.FinanzasTheme

/**
 * Pantalla de formulario para agregar una nueva transacción.
 * Implementa validaciones y selectores para Tipo y Categoría.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioTransaccionScreen(
    onNavigateBack: () -> Unit,
    onSave: (String, Double, String, String) -> Unit
) {
    var descripcion by remember { mutableStateOf("") }
    var monto by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("Gasto") }
    var categoria by remember { mutableStateOf("") }
    
    val categorias = listOf("Comida", "Transporte", "Salud", "Ocio", "Educación", "Sueldo", "Otros")
    var expandedCategoria by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nueva Transacción") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción") },
                leadingIcon = { Icon(Icons.Default.Description, null) },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = monto,
                onValueChange = { monto = it },
                label = { Text("Monto") },
                leadingIcon = { Icon(Icons.Default.AttachMoney, null) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Text("Tipo de Transacción", style = MaterialTheme.typography.labelLarge)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                FilterChip(
                    selected = tipo == "Ingreso",
                    onClick = { tipo = "Ingreso" },
                    label = { Text("Ingreso") },
                    modifier = Modifier.weight(1f)
                )
                FilterChip(
                    selected = tipo == "Gasto",
                    onClick = { tipo = "Gasto" },
                    label = { Text("Gasto") },
                    modifier = Modifier.weight(1f)
                )
            }

            ExposedDropdownMenuBox(
                expanded = expandedCategoria,
                onExpandedChange = { expandedCategoria = !expandedCategoria }
            ) {
                OutlinedTextField(
                    value = categoria,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Categoría") },
                    leadingIcon = { Icon(Icons.Default.Category, null) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedCategoria) },
                    modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable).fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expandedCategoria,
                    onDismissRequest = { expandedCategoria = false }
                ) {
                    categorias.forEach { selectionOption ->
                        DropdownMenuItem(
                            text = { Text(selectionOption) },
                            onClick = {
                                categoria = selectionOption
                                expandedCategoria = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    val montoDouble = monto.toDoubleOrNull() ?: 0.0
                    onSave(descripcion, montoDouble, tipo, categoria)
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = descripcion.isNotBlank() && (monto.toDoubleOrNull() ?: 0.0) > 0 && categoria.isNotBlank()
            ) {
                Text("Guardar Transacción")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFormulario() {
    FinanzasTheme {
        FormularioTransaccionScreen(onNavigateBack = {}, onSave = { _, _, _, _ -> })
    }
}
