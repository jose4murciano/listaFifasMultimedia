package com.example.listafifas.ui.juegos.vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.listafifas.databinding.FragmentJuegosBinding
import com.example.listafifas.ui.juegos.controlador.ControladorJuegos

class JuegosFragment : Fragment() {
    lateinit var controlador: ControladorJuegos
    lateinit var binding: FragmentJuegosBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentJuegosBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        iniciar()
    }

    private fun iniciar() {
        binding.miRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        controlador = ControladorJuegos(this)
        controlador.configurarAdaptador()
    }
}