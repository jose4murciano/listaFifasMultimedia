package com.example.listafifas.datos

object RepositorioUsuarios {
    // Usuarios válidos (de momento fijos, en la versión 1.3 será Firebase)
    private val usuarios = mapOf(
        "admin" to "1234",
        "usuario" to "fifa2026"
    )

    fun validar(usuario: String, clave: String): Boolean {
        return usuarios[usuario] == clave
    }
}