package com.uteq.software.infouteq.ui.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Conserva el resultado de un listado durante los cambios de configuración.
 *
 * La consulta se ejecuta en [viewModelScope], por lo que sobrevive al giro de
 * pantalla y se cancela solo cuando la pantalla se destruye definitivamente.
 */
abstract class ListadoViewModel<T : Any> : ViewModel() {

    private val mutable = MutableStateFlow<EstadoLista<T>>(EstadoLista.Inicial)
    val estado: StateFlow<EstadoLista<T>> = mutable.asStateFlow()

    private var fuente: (suspend () -> List<T>)? = null
    private var errorEntregado = false

    /** Registra la consulta una sola vez; las recreaciones reutilizan la misma. */
    fun preparar(consulta: suspend () -> List<T>) {
        if (fuente == null) fuente = consulta
    }

    /**
     * Lanza la consulta si procede.
     * @param forzar true para reintentar o refrescar aunque ya haya datos.
     * @return true si se inició una consulta nueva.
     */
    fun cargar(forzar: Boolean = false): Boolean {
        if (estado.value is EstadoLista.Cargando) return false
        if (!forzar && estado.value !is EstadoLista.Inicial) return false
        val consulta = fuente ?: return false

        val previos = when (val actual = estado.value) {
            is EstadoLista.Listo -> actual.datos
            is EstadoLista.Fallo -> actual.previos
            is EstadoLista.Cargando -> actual.previos
            EstadoLista.Inicial -> emptyList()
        }

        errorEntregado = false
        mutable.value = EstadoLista.Cargando(previos)

        viewModelScope.launch {
            try {
                val datos = withContext(Dispatchers.IO) { consulta() }
                mutable.value = EstadoLista.Listo(datos)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                mutable.value = EstadoLista.Fallo(e, previos)
            }
        }
        return true
    }

    /** Devuelve el error una sola vez para no repetir el diálogo al girar. */
    fun tomarError(): Throwable? {
        val fallo = estado.value as? EstadoLista.Fallo<*> ?: return null
        if (errorEntregado) return null
        errorEntregado = true
        return fallo.causa
    }
}
