package com.example.listafifas.ui.juegos.adaptador

import androidx.recyclerview.widget.RecyclerView
import com.example.listafifas.databinding.ItemPlataformaBinding
import com.example.listafifas.dominio.modelos.Plataforma

class HolderPlataforma(
    var binding: ItemPlataformaBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun pintar(plataforma: Plataforma) {
        binding.txtviewNombrePlataforma.text = plataforma.nombre
    }
}