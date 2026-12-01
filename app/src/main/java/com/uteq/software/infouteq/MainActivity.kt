package com.uteq.software.infouteq

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.uteq.software.infouteq.ui.NoticiasActivity
import com.uteq.software.infouteq.ui.RevistasActivity
import com.uteq.software.infouteq.ui.VideosActivity
import com.uteq.software.infouteq.utils.Ventana

/** Menú principal con acceso a los tres listados institucionales. */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Ventana.configurar(this)
        setContentView(R.layout.activity_main)
        Ventana.aplicarInsets(findViewById(R.id.pantallaMenu))

        val destinos = mapOf(
            R.id.accesoNoticias to NoticiasActivity::class.java,
            R.id.accesoVideos to VideosActivity::class.java,
            R.id.accesoRevistas to RevistasActivity::class.java
        )

        destinos.forEach { (id, pantalla) ->
            findViewById<View>(id).setOnClickListener { navegar(pantalla) }
        }
    }

    private fun navegar(pantalla: Class<out Activity>) {
        startActivity(Intent(this, pantalla))
    }
}
