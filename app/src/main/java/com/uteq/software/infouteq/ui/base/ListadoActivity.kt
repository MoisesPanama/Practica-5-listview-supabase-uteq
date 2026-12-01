package com.uteq.software.infouteq.ui.base

import android.os.Bundle
import android.view.View
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.annotation.StringRes
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.uteq.software.infouteq.R
import com.uteq.software.infouteq.adapters.AdaptadorLista
import com.uteq.software.infouteq.utils.SupabaseErrorHandler
import com.uteq.software.infouteq.utils.Ventana
import kotlinx.coroutines.launch

/**
 * Comportamiento común de los tres listados: carga, recarga con gesto,
 * estado vacío, progreso, errores con reintento y conservación al girar.
 */
abstract class ListadoActivity<T : Any> : AppCompatActivity() {

    protected abstract val idDiseno: Int
    protected abstract val idContenedorRaiz: Int
    protected abstract val idRecarga: Int
    protected abstract val idListado: Int
    protected abstract val idCargando: Int
    protected abstract val idBloqueVacio: Int
    protected abstract val idMensajeVacio: Int

    protected abstract val modelo: ListadoViewModel<T>
    protected abstract val adaptador: AdaptadorLista<T>

    @get:StringRes
    protected abstract val mensajeVacioRes: Int

    @get:StringRes
    protected abstract val mensajeErrorRes: Int

    /** Consulta remota que ejecutará el modelo; no debe capturar la Activity. */
    protected abstract fun consulta(): suspend () -> List<T>

    private lateinit var recarga: SwipeRefreshLayout
    private lateinit var cargando: ProgressBar
    private lateinit var bloqueVacio: View
    private lateinit var mensajeVacio: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Ventana.configurar(this)
        setContentView(idDiseno)
        Ventana.aplicarInsets(findViewById(idContenedorRaiz))

        recarga = findViewById(idRecarga)
        cargando = findViewById(idCargando)
        bloqueVacio = findViewById(idBloqueVacio)
        mensajeVacio = findViewById(idMensajeVacio)
        findViewById<ListView>(idListado).adapter = adaptador

        recarga.setColorSchemeResources(R.color.verde_uteq)
        recarga.setProgressBackgroundColorSchemeResource(R.color.superficie)
        recarga.setOnRefreshListener {
            if (!modelo.cargar(forzar = true)) recarga.isRefreshing = false
        }

        modelo.preparar(consulta())
        pintarEstado(modelo.estado.value)

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                modelo.estado.collect { estado ->
                    pintarEstado(estado)
                    if (estado is EstadoLista.Fallo) {
                        modelo.tomarError()?.let(::avisarError)
                    }
                }
            }
        }

        // En la primera creación carga; al girar, el ViewModel ya tiene datos y no repite la consulta.
        modelo.cargar()
    }

    private fun pintarEstado(estado: EstadoLista<T>) {
        when (estado) {
            EstadoLista.Inicial -> {
                cargando.isVisible = true
                recarga.isRefreshing = false
                bloqueVacio.isVisible = false
            }

            is EstadoLista.Cargando -> {
                adaptador.reemplazar(estado.previos)
                cargando.isVisible = estado.previos.isEmpty()
                recarga.isRefreshing = estado.previos.isNotEmpty()
                mostrarVacio(estado.previos.isEmpty(), mensajeVacioRes)
            }

            is EstadoLista.Listo -> {
                adaptador.reemplazar(estado.datos)
                cargando.isVisible = false
                recarga.isRefreshing = false
                mostrarVacio(estado.datos.isEmpty(), mensajeVacioRes)
            }

            is EstadoLista.Fallo -> {
                adaptador.reemplazar(estado.previos)
                cargando.isVisible = false
                recarga.isRefreshing = false
                mostrarVacio(estado.previos.isEmpty(), mensajeErrorRes)
            }
        }
    }

    private fun mostrarVacio(visible: Boolean, @StringRes texto: Int) {
        bloqueVacio.isVisible = visible
        if (visible) {
            mensajeVacio.setText(texto)
        }
    }

    private fun avisarError(causa: Throwable) {
        if (isFinishing || isDestroyed) return
        SupabaseErrorHandler.mostrar(this, causa) {
            modelo.cargar(forzar = true)
        }
    }
}
