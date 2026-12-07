package com.example.listafifas.ui.juegos.vistas.dialogos

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment

class DialogBorrarJuego(
    val posicion: Int,
    val nombre: String,
    val alConfirmarBorrado: (Int) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val constructor = AlertDialog.Builder(requireContext())
        constructor.setMessage("¿Deseas borrar el juego $nombre?")
            .setPositiveButton("Sí") { _, _ ->
                alConfirmarBorrado(posicion)
            }
            .setNegativeButton("No") { dialogo, _ ->
                dialogo.dismiss()
            }
        return constructor.create()
    }
}