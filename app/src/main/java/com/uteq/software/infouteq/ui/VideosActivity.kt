package com.uteq.software.infouteq.ui

import androidx.activity.viewModels
import com.uteq.software.infouteq.R
import com.uteq.software.infouteq.adapters.VideoAdapter
import com.uteq.software.infouteq.data.SupabaseManager
import com.uteq.software.infouteq.models.VideoSemanal
import com.uteq.software.infouteq.ui.base.ListadoActivity
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order

/** Últimos 10 videos de resúmenes semanales, ordenados por fecha descendente. */
class VideosActivity : ListadoActivity<VideoSemanal>() {

    override val idDiseno = R.layout.activity_videos
    override val idContenedorRaiz = R.id.pantallaVideos
    override val idRecarga = R.id.recargaVideos
    override val idListado = R.id.listadoVideos
    override val idCargando = R.id.cargandoVideos
    override val idBloqueVacio = R.id.bloqueVacioVideos
    override val idMensajeVacio = R.id.mensajeVacioVideos
    override val mensajeVacioRes = R.string.vacio_videos
    override val mensajeErrorRes = R.string.error_cargar_videos

    override val modelo: VideosViewModel by viewModels()
    override val adaptador: VideoAdapter by lazy { VideoAdapter(this) }

    override fun consulta(): suspend () -> List<VideoSemanal> = {
        SupabaseManager.cliente
            .from("videos_youtube")
            .select {
                order("fecha_publicacion", Order.DESCENDING)
                limit(10)
            }
            .decodeList()
    }
}
