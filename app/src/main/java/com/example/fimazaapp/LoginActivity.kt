package com.example.fimazaapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val tilUsuario = findViewById<TextInputLayout>(R.id.tilUsuario)
        val tilContrasena = findViewById<TextInputLayout>(R.id.tilContrasena)
        val etUsuario = findViewById<EditText>(R.id.etUsuario)
        val etContrasena = findViewById<EditText>(R.id.etContrasena)
        val btnIngresar = findViewById<Button>(R.id.btnIngresar)

        btnIngresar.setOnClickListener {
            val usuario = etUsuario.text.toString().trim()
            val contrasena = etContrasena.text.toString()

            var valido = true

            if (usuario.isEmpty()) {
                tilUsuario.error = "Ingrese su usuario"
                valido = false
            } else {
                tilUsuario.error = null
            }

            if (contrasena.isEmpty()) {
                tilContrasena.error = "Ingrese su contraseña"
                valido = false
            } else {
                tilContrasena.error = null
            }

            if (!valido) {
                return@setOnClickListener
            }

            if (usuario == "admin" && contrasena == "1234") {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                tilContrasena.error = "Usuario o contraseña incorrectos"
                Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
