package com.unilibre.noticias_app_raul

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.unilibre.noticias_app_raul.ui.theme.Noticias_app_raulTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Noticias_app_raulTheme {
                NewsScreen()
            }
        }
    }
}
