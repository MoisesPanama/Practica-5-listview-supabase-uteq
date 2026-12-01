package com.uteq.software.infouteq.utils

import android.content.Context
import com.uteq.software.infouteq.R

/**
 * Helpers tolerantes para mostrar fechas.
 *
 * Las fechas de Supabase llegan como texto "yyyy-MM-dd" y se muestran en ese
 * mismo formato. Si el valor es nulo, vacío o extraño, nunca se lanza una
 * excepción: simplemente se muestra un texto de respaldo.
 */
object Fechas {

    fun publicacion(contexto: Context, fecha: String?): String {
        val valor = fecha?.trim()?.takeIf { it.isNotEmpty() }
            ?: contexto.getString(R.string.fecha_no_disponible)
        return contexto.getString(R.string.fecha_publicacion, valor)
    }

    fun anioMes(contexto: Context, anio: Int?, mes: Int?): String {
        val anioTexto = anio?.toString()?.takeIf { it.isNotBlank() }
            ?: contexto.getString(R.string.anio_no_disponible)
        val mesTexto = mes?.toString()?.takeIf { it.isNotBlank() }
            ?: contexto.getString(R.string.mes_no_disponible)
        return contexto.getString(R.string.revista_anio_mes, anioTexto, mesTexto)
    }

    /**
     * Nombre del mes para quienes quieran enriquecer la etiqueta de la revista.
     * Devuelve null si el número está fuera de 1..12.
     */
    fun nombreMes(mes: Int?): String? {
        val nombres = listOf(
            "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
            "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
        )
        return mes?.takeIf { it in 1..12 }?.let { nombres[it - 1] }
    }
}
