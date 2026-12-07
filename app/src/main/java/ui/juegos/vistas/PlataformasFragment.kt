package com.example.listafifas.ui.juegos.vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.listafifas.databinding.FragmentPlataformasBinding
import com.example.listafifas.datos.DaoJuegos
import com.example.listafifas.ui.juegos.adaptador.AdaptadorPlataforma

class PlataformasFragment : Fragment() {
    lateinit var binding: FragmentPlataformasBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPlataformasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.rvPlataformas.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.rvPlataformas.adapter =
            AdaptadorPlataforma(DaoJuegos.miDao.obtenerPlataformas())
    }
}