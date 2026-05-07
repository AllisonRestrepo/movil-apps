package com.unilibre.app_finanzas_raul.presentation.components

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowCircleDown
import androidx.compose.material.icons.filled.ArrowCircleUp
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.unilibre.app_finanzas_raul.domain.model.Transaccion
import com.unilibre.app_finanzas_raul.presentation.theme.FinanzasTheme
import com.unilibre.app_finanzas_raul.presentation.theme.GastoColor
import com.unilibre.app_finanzas_raul.presentation.theme.IngresoColor
import java.text.SimpleDateFormat
import java.util.*

/**
 * Item individual de la lista de transacciones.
 * Muestra detalles como descripción, monto, categoría y permite eliminar.
 */
@Composable
fun TransaccionItem(
    transaccion: Transaccion,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val esIngreso = transaccion.tipo == "Ingreso"
    val colorMonto = if (esIngreso) IngresoColor else GastoColor
    // Los iconos ArrowCircleUp y ArrowCircleDown no son AutoMirrored.
    val icono = if (esIngreso) Icons.Default.ArrowCircleUp else Icons.Default.ArrowCircleDown
    val fechaFormateada = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(transaccion.fecha))

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 8.dp)
            .animateContentSize(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icono,
                contentDescription = null,
                tint = colorMonto,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = transaccion.descripcion,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    SuggestionChip(
                        onClick = { },
                        label = { Text(transaccion.categoria, style = MaterialTheme.typography.labelSmall) }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = fechaFormateada,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${if (esIngreso) "+" else "-"}$${String.format(Locale.US, "%.2f", transaccion.monto)}",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = colorMonto
                )
                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Eliminar",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTransaccionItem() {
    FinanzasTheme {
        TransaccionItem(
            transaccion = Transaccion(
                descripcion = "Compra de Víveres",
                monto = 50.0,
                tipo = "Gasto",
                categoria = "Comida",
                fecha = System.currentTimeMillis()
            ),
            onDelete = {}
        )
    }
}
