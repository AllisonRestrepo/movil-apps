package com.unilibre.app_clima_raul

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.unilibre.app_clima_raul.data.local.WeatherDatabase
import com.unilibre.app_clima_raul.data.remote.RetrofitInstance
import com.unilibre.app_clima_raul.data.repository.WeatherRepository
import com.unilibre.app_clima_raul.ui.screens.WeatherScreen
import com.unilibre.app_clima_raul.ui.theme.App_clima_raulTheme
import com.unilibre.app_clima_raul.viewmodel.WeatherViewModel
import com.unilibre.app_clima_raul.viewmodel.WeatherViewModelFactory

/**
 * Actividad principal de la aplicación.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Inicialización de la base de datos y repositorio
        val database = WeatherDatabase.getDatabase(this)
        val repository = WeatherRepository(RetrofitInstance.api, database.cityDao())
        val factory = WeatherViewModelFactory(repository)

        // Usamos ViewModelProvider directamente para evitar el conflicto con el nombre 
        // del paquete local 'viewmodel' y la extensión de Compose.
        val viewModel = ViewModelProvider(this, factory)[WeatherViewModel::class.java]

        enableEdgeToEdge()
        setContent {
            App_clima_raulTheme {
                // Pasamos el viewModel instanciado a la pantalla principal
                WeatherScreen(viewModel = viewModel)
            }
        }
    }
}
