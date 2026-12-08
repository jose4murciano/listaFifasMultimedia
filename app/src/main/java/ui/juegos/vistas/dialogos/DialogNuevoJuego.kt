package com.example.listafifas.ui.juegos.vistas.dialogos

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.example.listafifas.databinding.DialogJuegoBinding
import com.example.listafifas.dominio.modelos.Juego

class DialogNuevoJuego(
    val alAnadirJuego: (Juego) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val constructor = AlertDialog.Builder(requireContext())
        val binding = DialogJuegoBinding.inflate(requireActivity().layoutInflater)

        constructor
            .setTitle("Nuevo juego")
            .setView(binding.root)
            .setPositiveButton("Añadir") { dialogo, _ ->
                val nuevoJuego = leerDatos(binding)
                if (nuevoJuego.nombre.isEmpty() ||
                    nuevoJuego.plataforma.isEmpty() ||
                    nuevoJuego.anio.isEmpty() ||
                    nuevoJuego.precio.isEmpty()
                ) {
                    Toast.makeText(requireContext(), "Algún campo está vacío", Toast.LENGTH_LONG).show()
                    dialogo.cancel()
                } else {
                    alAnadirJuego(nuevoJuego)
                }
            }
            .setNegativeButton("Cancelar") { dialogo, _ ->
                dialogo.cancel()
            }

        return constructor.create()
    }

    private fun leerDatos(binding: DialogJuegoBinding): Juego {
        return Juego(
            binding.txtNombre.text.toString().trim(),
            binding.txtPlataforma.text.toString().trim(),
            binding.txtAnio.text.toString().trim(),
            binding.txtPrecio.text.toString().trim(),
            binding.txtImagen.text.toString().trim()
        )
    }
}