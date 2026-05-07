package com.unilibre.app_clima_raul.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition

/**
 * Pantalla de carga con animación Lottie.
 * MVVM: Esta vista reacciona al estado WeatherUiState.Loading.
 */
@Composable
fun LoadingScreen() {
    // Lottie es una librería para mostrar animaciones vectoriales de After Effects.
    val composition by rememberLottieComposition(LottieCompositionSpec.Url("https://lottie.host/8e20e8b1-5e92-4f35-9080-69273f55057b/R5bSjC4M3v.json"))
    
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LottieAnimation(
            composition = composition,
            iterations = LottieConstants.IterateForever,
            modifier = Modifier.size(250.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Consultando con las nubes...",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}
