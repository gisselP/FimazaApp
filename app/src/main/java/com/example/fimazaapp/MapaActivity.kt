package com.example.fimazaapp

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MapaActivity : AppCompatActivity() {

    private var map: GoogleMap? = null
    private lateinit var punto: LatLng
    private var nombrePunto: String = "Punto de entrega"

    private val locationClient by lazy { LocationServices.getFusedLocationProviderClient(this) }

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permisos ->
        val concedido = permisos.values.any { it }
        if (concedido) {
            activarUbicacionActual()
            centrarEnUbicacionActual()
        } else {
            Toast.makeText(
                this,
                "Permiso de ubicación denegado. Se mostrará solo el punto de entrega.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mapa)

        nombrePunto = intent.getStringExtra(EXTRA_PUNTO) ?: nombrePunto
        punto = LatLng(
            intent.getDoubleExtra(EXTRA_LATITUD, -12.0464),
            intent.getDoubleExtra(EXTRA_LONGITUD, -77.0428)
        )

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarMapa)
        toolbar.title = nombrePunto
        toolbar.setNavigationOnClickListener { finish() }

        findViewById<FloatingActionButton>(R.id.fabMiUbicacion).setOnClickListener {
            if (tienePermisoUbicacion()) {
                activarUbicacionActual()
                centrarEnUbicacionActual()
            } else {
                solicitarPermisos()
            }
        }

        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.mapFragment) as? SupportMapFragment

        mapFragment?.getMapAsync { googleMap ->
            map = googleMap
            googleMap.addMarker(MarkerOptions().position(punto).title(nombrePunto))
            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(punto, 15f))

            if (tienePermisoUbicacion()) {
                activarUbicacionActual()
            } else {
                solicitarPermisos()
            }
        }
    }

    private fun tienePermisoUbicacion(): Boolean =
        ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED

    private fun solicitarPermisos() {
        permissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            )
        )
    }

    private fun activarUbicacionActual() {
        if (!tienePermisoUbicacion()) return
        try {
            map?.isMyLocationEnabled = true
        } catch (e: SecurityException) {
            // El permiso pudo ser revocado entre la verificación y la llamada.
        }
    }

    private fun centrarEnUbicacionActual() {
        if (!tienePermisoUbicacion()) return
        try {
            locationClient.lastLocation.addOnSuccessListener { ubicacion ->
                if (ubicacion != null) {
                    val actual = LatLng(ubicacion.latitude, ubicacion.longitude)
                    map?.animateCamera(CameraUpdateFactory.newLatLngZoom(actual, 16f))
                }
            }
        } catch (e: SecurityException) {
            // Permiso denegado; se mantiene el punto de entrega.
        }
    }

    companion object {
        const val EXTRA_LATITUD = "extra_latitud"
        const val EXTRA_LONGITUD = "extra_longitud"
        const val EXTRA_PUNTO = "extra_punto"
    }
}
