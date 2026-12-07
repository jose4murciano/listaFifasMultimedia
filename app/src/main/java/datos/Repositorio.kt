package com.example.listafifas.datos

import com.example.listafifas.dominio.modelos.Juego
import com.example.listafifas.dominio.modelos.Plataforma

object Repositorio {
    val listaJuegos: List<Juego> = listOf(
        Juego("FIFA 19", "PS4", "2018", "19.99", "fifa19"),
        Juego("FIFA 20", "PS4", "2019", "24.99", "fifa20"),
        Juego("FIFA 21", "Xbox One", "2020", "29.99", "fifa21"),
        Juego("FIFA 22", "PS5", "2021", "34.99", "fifa22"),
        Juego("FIFA 23", "PC", "2022", "39.99", "fifa23")
    )

    val listaPlataformas: List<Plataforma> = listOf(
        Plataforma("PS4"),
        Plataforma("PS5"),
        Plataforma("Xbox One"),
        Plataforma("Xbox Series"),
        Plataforma("PC"),
        Plataforma("Switch")
    )
}