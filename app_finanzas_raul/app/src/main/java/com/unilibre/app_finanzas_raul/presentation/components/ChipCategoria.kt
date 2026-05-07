package com.unilibre.app_finanzas_raul.presentation.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * Componente reutilizable para mostrar categorías.
 * Material3: Usa SuggestionChip para un diseño moderno.
 */
@Composable
fun ChipCategoria(
    categoria: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    SuggestionChip(
        onClick = onClick,
        label = {
            Text(
                text = categoria,
                style = MaterialTheme.typography.labelMedium
            )
        },
        modifier = modifier
    )
}
