package com.uteq.software.infouteq.adapters

import android.content.Context
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import com.uteq.software.infouteq.R
import com.uteq.software.infouteq.models.VideoSemanal
import com.uteq.software.infouteq.utils.Enlaces
import com.uteq.software.infouteq.utils.Fechas
import com.uteq.software.infouteq.utils.Imagenes

/** Filas de resúmenes semanales con portada pulsable y enlace de YouTube. */
class VideoAdapter(contexto: Context) :
    AdaptadorLista<VideoSemanal>(contexto, R.layout.item_video) {

    override fun crearSoporte(fila: View): Soporte = Fila(fila)

    override fun componer(soporte: Soporte, elemento: VideoSemanal) {
        val fila = soporte as Fila
        val titular = elemento.titular?.trim().takeUnless { it.isNullOrEmpty() }
            ?: contexto.getString(R.string.sin_titulo)

        fila.titulo.text = titular
        fila.fecha.text = Fechas.publicacion(contexto, elemento.fecha)
        fila.portada.contentDescription =
            contexto.getString(R.string.desc_portada_video, titular)
        fila.marco.contentDescription =
            contexto.getString(R.string.desc_reproducir_video, titular)

        Imagenes.cargar(
            contexto = contexto,
            url = elemento.portada,
            imageView = fila.portada,
            esquinasDp = 16
        )

        fila.marco.setOnClickListener { Enlaces.abrir(contexto, elemento.vinculo) }

        Enlaces.enlazar(
            texto = fila.vinculo,
            destino = elemento.vinculo,
            descripcion = contexto.getString(R.string.desc_enlace_video)
        )
    }

    private class Fila(raiz: View) : Soporte(raiz) {
        val titulo: TextView = raiz.findViewById(R.id.tituloVideo)
        val marco: FrameLayout = raiz.findViewById(R.id.marcoVideo)
        val portada: ImageView = raiz.findViewById(R.id.fotoVideo)
        val fecha: TextView = raiz.findViewById(R.id.fechaVideo)
        val vinculo: TextView = raiz.findViewById(R.id.vinculoVideo)
    }
}
