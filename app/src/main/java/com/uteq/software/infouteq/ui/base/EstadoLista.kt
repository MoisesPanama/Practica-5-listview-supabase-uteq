package com.uteq.software.infouteq.ui.base

/** Estados posibles de un listado remoto. */
sealed interface EstadoLista<out T> {

    /** Todavía no se ha lanzado ninguna consulta. */
    data object Inicial : EstadoLista<Nothing>

    /** Consulta en curso; [previos] permite seguir mostrando lo ya cargado. */
    data class Cargando<T>(val previos: List<T>) : EstadoLista<T>

    /** Consulta terminada correctamente. */
    data class Listo<T>(val datos: List<T>) : EstadoLista<T>

    /** Falló la consulta; se conserva lo último que se mostró. */
    data class Fallo<T>(val causa: Throwable, val previos: List<T>) : EstadoLista<T>
}
