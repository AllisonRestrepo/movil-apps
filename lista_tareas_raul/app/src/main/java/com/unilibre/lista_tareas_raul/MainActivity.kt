package com.unilibre.lista_tareas_raul

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.unilibre.lista_tareas_raul.ui.DetalleTareaScreen
import com.unilibre.lista_tareas_raul.ui.ListaTareasScreen
import com.unilibre.lista_tareas_raul.ui.theme.Lista_tareas_raulTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lista_tareas_raulTheme {
                // Configuramos el componente principal de navegación
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // NavHost define el grafo de navegación de la aplicación
    NavHost(navController = navController, startDestination = "lista") {
        
        // Ruta para la pantalla principal de la lista
        composable("lista") {
            ListaTareasScreen(
                onNavigateToDetail = { tareaId ->
                    navController.navigate("detalle/$tareaId")
                }
            )
        }

        // Ruta para la pantalla de detalle con argumento dinámico
        composable(
            route = "detalle/{tareaId}",
            arguments = listOf(navArgument("tareaId") { type = NavType.StringType })
        ) { backStackEntry ->
            val tareaId = backStackEntry.arguments?.getString("tareaId")
            DetalleTareaScreen(
                tareaId = tareaId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
