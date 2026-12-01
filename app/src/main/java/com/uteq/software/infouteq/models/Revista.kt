package com.uteq.software.infouteq.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject

/**
 * Fila de la tabla public.revistas.
 * [gestion] corresponde a la columna anio y [periodo] a la columna mes.
 */
@Serializable
data class Revista(
    @SerialName("id") val identificador: Long? = null,
    @SerialName("titulo") val titular: String? = null,
    @SerialName("anio") val gestion: Int? = null,
    @SerialName("mes") val periodo: Int? = null,
    @SerialName("url") val vinculo: String? = null,
    @SerialName("imagen") val portada: String? = null,
    @SerialName("datos_api") val metadatos: JsonObject? = null
)
