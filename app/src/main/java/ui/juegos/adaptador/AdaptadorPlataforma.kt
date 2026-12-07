package com.example.listafifas.ui.juegos.adaptador

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.listafifas.databinding.ItemPlataformaBinding
import com.example.listafifas.dominio.modelos.Plataforma

class AdaptadorPlataforma(
    var listaPlataformas: List<Plataforma>
) : RecyclerView.Adapter<HolderPlataforma>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HolderPlataforma {
        val inflador = LayoutInflater.from(parent.context)
        val binding = ItemPlataformaBinding.inflate(inflador, parent, false)
        return HolderPlataforma(binding)
    }

    override fun onBindViewHolder(holder: HolderPlataforma, position: Int) {
        holder.pintar(listaPlataformas[position])
    }

    override fun getItemCount(): Int = listaPlataformas.size
}