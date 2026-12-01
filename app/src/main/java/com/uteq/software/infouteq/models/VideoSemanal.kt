package com.uteq.software.infouteq.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject

/**
 * Video del resumen semanal publicado en la tabla public.videos_youtube.
 * El esquema se conserva con [SerialName]; la clase usa nombres propios.
 */
@Serializable
data class VideoSemanal(
    @SerialName("id") val identificador: Long? = null,
    @SerialName("titulo") val titular: String? = null,
    @SerialName("fecha_publicacion") val fecha: String? = null,
    @SerialName("url") val vinculo: String? = null,
    @SerialName("imagen") val portada: String? = null,
    @SerialName("datos_api") val metadatos: JsonObject? = null
) {
    /** Indica si el registro trae una imagen utilizable para la fila. */
    val tienePortada: Boolean
        get() = !portada.isNullOrBlank()
}
