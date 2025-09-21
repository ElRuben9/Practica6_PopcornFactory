package com.example.popcorn_gutierrezruben

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.compose.runtime.savedinstancestate.savedInstanceState

class DetallePelicula : AppCompatActivity() {
    override fun onCreate(saveInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detalle_pelicula)

        val ivPeliculaImagen: ImageView = findViewById(R.id.iv_pelicula_imagen)
        val tvNombrePelicula: TextView = findViewById(R.id.tv_nombre_pelicula)
        val tvPeliculaDescripcion: TextView = findViewById(R.id.tv_pelicula_desc)

        val bundle = intent.extras
        if (bundle != null) {
            ivPeliculaImagen.setImageResource(bundle.getInt("header"))
            tvNombrePelicula.text = bundle.getString("nombre")
            tvPeliculaDescripcion.text = bundle.getString("sinopsis")
        }
    }


}