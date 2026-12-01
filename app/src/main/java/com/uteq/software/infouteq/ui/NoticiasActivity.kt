package com.uteq.software.infouteq.ui

import androidx.activity.viewModels
import com.uteq.software.infouteq.R
import com.uteq.software.infouteq.adapters.NoticiaAdapter
import com.uteq.software.infouteq.data.SupabaseManager
import com.uteq.software.infouteq.models.Noticia
import com.uteq.software.infouteq.ui.base.ListadoActivity
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order

/** Últimas 10 noticias institucionales, de la más reciente a la más antigua. */
class NoticiasActivity : ListadoActivity<Noticia>() {

    override val idDiseno = R.layout.activity_noticias
    override val idContenedorRaiz = R.id.pantallaNoticias
    override val idRecarga = R.id.recargaNoticias
    override val idListado = R.id.listadoNoticias
    override val idCargando = R.id.cargandoNoticias
    override val idBloqueVacio = R.id.bloqueVacioNoticias
    override val idMensajeVacio = R.id.mensajeVacioNoticias
    override val mensajeVacioRes = R.string.vacio_noticias
    override val mensajeErrorRes = R.string.error_cargar_noticias

    override val modelo: NoticiasViewModel by viewModels()
    override val adaptador: NoticiaAdapter by lazy { NoticiaAdapter(this) }

    override fun consulta(): suspend () -> List<Noticia> = {
        SupabaseManager.cliente
            .from("noticias")
            .select {
                order("fecha_publicacion", Order.DESCENDING)
                limit(10)
            }
            .decodeList()
    }
}
