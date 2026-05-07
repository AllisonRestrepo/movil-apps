package com.unilibre.pantalla_declarativa_raul

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.unilibre.pantalla_declarativa_raul.ui.theme.Pantalla_declarativa_raulTheme

/**
 * EXPLICACIONES PARA CLASE:
 *
 * 1. @Composable: Es una anotación que indica que la función es una "función de composición". 
 *    Transforma datos en una interfaz de usuario. Compose se encarga de llamar a estas 
 *    funciones cuando los datos cambian.
 *
 * 2. Modifier: Es el objeto principal para personalizar los componentes. Permite 
 *    definir el tamaño, padding, clics, fondo, bordes y mucho más. Se aplican en cadena.
 *
 * 3. @Preview: Es una herramienta del IDE que permite visualizar cómo se ve un 
 *    Composable sin necesidad de ejecutar la aplicación en un dispositivo.
 *
 * 4. ¿Por qué no XML?: Compose usa un enfoque declarativo donde el código Kotlin 
 *    describe el estado de la UI. Esto evita el uso de findViewById y mantiene la 
 *    lógica y la vista en un mismo lenguaje (Kotlin), facilitando el mantenimiento.
 */

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Habilita el diseño de borde a borde (edge-to-edge)
        enableEdgeToEdge()
        setContent {
            // Aplicamos el tema generado por el proyecto
            Pantalla_declarativa_raulTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Contenedor principal
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {
                        PantallaPresentacion()
                    }
                }
            }
        }
    }
}

@Composable
fun TarjetaBienvenida() {
    // Surface proporciona elevación, color de fondo y forma según Material3
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        color = MaterialTheme.colorScheme.primaryContainer,
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Hola Allison Restrepo",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Bienvenido a Jetpack Compose",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Composable
fun PantallaPresentacion() {
    // Estados para controlar la ventanita (AlertDialog)
    var mostrarDialogo by remember { mutableStateOf(false) }
    var tituloDialogo by remember { mutableStateOf("") }
    var mensajeDialogo by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        // 1. Tarjeta de Bienvenida
        TarjetaBienvenida()

        Spacer(modifier = Modifier.height(32.dp))

        // 2. Avatar Circular (Usando un Box con clip circular)
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.secondaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Foto de perfil",
                modifier = Modifier.size(80.dp),
                tint = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 3. Nombre del Estudiante
        Text(
            text = "Allison Mariana Restrepo Palacio",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )

        // 4. Descripción breve
        Text(
            text = "estudiante de ingenieria de sistemas de 7 semestre",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp, vertical = 8.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // 5. Fila de Iconos (Redes / Contacto)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            IconoContacto(
                icon = Icons.Default.Email, 
                label = "Correo",
                onClick = {
                    tituloDialogo = "Correo Electrónico"
                    mensajeDialogo = "allisonm-restrepop@unilibre.edu.co"
                    mostrarDialogo = true
                }
            )
            IconoContacto(
                icon = Icons.Default.Share, 
                label = "Social",
                onClick = {
                    tituloDialogo = "Redes Sociales"
                    mensajeDialogo = "instagram: allison_restrepo\nnumero: 3214569823"
                    mostrarDialogo = true
                }
            )
            IconoContacto(
                icon = Icons.Default.ThumbUp, 
                label = "GitHub",
                onClick = {
                    tituloDialogo = "GitHub"
                    mensajeDialogo = "Github: AllisonRestrepo"
                    mostrarDialogo = true
                }
            )
        }
    }

    // Ventanita informativa (AlertDialog)
    if (mostrarDialogo) {
        AlertDialog(
            onDismissRequest = { mostrarDialogo = false },
            confirmButton = {
                TextButton(onClick = { mostrarDialogo = false }) {
                    Text("Cerrar")
                }
            },
            title = { Text(tituloDialogo) },
            text = { Text(mensajeDialogo) }
        )
    }
}

@Composable
fun IconoContacto(icon: ImageVector, label: String, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        // Botón tonal que combina con el tema de Material3
        FilledTonalIconButton(onClick = onClick) {
            Icon(imageVector = icon, contentDescription = label)
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.secondary
        )
    }
}

// Preview de la pantalla completa con UI del sistema
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaPresentacionPreview() {
    Pantalla_declarativa_raulTheme {
        PantallaPresentacion()
    }
}

// Preview individual de la tarjeta
@Preview(showBackground = true)
@Composable
fun TarjetaBienvenidaPreview() {
    Pantalla_declarativa_raulTheme {
        TarjetaBienvenida()
    }
}
