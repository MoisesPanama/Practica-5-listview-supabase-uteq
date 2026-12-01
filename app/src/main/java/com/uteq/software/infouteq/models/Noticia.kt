package com.uteq.software.infouteq.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject

/**
 * Fila de la tabla public.noticias.
 *
 * Los nombres Kotlin son propios y se mapean al esquema con [SerialName];
 * todos los campos admiten nulos para tolerar registros incompletos.
 */
@Serializable
data class Noticia(
    @SerialName("id") val identificador: Long? = null,
    @SerialName("titulo") val titular: String? = null,
    @SerialName("categoria") val seccion: String? = null,
    @SerialName("fecha_publicacion") val fecha: String? = null,
    @SerialName("url") val vinculo: String? = null,
    @SerialName("imagen") val portada: String? = null,
    @SerialName("datos_api") val metadatos: JsonObject? = null
)
