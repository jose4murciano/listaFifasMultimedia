package com.example.listafifas

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.listafifas.databinding.ActivityLoginBinding
import com.example.listafifas.datos.RepositorioUsuarios

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.mainLogin) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        binding.btnEntrar.setOnClickListener {
            intentarLogin()
        }
    }

    private fun intentarLogin() {
        val usuario = binding.editUsuario.text.toString().trim()
        val clave = binding.editClave.text.toString()

        when {
            usuario.isEmpty() || clave.isEmpty() ->
                Toast.makeText(this, "Tienes algún campo vacío", Toast.LENGTH_LONG).show()

            RepositorioUsuarios.validar(usuario, clave) -> {
                Toast.makeText(this, "Bienvenido, $usuario", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }

            else ->
                Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_LONG).show()
        }
    }
}