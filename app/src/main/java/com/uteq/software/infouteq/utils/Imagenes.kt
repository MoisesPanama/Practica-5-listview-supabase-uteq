package com.uteq.software.infouteq.utils

import android.content.Context
import android.widget.ImageView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.request.RequestOptions
import com.uteq.software.infouteq.R
import kotlin.math.roundToInt

/**
 * Carga de imágenes con Glide, placeholder e imagen de error.
 * [esquinasDp] mayor que cero aplica esquinas redondeadas a la portada.
 */
object Imagenes {

    fun cargar(
        contexto: Context,
        url: String?,
        imageView: ImageView,
        esquinasDp: Int = 0
    ) {
        val opcionesBase = RequestOptions()
            .placeholder(R.drawable.ic_imagen)
            .error(R.drawable.ic_imagen)

        // transform() devuelve una nueva instancia; hay que conservar el resultado.
        val opciones = if (esquinasDp > 0) {
            val radioPx = (esquinasDp * contexto.resources.displayMetrics.density).roundToInt()
            opcionesBase.transform(RoundedCorners(radioPx))
        } else {
            opcionesBase
        }

        val enlace = url?.trim()
        val carga = if (enlace.isNullOrEmpty()) {
            Glide.with(imageView).load(R.drawable.ic_imagen)
        } else {
            Glide.with(imageView).load(enlace)
        }
        carga.apply(opciones).into(imageView)
    }
}
