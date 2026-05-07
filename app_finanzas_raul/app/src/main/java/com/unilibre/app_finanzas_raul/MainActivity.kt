package com.unilibre.app_finanzas_raul

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.unilibre.app_finanzas_raul.presentation.screens.DashboardScreen
import com.unilibre.app_finanzas_raul.presentation.screens.FormularioTransaccionScreen
import com.unilibre.app_finanzas_raul.presentation.theme.FinanzasTheme
import com.unilibre.app_finanzas_raul.presentation.viewmodel.FinanzasViewModel
import dagger.hilt.android.AndroidEntryPoint

/**
 * Actividad principal de la aplicación.
 * @AndroidEntryPoint: Marca la actividad para que Hilt pueda inyectar dependencias en ella.
 * Implementa la navegación entre el Dashboard y el Formulario.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinanzasTheme {
                FinanzasApp()
            }
        }
    }
}

@Composable
fun FinanzasApp() {
    val navController = rememberNavController()
    // hiltViewModel() obtiene automáticamente la instancia inyectada por Hilt
    val viewModel: FinanzasViewModel = hiltViewModel()

    NavHost(navController = navController, startDestination = "dashboard") {
        composable("dashboard") {
            DashboardScreen(
                viewModel = viewModel,
                onNavigateToFormulario = { navController.navigate("formulario") }
            )
        }
        composable("formulario") {
            FormularioTransaccionScreen(
                onNavigateBack = { navController.popBackStack() },
                onSave = { desc, monto, tipo, cat ->
                    viewModel.agregarTransaccion(desc, monto, tipo, cat)
                    navController.popBackStack()
                }
            )
        }
    }
}
