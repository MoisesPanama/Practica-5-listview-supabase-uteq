package com.uteq.software.infouteq.adapters

import android.content.Context
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.uteq.software.infouteq.R
import com.uteq.software.infouteq.models.Noticia
import com.uteq.software.infouteq.utils.Colores
import com.uteq.software.infouteq.utils.Enlaces
import com.uteq.software.infouteq.utils.Fechas
import com.uteq.software.infouteq.utils.Imagenes

/** Filas de noticias: categoría, titular, portada, fecha y enlace. */
class NoticiaAdapter(contexto: Context) :
    AdaptadorLista<Noticia>(contexto, R.layout.item_noticia) {

    override fun crearSoporte(fila: View): Soporte = Fila(fila)

    override fun componer(soporte: Soporte, elemento: Noticia) {
        val fila = soporte as Fila
        val titular = elemento.titular?.trim().takeUnless { it.isNullOrEmpty() }
            ?: contexto.getString(R.string.sin_titulo)

        fila.categoria.text = elemento.seccion?.trim().takeUnless { it.isNullOrEmpty() }
            ?: contexto.getString(R.string.sin_categoria)
        fila.categoria.setTextColor(Colores.de(contexto, elemento))

        fila.titulo.text = titular
        fila.fecha.text = Fechas.publicacion(contexto, elemento.fecha)
        fila.portada.contentDescription =
            contexto.getString(R.string.desc_portada_noticia, titular)

        Imagenes.cargar(
            contexto = contexto,
            url = elemento.portada,
            imageView = fila.portada,
            esquinasDp = 16
        )

        Enlaces.enlazar(
            texto = fila.vinculo,
            destino = elemento.vinculo,
            descripcion = contexto.getString(R.string.desc_enlace_noticia)
        )
    }

    private class Fila(raiz: View) : Soporte(raiz) {
        val categoria: TextView = raiz.findViewById(R.id.etiquetaCategoria)
        val titulo: TextView = raiz.findViewById(R.id.tituloNoticia)
        val portada: ImageView = raiz.findViewById(R.id.fotoNoticia)
        val fecha: TextView = raiz.findViewById(R.id.fechaNoticia)
        val vinculo: TextView = raiz.findViewById(R.id.vinculoNoticia)
    }
}
