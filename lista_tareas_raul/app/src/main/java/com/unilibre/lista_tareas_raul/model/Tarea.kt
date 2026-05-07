package com.unilibre.lista_tareas_raul.model

/**
 * Representa una tarea en la aplicación.
 *
 * @property id Identificador único de la tarea.
 * @property titulo El texto descriptivo de la tarea.
 * @property estaCompletada Indica si la tarea ha sido finalizada.
 */
data class Tarea(
    val id: String,
    val titulo: String,
    val estaCompletada: Boolean = false
)
