package com.unilibre.app_finanzas_raul

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Clase Application necesaria para inicializar Hilt.
 * @HiltAndroidApp activa la generación de código de Hilt.
 */
@HiltAndroidApp
class FinanzasApplication : Application()
