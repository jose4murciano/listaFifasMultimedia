package com.example.listafifas.dominio.interfaces

import com.example.listafifas.dominio.modelos.Juego
import com.example.listafifas.dominio.modelos.Plataforma

interface InterfazDao {
    fun obtenerJuegos(): List<Juego>
    fun obtenerPlataformas(): List<Plataforma>
}