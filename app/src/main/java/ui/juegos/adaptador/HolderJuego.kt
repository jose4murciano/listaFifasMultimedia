package com.example.listafifas.ui.juegos.adaptador

import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.listafifas.databinding.ItemJuegoBinding
import com.example.listafifas.dominio.modelos.Juego

class HolderJuego(
    var binding: ItemJuegoBinding,
    var alBorrar: (Int) -> Unit,
    var alEditar: (Int) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    fun pintar(juego: Juego) {
        binding.txtviewNombre.text = juego.nombre
        binding.txtviewPlataforma.text = juego.plataforma
        binding.txtviewAnio.text = juego.anio
        binding.txtviewPrecio.text = "${juego.precio} €"
        cargarImagen(juego.imagen)
        iniciarListeners()
    }

    /*
    Si la imagen empieza por http, la cargamos como URL.
    Si no, buscamos una imagen con ese nombre en la carpeta drawable.
    Si no existe, ponemos un icono por defecto.
     */
    private fun cargarImagen(imagen: String) {
        val contexto = itemView.context
        if (imagen.startsWith("http")) {
            Glide.with(contexto)
                .load(imagen)
                .centerCrop()
                .error(android.R.drawable.ic_menu_gallery)
                .into(binding.ivJuego)
        } else {
            val idImagen = contexto.resources.getIdentifier(imagen, "drawable", contexto.packageName)
            val recurso = if (idImagen != 0) idImagen else android.R.drawable.ic_menu_gallery
            Glide.with(contexto)
                .load(recurso)
                .centerCrop()
                .into(binding.ivJuego)
        }
    }

    private fun iniciarListeners() {
        binding.btnEditar.setOnClickListener {
            val posicion = bindingAdapterPosition
            if (posicion != RecyclerView.NO_POSITION) {
                alEditar(posicion)
            }
        }

        binding.btnBorrar.setOnClickListener {
            val posicion = bindingAdapterPosition
            if (posicion != RecyclerView.NO_POSITION) {
                alBorrar(posicion)
            }
        }
    }
}