package com.uteq.software.infouteq.utils

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.Paint
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.core.net.toUri
import com.uteq.software.infouteq.R

/**
 * Punto único para abrir los enlaces externos de la aplicación con ACTION_VIEW.
 */
object Enlaces {

    private const val TAG = "Enlaces"

    /** Abre [destino] en el navegador, YouTube o la app que corresponda. */
    fun abrir(contexto: Context, destino: String?) {
        val limpio = destino?.trim().orEmpty()
        if (limpio.isEmpty()) {
            Toast.makeText(contexto, R.string.enlace_sin_url, Toast.LENGTH_SHORT).show()
            return
        }

        val intencion = Intent(Intent.ACTION_VIEW, limpio.toUri())
        try {
            contexto.startActivity(intencion)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(contexto, R.string.enlace_sin_app, Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            Log.e(TAG, "No se pudo iniciar la vista del enlace", e)
            Toast.makeText(contexto, R.string.enlace_sin_app, Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Configura un TextView como enlace accesible. El área táctil mínima de
     * 48 dp se define en el layout correspondiente.
     */
    fun enlazar(texto: TextView, destino: String?, descripcion: String) {
        val limpio = destino?.trim().takeUnless { it.isNullOrEmpty() }
        texto.text = limpio ?: texto.context.getString(R.string.enlace_no_disponible)
        texto.paintFlags = texto.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        texto.contentDescription = if (limpio == null) {
            descripcion
        } else {
            "${descripcion}: $limpio"
        }
        texto.isClickable = true
        texto.isFocusable = true
        texto.setOnClickListener { abrir(texto.context, limpio) }
    }
}
