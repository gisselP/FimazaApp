package com.example.fimazaapp

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RegistroActivity : AppCompatActivity() {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val tilNombre = findViewById<TextInputLayout>(R.id.tilNombre)
        val tilCorreo = findViewById<TextInputLayout>(R.id.tilCorreo)
        val tilContrasena = findViewById<TextInputLayout>(R.id.tilContrasena)
        val tilConfirmar = findViewById<TextInputLayout>(R.id.tilConfirmar)
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etCorreo = findViewById<EditText>(R.id.etCorreo)
        val etContrasena = findViewById<EditText>(R.id.etContrasena)
        val etConfirmar = findViewById<EditText>(R.id.etConfirmar)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)
        val tvIrLogin = findViewById<TextView>(R.id.tvIrLogin)

        btnRegistrar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val correo = etCorreo.text.toString().trim()
            val contrasena = etContrasena.text.toString()
            val confirmar = etConfirmar.text.toString()

            var valido = true

            if (nombre.isEmpty()) {
                tilNombre.error = "Ingrese su nombre"
                valido = false
            } else tilNombre.error = null

            if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                tilCorreo.error = "Ingrese un correo válido"
                valido = false
            } else tilCorreo.error = null

            if (contrasena.length < 6) {
                tilContrasena.error = "Mínimo 6 caracteres"
                valido = false
            } else tilContrasena.error = null

            if (confirmar != contrasena) {
                tilConfirmar.error = "Las contraseñas no coinciden"
                valido = false
            } else tilConfirmar.error = null

            if (!valido) return@setOnClickListener

            btnRegistrar.isEnabled = false

            // 1) Crea el usuario en Firebase Authentication
            auth.createUserWithEmailAndPassword(correo, contrasena)
                .addOnSuccessListener { resultado ->
                    val uid = resultado.user?.uid ?: return@addOnSuccessListener

                    // 2) Guarda nombre y correo en Firestore, colección "usuarios"
                    val datos = hashMapOf(
                        "nombre" to nombre,
                        "correo" to correo
                    )
                    db.collection("usuarios").document(uid).set(datos)
                        .addOnCompleteListener {
                            Toast.makeText(this, "Cuenta creada", Toast.LENGTH_SHORT).show()
                            startActivity(Intent(this, MainActivity::class.java))
                            finishAffinity()
                        }
                }
                .addOnFailureListener { error ->
                    btnRegistrar.isEnabled = true
                    val mensaje = if (error is com.google.firebase.auth.FirebaseAuthUserCollisionException) {
                        "Ese correo ya está registrado"
                    } else {
                        "No se pudo crear la cuenta"
                    }
                    Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
                }
        }

        tvIrLogin.setOnClickListener { finish() }
    }
}
