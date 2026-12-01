package com.uteq.software.infouteq.ui

import androidx.activity.viewModels
import com.uteq.software.infouteq.R
import com.uteq.software.infouteq.adapters.RevistaAdapter
import com.uteq.software.infouteq.data.SupabaseManager
import com.uteq.software.infouteq.models.Revista
import com.uteq.software.infouteq.ui.base.ListadoActivity
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order

/** Últimas 10 revistas, ordenadas por año y mes descendentes. */
class RevistasActivity : ListadoActivity<Revista>() {

    override val idDiseno = R.layout.activity_revistas
    override val idContenedorRaiz = R.id.pantallaRevistas
    override val idRecarga = R.id.recargaRevistas
    override val idListado = R.id.listadoRevistas
    override val idCargando = R.id.cargandoRevistas
    override val idBloqueVacio = R.id.bloqueVacioRevistas
    override val idMensajeVacio = R.id.mensajeVacioRevistas
    override val mensajeVacioRes = R.string.vacio_revistas
    override val mensajeErrorRes = R.string.error_cargar_revistas

    override val modelo: RevistasViewModel by viewModels()
    override val adaptador: RevistaAdapter by lazy { RevistaAdapter(this) }

    override fun consulta(): suspend () -> List<Revista> = {
        SupabaseManager.cliente
            .from("revistas")
            .select {
                order("anio", Order.DESCENDING)
                order("mes", Order.DESCENDING)
                limit(10)
            }
            .decodeList()
    }
}
