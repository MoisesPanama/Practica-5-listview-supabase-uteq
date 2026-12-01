package com.uteq.software.infouteq.utils

import android.content.Context
import androidx.core.graphics.toColorInt
import androidx.core.content.ContextCompat
import com.uteq.software.infouteq.R
import com.uteq.software.infouteq.models.Noticia
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

/**
 * Resuelve el color de la categoría de una noticia.
 *
 * Ruta en el JSON: datos_api -> objCategoriaNotc -> gtColorIdentf.
 * Cualquier valor ausente o inválido cae en el verde institucional.
 */
object Colores {

    fun de(contexto: Context, noticia: Noticia): Int {
        val hex = hexCategoria(noticia)
        return aColor(hex) ?: ContextCompat.getColor(contexto, R.color.verde_uteq)
    }

    private fun hexCategoria(noticia: Noticia): String? {
        val categoria = noticia.metadatos?.get("objCategoriaNotc") as? JsonObject ?: return null
        val valor = categoria["gtColorIdentf"] as? JsonPrimitive ?: return null
        return valor.content.trim().takeIf { it.isNotEmpty() }
    }

    private fun aColor(hex: String?): Int? {
        if (hex == null) return null
        return runCatching { hex.toColorInt() }.getOrNull()
    }
}
