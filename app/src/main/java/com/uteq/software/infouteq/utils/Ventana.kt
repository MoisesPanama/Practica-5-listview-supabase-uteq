package com.uteq.software.infouteq.utils

import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Utilidades para dibujar de borde a borde y respetar las barras del sistema.
 */
object Ventana {

    fun configurar(actividad: ComponentActivity) {
        actividad.enableEdgeToEdge()
        WindowCompat.getInsetsController(actividad.window, actividad.window.decorView).apply {
            isAppearanceLightStatusBars = true
            isAppearanceLightNavigationBars = true
        }
    }

    fun aplicarInsets(vista: View) {
        ViewCompat.setOnApplyWindowInsetsListener(vista) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }
    }
}
