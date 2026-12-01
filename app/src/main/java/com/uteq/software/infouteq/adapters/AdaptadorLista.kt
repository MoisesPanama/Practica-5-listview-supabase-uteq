package com.uteq.software.infouteq.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import androidx.annotation.LayoutRes

/**
 * Base de los adaptadores del proyecto.
 *
 * Centraliza el reciclado de filas y delega en cada subclase la creación del
 * soporte de vistas (ViewHolder) y el pintado de un elemento concreto.
 */
abstract class AdaptadorLista<T : Any>(
    protected val contexto: Context,
    @param:LayoutRes private val disenoFila: Int
) : BaseAdapter() {

    private val elementos = mutableListOf<T>()
    private val inflador = LayoutInflater.from(contexto)

    final override fun getCount(): Int = elementos.size

    final override fun getItem(position: Int): T = elementos[position]

    final override fun getItemId(position: Int): Long = position.toLong()

    final override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val fila = convertView ?: inflador.inflate(disenoFila, parent, false)
        val soporte = (fila.tag as? Soporte) ?: crearSoporte(fila).also { fila.tag = it }
        componer(soporte, elementos[position])
        return fila
    }

    /** Sustituye el contenido actual y avisa al ListView de una sola vez. */
    fun reemplazar(nuevos: List<T>) {
        elementos.clear()
        elementos.addAll(nuevos)
        notifyDataSetChanged()
    }

    protected abstract fun crearSoporte(fila: View): Soporte

    protected abstract fun componer(soporte: Soporte, elemento: T)

    /** Contenedor de las referencias que se reutilizan en cada fila. */
    abstract class Soporte(val raiz: View)
}
