package com.uteq.software.infouteq.utils

import android.content.Context
import android.util.Log
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.uteq.software.infouteq.R

/**
 * Presenta los errores de Supabase con un diálogo Material uniforme.
 */
object SupabaseErrorHandler {

    private const val TAG = "SupabaseErrorHandler"

    fun mostrar(
        contexto: Context,
        error: Throwable?,
        alReintentar: (() -> Unit)? = null
    ) {
        val base = contexto.getString(R.string.error_conexion_mensaje)

        // El detalle técnico se registra para depuración, pero no se muestra al usuario.
        if (error != null) {
            Log.w(TAG, "Fallo al consultar Supabase", error)
        }

        val constructor = MaterialAlertDialogBuilder(contexto)
            .setTitle(R.string.error_conexion)
            .setMessage(base)
            .setCancelable(true)

        if (alReintentar != null) {
            constructor.setPositiveButton(R.string.reintentar) { dialogo, _ ->
                dialogo.dismiss()
                alReintentar()
            }
            constructor.setNegativeButton(R.string.cerrar) { dialogo, _ -> dialogo.dismiss() }
        } else {
            constructor.setPositiveButton(R.string.aceptar) { dialogo, _ -> dialogo.dismiss() }
        }

        try {
            constructor.show()
        } catch (e: Exception) {
            Log.e(TAG, "No se pudo mostrar el diálogo de error", e)
        }
    }
}
