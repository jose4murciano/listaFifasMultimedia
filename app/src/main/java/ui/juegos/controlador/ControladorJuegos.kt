package com.example.listafifas.ui.juegos.controlador

import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.listafifas.datos.DaoJuegos
import com.example.listafifas.dominio.modelos.Juego
import com.example.listafifas.ui.juegos.adaptador.AdaptadorJuego
import com.example.listafifas.ui.juegos.vistas.JuegosFragment
import com.example.listafifas.ui.juegos.vistas.dialogos.DialogBorrarJuego
import com.example.listafifas.ui.juegos.vistas.dialogos.DialogEditarJuego
import com.example.listafifas.ui.juegos.vistas.dialogos.DialogNuevoJuego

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
        iniciarListeners()
    }

    private fun iniciarListeners() {
        fragmento.binding.btnAnadir.setOnClickListener {
            anadirJuego()
        }
    }

    fun configurarAdaptador() {
        adaptador = AdaptadorJuego(
            listaJuegos,
            { posicion -> borrarJuego(posicion) },
            { posicion -> editarJuego(posicion) }
        )
        fragmento.binding.miRecyclerView.adapter = adaptador
    }

    // ---------- ALTA ----------
    fun anadirJuego() {
        val dialogo = DialogNuevoJuego { juego ->
            alConfirmarAlta(juego)
        }
        dialogo.show(fragmento.parentFragmentManager, "Nuevo juego")
    }

    private fun alConfirmarAlta(juego: Juego) {
        listaJuegos.add(juego)
        adaptador.notifyItemInserted(listaJuegos.lastIndex)
        layoutManager.scrollToPositionWithOffset(listaJuegos.lastIndex, 20)
        Toast.makeText(fragmento.requireContext(), "Juego añadido", Toast.LENGTH_SHORT).show()
    }

    // ---------- EDICIÓN ----------
    fun editarJuego(posicion: Int) {
        val dialogo = DialogEditarJuego(listaJuegos[posicion]) { juegoEditado ->
            alConfirmarEdicion(juegoEditado, posicion)
        }
        dialogo.show(fragmento.parentFragmentManager, "Editar juego")
    }

    private fun alConfirmarEdicion(juegoEditado: Juego, posicion: Int) {
        listaJuegos[posicion] = juegoEditado
        adaptador.notifyItemChanged(posicion)
        Toast.makeText(fragmento.requireContext(), "Juego actualizado", Toast.LENGTH_SHORT).show()
    }

    // ---------- BAJA ----------
    fun borrarJuego(posicion: Int) {
        val dialogo = DialogBorrarJuego(posicion, listaJuegos[posicion].nombre) { pos ->
            alConfirmarBorrado(pos)
        }
        dialogo.show(fragmento.parentFragmentManager, "Borrar juego")
    }

    private fun alConfirmarBorrado(posicion: Int) {
        listaJuegos.removeAt(posicion)
        adaptador.notifyItemRemoved(posicion)
        Toast.makeText(fragmento.requireContext(), "Juego borrado", Toast.LENGTH_SHORT).show()
    }
}