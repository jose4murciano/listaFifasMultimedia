package com.example.listafifas.ui.juegos.adaptador

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.listafifas.databinding.ItemJuegoBinding
import com.example.listafifas.dominio.modelos.Juego

class AdaptadorJuego(
    var listaJuegos: MutableList<Juego>,
    var alBorrar: (Int) -> Unit,
    var alEditar: (Int) -> Unit
) : RecyclerView.Adapter<HolderJuego>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HolderJuego {
        val inflador = LayoutInflater.from(parent.context)
        val binding = ItemJuegoBinding.inflate(inflador, parent, false)
        return HolderJuego(binding, alBorrar, alEditar)
    }

    override fun onBindViewHolder(holder: HolderJuego, position: Int) {
        holder.pintar(listaJuegos[position])
    }

    override fun getItemCount(): Int = listaJuegos.size
}