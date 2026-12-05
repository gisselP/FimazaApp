package com.example.fimazaapp

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.fimazaapp.data.ReservaRepository
import com.google.android.material.appbar.MaterialToolbar

class DetalleReservaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_reserva)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarDetalle)
        toolbar.setNavigationOnClickListener { finish() }

        val id = intent.getStringExtra(EXTRA_ID) ?: ""

        ReservaRepository.obtenerPorId(id) { reserva ->
            if (reserva == null) {
                Toast.makeText(this, "Reserva no encontrada", Toast.LENGTH_SHORT).show()
                finish()
                return@obtenerPorId
            }

            findViewById<TextView>(R.id.tvDetalleProducto).text = reserva.producto
            findViewById<TextView>(R.id.tvDetalleCliente).text  = reserva.clienteNombre
            findViewById<TextView>(R.id.tvDetalleTelefono).text = reserva.telefono
            findViewById<TextView>(R.id.tvDetalleFecha).text    = reserva.fechaReserva
            findViewById<TextView>(R.id.tvDetalleCantidad).text = "${reserva.cantidadPares} par(es)"
            findViewById<TextView>(R.id.tvDetalleTalla).text    = "Talla ${reserva.talla}"
            findViewById<TextView>(R.id.tvDetallePunto).text    = reserva.puntoEntrega

            val tvEstado = findViewById<TextView>(R.id.tvDetalleEstado)
            tvEstado.text = reserva.estadoReserva.etiqueta
            tvEstado.backgroundTintList = ColorStateList.valueOf(reserva.estadoReserva.colorFondo())
            tvEstado.setTextColor(reserva.estadoReserva.colorTexto())

            findViewById<Button>(R.id.btnVerMapa).setOnClickListener {
                startActivity(Intent(this, MapaActivity::class.java).apply {
                    putExtra(MapaActivity.EXTRA_LATITUD, reserva.latitud)
                    putExtra(MapaActivity.EXTRA_LONGITUD, reserva.longitud)
                    putExtra(MapaActivity.EXTRA_PUNTO, reserva.puntoEntrega)
                })
            }
        }
    }

    companion object {
        const val EXTRA_ID = "extra_id_reserva"
    }
}
