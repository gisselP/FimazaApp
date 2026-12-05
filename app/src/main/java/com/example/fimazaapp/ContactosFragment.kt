package com.example.fimazaapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.firebase.firestore.FirebaseFirestore

class ContactosFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_contactos, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etNombre  = view.findViewById<EditText>(R.id.etNombre)
        val etCorreo  = view.findViewById<EditText>(R.id.etCorreo)
        val etCelular = view.findViewById<EditText>(R.id.etCelular)
        val etEdad    = view.findViewById<EditText>(R.id.etEdad)
        val btnEnviar  = view.findViewById<Button>(R.id.btnEnviar)
        val btnLimpiar = view.findViewById<Button>(R.id.btnLimpiar)

        btnLimpiar.setOnClickListener {
            etNombre.text.clear()
            etCorreo.text.clear()
            etCelular.text.clear()
            etEdad.text.clear()
        }

        btnEnviar.setOnClickListener {
            val nombre  = etNombre.text.toString().trim()
            val correo  = etCorreo.text.toString().trim()
            val celular = etCelular.text.toString().trim()
            val edadStr = etEdad.text.toString().trim()

            if (nombre.isEmpty() || correo.isEmpty() || celular.isEmpty() || edadStr.isEmpty()) {
                Toast.makeText(requireContext(), "Por favor complete todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                Toast.makeText(requireContext(), "Ingrese un correo válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val edad = edadStr.toIntOrNull()
            if (edad == null || edad <= 0 || edad > 120) {
                Toast.makeText(requireContext(), "Ingrese una edad válida", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (celular.length != 9) {
                Toast.makeText(requireContext(), "El celular debe tener 9 dígitos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val datos = hashMapOf(
                "nombre"  to nombre,
                "correo"  to correo,
                "celular" to celular,
                "edad"    to edad
            )

            FirebaseFirestore.getInstance().collection("contactos")
                .add(datos)
                .addOnSuccessListener {
                    Toast.makeText(requireContext(), "Mensaje enviado correctamente", Toast.LENGTH_SHORT).show()
                    etNombre.text.clear()
                    etCorreo.text.clear()
                    etCelular.text.clear()
                    etEdad.text.clear()
                }
                .addOnFailureListener { e ->
                    Toast.makeText(requireContext(), "Error al enviar: ${e.message}", Toast.LENGTH_SHORT).show()
                }
        }
    }
}
