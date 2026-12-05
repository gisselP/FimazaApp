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