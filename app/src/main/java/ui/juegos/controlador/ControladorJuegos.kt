package com.example.listafifas.ui.juegos.controlador

import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.listafifas.datos.DaoJuegos
import com.example.listafifas.dominio.modelos.Juego
import com.example.listafifas.ui.juegos.adaptador.AdaptadorJuego
import com.example.listafifas.ui.juegos.vistas.JuegosFragment
import com.example.listafifas.ui.juegos.vistas.dialogos.DialogBorrarJuego

class ControladorJuegos(val fragmento: JuegosFragment) {
    lateinit var listaJuegos: MutableList<Juego>
    lateinit var adaptador: AdaptadorJuego
    private lateinit var layoutManager: LinearLayoutManager

    init {
        iniciarDatos()
    }

    private fun iniciarDatos() {
        layoutManager = fragmento.binding.miRecyclerView.layoutManager as LinearLayoutManager
        listaJuegos = DaoJuegos.miDao.obtenerJuegos().toMutableList()
    }

    fun configurarAdaptador() {
        adaptador = AdaptadorJuego(
            listaJuegos,
            { posicion -> borrarJuego(posicion) },
            { posicion -> editarJuego(posicion) }
        )
        fragmento.binding.miRecyclerView.adapter = adaptador
    }

    fun borrarJuego(posicion: Int) {
        val dialogo = DialogBorrarJuego(posicion, listaJuegos[posicion].nombre) { pos ->
            alConfirmarBorrado(pos)
        }
        dialogo.show(fragmento.parentFragmentManager, "Borrar juego")
    }

    private fun alConfirmarBorrado(posicion: Int) {
        listaJuegos.removeAt(posicion)
        adaptador.notifyItemRemoved(posicion)
        Toast.makeText(fragmento.requireContext(), "Juego borrado", Toast.LENGTH_LONG).show()
    }

    fun editarJuego(posicion: Int) {
        Toast.makeText(fragmento.requireContext(), "La edición llega en la versión 1.2", Toast.LENGTH_SHORT).show()
    }
}