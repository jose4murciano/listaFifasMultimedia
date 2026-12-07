package com.example.listafifas.datos

import com.example.listafifas.dominio.interfaces.InterfazDao
import com.example.listafifas.dominio.modelos.Juego
import com.example.listafifas.dominio.modelos.Plataforma

class DaoJuegos private constructor() : InterfazDao {
    companion object {
        val miDao: DaoJuegos by lazy {
            DaoJuegos()
        }
    }

    override fun obtenerJuegos(): List<Juego> = Repositorio.listaJuegos

    override fun obtenerPlataformas(): List<Plataforma> = Repositorio.listaPlataformas
}