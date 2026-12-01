package com.uteq.software.infouteq.data

import com.uteq.software.infouteq.BuildConfig
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

/**
 * Cliente único de Supabase para toda la aplicación.
 *
 * La inicialización es perezosa para que, si faltan las credenciales, el error
 * se pueda capturar y mostrar con SupabaseErrorHandler en lugar de cerrar la app.
 */
object SupabaseManager {

    private val url: String = BuildConfig.SUPABASE_URL.trim()
    private val clave: String = BuildConfig.SUPABASE_KEY.trim()

    val configurado: Boolean
        get() = url.isNotEmpty() && clave.isNotEmpty()

    val cliente: SupabaseClient by lazy {
        check(configurado) {
            "Falta configurar SUPABASE_URL y SUPABASE_KEY en local.properties."
        }
        createSupabaseClient(
            supabaseUrl = url,
            supabaseKey = clave
        ) {
            install(Postgrest)
        }
    }
}
