
package com.example.listafifas.dominio.modelos

class Juego(
    var nombre: String,
    var plataforma: String,
    var anio: String,
    var precio: String,
    var imagen: String
) {
    override fun toString(): String {
        return "Juego(nombre='$nombre', plataforma='$plataforma', anio='$anio', precio='$precio', imagen='$imagen')"
    }
}