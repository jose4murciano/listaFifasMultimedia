package com.example.listafifas.ui.juegos.vistas.dialogos

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.example.listafifas.databinding.DialogJuegoBinding
import com.example.listafifas.dominio.modelos.ArgumentosJuego
import com.example.listafifas.dominio.modelos.Juego

class DialogEditarJuego(
    val juegoAEditar: Juego,
    val alEditarJuego: (Juego) -> Unit
) : DialogFragment() {

    init {
        // Preparamos el Bundle con los datos actuales, como hace el profesor.
        val argumentos = Bundle().apply {
            putString(ArgumentosJuego.ARGUMENTO_NOMBRE, juegoAEditar.nombre)
            putString(ArgumentosJuego.ARGUMENTO_PLATAFORMA, juegoAEditar.plataforma)
            putString(ArgumentosJuego.ARGUMENTO_ANIO, juegoAEditar.anio)
            putString(ArgumentosJuego.ARGUMENTO_PRECIO, juegoAEditar.precio)
            putString(ArgumentosJuego.ARGUMENTO_IMAGEN, juegoAEditar.imagen)
        }
        this.arguments = argumentos
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val constructor = AlertDialog.Builder(requireContext())
        val binding = DialogJuegoBinding.inflate(requireActivity().layoutInflater)

        rellenarDatos(binding)

        constructor
            .setTitle("Editar juego")
            .setView(binding.root)
            .setPositiveButton("Aceptar") { dialogo, _ ->
                val juegoEditado = leerDatos(binding)
                if (juegoEditado.nombre.isEmpty() ||
                    juegoEditado.plataforma.isEmpty() ||
                    juegoEditado.anio.isEmpty() ||
                    juegoEditado.precio.isEmpty()
                ) {
                    Toast.makeText(requireContext(), "Algún campo está vacío", Toast.LENGTH_LONG).show()
                    dialogo.cancel()
                } else {
                    alEditarJuego(juegoEditado)
                }
            }
            .setNegativeButton("Cancelar") { dialogo, _ ->
                dialogo.cancel()
            }

        return constructor.create()
    }

    private fun rellenarDatos(binding: DialogJuegoBinding) {
        val args = arguments
        if (args != null) {
            binding.txtNombre.setText(args.getString(ArgumentosJuego.ARGUMENTO_NOMBRE))
            binding.txtPlataforma.setText(args.getString(ArgumentosJuego.ARGUMENTO_PLATAFORMA))
            binding.txtAnio.setText(args.getString(ArgumentosJuego.ARGUMENTO_ANIO))
            binding.txtPrecio.setText(args.getString(ArgumentosJuego.ARGUMENTO_PRECIO))
            binding.txtImagen.setText(args.getString(ArgumentosJuego.ARGUMENTO_IMAGEN))
        }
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