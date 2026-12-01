package com.uteq.software.infouteq.adapters

import android.content.Context
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.uteq.software.infouteq.R
import com.uteq.software.infouteq.models.Revista
import com.uteq.software.infouteq.utils.Enlaces
import com.uteq.software.infouteq.utils.Fechas
import com.uteq.software.infouteq.utils.Imagenes

/** Filas de revistas: portada a la izquierda y datos de la edición a la derecha. */
class RevistaAdapter(contexto: Context) :
    AdaptadorLista<Revista>(contexto, R.layout.item_revista) {

    override fun crearSoporte(fila: View): Soporte = Fila(fila)

    override fun componer(soporte: Soporte, elemento: Revista) {
        val fila = soporte as Fila
        val titular = elemento.titular?.trim().takeUnless { it.isNullOrEmpty() }
            ?: contexto.getString(R.string.sin_titulo)

        fila.titulo.text = titular
        fila.fecha.text = Fechas.anioMes(contexto, elemento.gestion, elemento.periodo)
        fila.portada.contentDescription =
            contexto.getString(R.string.desc_portada_revista, titular)

        // La portada de la revista conserva las esquinas rectas del diseño UTEQ.
        Imagenes.cargar(
            contexto = contexto,
            url = elemento.portada,
            imageView = fila.portada,
            esquinasDp = 0
        )

        Enlaces.enlazar(
            texto = fila.vinculo,
            destino = elemento.vinculo,
            descripcion = contexto.getString(R.string.desc_enlace_revista)
        )
    }

    private class Fila(raiz: View) : Soporte(raiz) {
        val portada: ImageView = raiz.findViewById(R.id.fotoRevista)
        val titulo: TextView = raiz.findViewById(R.id.tituloRevista)
        val fecha: TextView = raiz.findViewById(R.id.fechaRevista)
        val vinculo: TextView = raiz.findViewById(R.id.vinculoRevista)
    }
}
