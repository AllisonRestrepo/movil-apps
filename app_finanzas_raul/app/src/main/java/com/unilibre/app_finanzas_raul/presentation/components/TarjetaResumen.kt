package com.unilibre.app_finanzas_raul.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.unilibre.app_finanzas_raul.presentation.theme.FinanzasTheme
import java.util.Locale

/**
 * Componente que muestra una tarjeta con un resumen financiero.
 * @Composable: Define un componente de la UI de Jetpack Compose.
 */
@Composable
fun TarjetaResumen(
    titulo: String,
    monto: Double,
    icono: ImageVector,
    colorMonto: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.padding(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icono,
                contentDescription = null,
                tint = colorMonto,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = titulo,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "$${String.format(Locale.US, "%.2f", monto)}",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                ),
                color = colorMonto
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTarjetaResumen() {
    FinanzasTheme {
        TarjetaResumen(
            titulo = "Balance Total",
            monto = 1500.50,
            icono = Icons.Default.AccountBalanceWallet,
            colorMonto = Color(0xFF1976D2)
        )
    }
}
