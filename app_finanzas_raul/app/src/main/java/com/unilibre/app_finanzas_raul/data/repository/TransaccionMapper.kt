package com.unilibre.app_finanzas_raul.data.repository

import com.unilibre.app_finanzas_raul.data.local.entity.TransaccionEntity
import com.unilibre.app_finanzas_raul.domain.model.Transaccion

/**
 * Mappers para convertir entre entidades de Room y modelos de dominio.
 * Esto mantiene las capas separadas según Clean Architecture.
 */

fun TransaccionEntity.toDomain(): Transaccion {
    return Transaccion(
        id = id,
        descripcion = descripcion,
        monto = monto,
        tipo = tipo,
        categoria = categoria,
        fecha = fecha
    )
}

fun Transaccion.toEntity(): TransaccionEntity {
    return TransaccionEntity(
        id = id ?: 0,
        descripcion = descripcion,
        monto = monto,
        tipo = tipo,
        categoria = categoria,
        fecha = fecha
    )
}
