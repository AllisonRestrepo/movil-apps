package com.unilibre.app_clima_raul.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.unilibre.app_clima_raul.ui.components.ErrorScreen
import com.unilibre.app_clima_raul.ui.components.LoadingScreen
import com.unilibre.app_clima_raul.ui.state.WeatherUiState
import com.unilibre.app_clima_raul.viewmodel.WeatherViewModel

/**
 * Pantalla principal que maneja la búsqueda y el estado de la UI.
 * Usa collectAsStateWithLifecycle para observar el StateFlow del ViewModel.
 */
@Composable
fun WeatherScreen(viewModel: WeatherViewModel) {
    // collectAsStateWithLifecycle es la forma recomendada de recolectar flujos en Compose (Lifecycle-aware)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val recentCities by viewModel.recentCities.collectAsStateWithLifecycle()
    
    var cityName by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

    Scaffold(
        topBar = {
            Column(modifier = Modifier.padding(16.dp).statusBarsPadding()) {
                OutlinedTextField(
                    value = cityName,
                    onValueChange = { cityName = it },
                    label = { Text("Buscar ciudad") },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(
                        onSearch = {
                            if (cityName.isNotBlank()) {
                                viewModel.getWeather(cityName)
                                focusManager.clearFocus()
                            }
                        }
                    ),
                    shape = MaterialTheme.shapes.medium
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (val state = uiState) {
                is WeatherUiState.Idle -> {
                    // Pantalla inicial cuando no hay búsqueda
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                        Text("Ingresa una ciudad para ver el clima", style = MaterialTheme.typography.bodyLarge)
                    }
                }
                is WeatherUiState.Loading -> LoadingScreen()
                is WeatherUiState.Success -> {
                    WeatherContent(
                        weather = state.weather,
                        recentCities = recentCities,
                        onCityClick = { 
                            cityName = it
                            viewModel.getWeather(it)
                        }
                    )
                }
                is WeatherUiState.Error -> {
                    ErrorScreen(
                        message = state.message,
                        onRetry = { viewModel.getWeather(cityName) }
                    )
                }
            }
        }
    }
}
