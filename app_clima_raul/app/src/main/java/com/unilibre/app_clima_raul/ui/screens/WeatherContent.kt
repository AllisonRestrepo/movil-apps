package com.unilibre.app_clima_raul.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.unilibre.app_clima_raul.data.local.CityEntity
import com.unilibre.app_clima_raul.data.model.*
import com.unilibre.app_clima_raul.ui.theme.App_clima_raulTheme

/**
 * RECOMPOSITION: Es el proceso por el cual Compose vuelve a ejecutar las funciones
 * cuando el estado cambia para actualizar la interfaz.
 */
@Composable
fun WeatherContent(
    weather: WeatherResponse,
    recentCities: List<CityEntity>,
    onCityClick: (String) -> Unit
) {
    val description = weather.weather.firstOrNull()?.description?.lowercase() ?: ""
    
    // Gradiente dinámico basado en el clima
    val colorStops = when {
        description.contains("nube") || description.contains("nublado") -> 
            listOf(Color(0xFFB0BEC5), Color(0xFF607D8B))
        description.contains("lluvia") || description.contains("llovizna") -> 
            listOf(Color(0xFF64B5F6), Color(0xFF1976D2))
        description.contains("despejado") || description.contains("sol") -> 
            listOf(Color(0xFFFFF176), Color(0xFFFBC02D))
        else -> listOf(Color(0xFFCE93D8), Color(0xFF673AB7))
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = Brush.verticalGradient(colorStops))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Historial con Chips (Room + StateFlow)
            if (recentCities.isNotEmpty()) {
                Text(
                    text = "Recientes",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Black.copy(alpha = 0.5f),
                    modifier = Modifier.align(Alignment.Start)
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                ) {
                    items(recentCities) { city ->
                        SuggestionChip(
                            onClick = { onCityClick(city.cityName) },
                            label = { Text(city.cityName) },
                            shape = RoundedCornerShape(16.dp),
                            colors = SuggestionChipDefaults.suggestionChipColors(
                                containerColor = Color.White.copy(alpha = 0.4f)
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Ciudad
            Text(
                text = weather.name,
                style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
                color = Color.White
            )

            // Temperatura
            Text(
                text = "${weather.main.temp.toInt()}°",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = 110.sp,
                    fontWeight = FontWeight.Thin
                ),
                color = Color.White
            )

            // Icono principal
            val iconUrl = "https://openweathermap.org/img/wn/${weather.weather.firstOrNull()?.icon}@4x.png"
            AsyncImage(
                model = iconUrl,
                contentDescription = description,
                modifier = Modifier.size(180.dp).animateContentSize()
            )

            Text(
                text = description.replaceFirstChar { it.uppercase() },
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White.copy(alpha = 0.9f)
            )

            Spacer(modifier = Modifier.weight(1f))

            // Detalle en Cards Material3
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                WeatherDetailCard(
                    label = "Humedad",
                    value = "${weather.main.humidity}%",
                    icon = Icons.Default.WaterDrop,
                    modifier = Modifier.weight(1f)
                )
                WeatherDetailCard(
                    label = "Viento",
                    value = "${weather.wind.speed} km/h",
                    icon = Icons.Default.Air,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun WeatherDetailCard(label: String, value: String, icon: ImageVector, modifier: Modifier = Modifier) {
    ElevatedCard(
        modifier = modifier,
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = Color.White.copy(alpha = 0.2f),
            contentColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(imageVector = icon, contentDescription = null)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = label, style = MaterialTheme.typography.labelMedium)
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewWeatherContent() {
    App_clima_raulTheme {
        WeatherContent(
            weather = WeatherResponse(
                main = Main(28.0, 55),
                weather = listOf(Weather("cielo despejado", "01d")),
                wind = Wind(12.5),
                name = "Cartagena"
            ),
            recentCities = listOf(CityEntity("Bogotá"), CityEntity("Cali")),
            onCityClick = {}
        )
    }
}
