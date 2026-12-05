package com.example.fimazaapp

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout

    private fun cargarDatosEjemplo() {
        val db = FirebaseFirestore.getInstance()

        db.collection("reservas").limit(1).get().addOnSuccessListener { snap ->
            if (snap.isEmpty) {
                val reservas = listOf(
                    hashMapOf("clienteNombre" to "Ana Torres",    "telefono" to "987654321", "producto" to "Fimaza Runner", "talla" to 38, "fechaReserva" to "2026-12-10", "cantidadPares" to 1, "estadoReserva" to "CONFIRMADO", "puntoEntrega" to "Tienda Fimaza Jockey Plaza", "latitud" to -12.0847, "longitud" to -76.9770),
                    hashMapOf("clienteNombre" to "Luis Ramírez",  "telefono" to "912345678", "producto" to "Fimaza Street", "talla" to 42, "fechaReserva" to "2026-12-15", "cantidadPares" to 2, "estadoReserva" to "PENDIENTE",   "puntoEntrega" to "Tienda Fimaza Miraflores",   "latitud" to -12.1219, "longitud" to -77.0297),
                    hashMapOf("clienteNombre" to "Carla Mendoza", "telefono" to "955123456", "producto" to "Fimaza Retro",  "talla" to 36, "fechaReserva" to "2026-12-08", "cantidadPares" to 1, "estadoReserva" to "FINALIZADO",  "puntoEntrega" to "Tienda Fimaza Salaverry",    "latitud" to -12.0890, "longitud" to -77.0520)
                )
                reservas.forEach { db.collection("reservas").add(it) }
            }
        }

        db.collection("contactos").limit(1).get().addOnSuccessListener { snap ->
            if (snap.isEmpty) {
                val contactos = listOf(
                    hashMapOf("nombre" to "María López",    "correo" to "maria@gmail.com",   "celular" to "987111222", "edad" to 25),
                    hashMapOf("nombre" to "Carlos Flores",  "correo" to "carlos@gmail.com",  "celular" to "912333444", "edad" to 30),
                    hashMapOf("nombre" to "Sofía Quispe",   "correo" to "sofia@gmail.com",   "celular" to "955555666", "edad" to 22)
                )
                contactos.forEach { db.collection("contactos").add(it) }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        drawerLayout = findViewById(R.id.drawerLayout)
        val navigationView = findViewById<NavigationView>(R.id.navigationView)

        // El ícono de hamburguesa que abre/cierra el drawer
        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar,
            R.string.nav_open, R.string.nav_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Muestra el nombre y correo del usuario en la cabecera del drawer
        val header = navigationView.getHeaderView(0)
        val txtUsuario = header.findViewById<TextView>(R.id.txtUsuario)
        val txtCorreo = header.findViewById<TextView>(R.id.txtCorreo)
        val usuario = FirebaseAuth.getInstance().currentUser
        if (usuario != null) {
            txtCorreo.text = usuario.email
            txtUsuario.text = usuario.email // mientras llega el nombre
            FirebaseFirestore.getInstance()
                .collection("usuarios")
                .document(usuario.uid)
                .get()
                .addOnSuccessListener { doc ->
                    val nombre = doc.getString("nombre")
                    if (!nombre.isNullOrEmpty()) txtUsuario.text = nombre
                }
        }

        cargarDatosEjemplo()

        // Carga el Fragment de Inicio por defecto
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, InicioFragment())
                .commit()
            navigationView.setCheckedItem(R.id.nav_inicio)
        }

        // Maneja los clics del menú
        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_inicio -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, InicioFragment())
                        .commit()
                }
                R.id.nav_reservas -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, ReservasFragment())
                        .commit()
                }
                R.id.nav_catalogo -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, CatalogoFragment())
                        .commit()
                }
                R.id.nav_nosotros -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, NosotrosFragment())
                        .commit()
                }
                R.id.nav_contactos -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, ContactosFragment())
                        .commit()
                }
                R.id.nav_logout -> {
                    // Cierra la sesión en Firebase y vuelve al Login
                    FirebaseAuth.getInstance().signOut()
                    val intent = Intent(this, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
            }
            drawerLayout.closeDrawers()
            true
        }
    }
}