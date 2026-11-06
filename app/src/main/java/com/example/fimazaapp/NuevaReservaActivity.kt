package com.example.fimazaapp

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.fimazaapp.data.EstadoReserva
import com.example.fimazaapp.data.Reserva
import com.example.fimazaapp.data.ReservaRepository
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class NuevaReservaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nueva_reserva)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarNueva)
        toolbar.setNavigationOnClickListener { finish() }

        val tilCliente = findViewById<TextInputLayout>(R.id.tilCliente)
        val tilTelefono = findViewById<TextInputLayout>(R.id.tilTelefono)
        val tilProducto = findViewById<TextInputLayout>(R.id.tilProducto)
        val tilTalla = findViewById<TextInputLayout>(R.id.tilTalla)
        val tilFecha = findViewById<TextInputLayout>(R.id.tilFecha)
        val tilCantidad = findViewById<TextInputLayout>(R.id.tilCantidad)
        val tilPunto = findViewById<TextInputLayout>(R.id.tilPunto)
        val tilLatitud = findViewById<TextInputLayout>(R.id.tilLatitud)
        val tilLongitud = findViewById<TextInputLayout>(R.id.tilLongitud)

        val etCliente = findViewById<TextInputEditText>(R.id.etCliente)
        val etTelefono = findViewById<TextInputEditText>(R.id.etTelefono)
        val etProducto = findViewById<MaterialAutoCompleteTextView>(R.id.etProducto)
        val etTalla = findViewById<MaterialAutoCompleteTextView>(R.id.etTalla)
        val etFecha = findViewById<TextInputEditText>(R.id.etFecha)
        val etCantidad = findViewById<TextInputEditText>(R.id.etCantidad)
        val etPunto = findViewById<MaterialAutoCompleteTextView>(R.id.etPunto)
        val etLatitud = findViewById<TextInputEditText>(R.id.etLatitud)
        val etLongitud = findViewById<TextInputEditText>(R.id.etLongitud)

        val productos = listOf(
            "Fimaza Runner",
            "Fimaza Street",
            "Fimaza Retro",
            "Fimaza Urban",
            "Fimaza Trail"
        )
        val puntosEntrega = listOf(
            PuntoEntrega("Tienda Fimaza Jockey Plaza", -12.0847, -76.9770),
            PuntoEntrega("Tienda Fimaza Miraflores", -12.1219, -77.0297),
            PuntoEntrega("Tienda Fimaza Salaverry", -12.0890, -77.0520),
            PuntoEntrega("Tienda Fimaza Centro", -12.0464, -77.0428),
            PuntoEntrega("Tienda Fimaza San Miguel", -12.0770, -77.0830)
        )

        etProducto.setSimpleItems(productos.toTypedArray())
        etTalla.setSimpleItems((38..43).map { it.toString() }.toTypedArray())
        etPunto.setSimpleItems(puntosEntrega.map { it.nombre }.toTypedArray())

        etPunto.setOnItemClickListener { _, _, position, _ ->
            val punto = puntosEntrega[position]
            etLatitud.setText(punto.latitud.toString())
            etLongitud.setText(punto.longitud.toString())
        }

        etFecha.isFocusable = false
        etFecha.isClickable = true
        etFecha.setOnClickListener {
            val selector = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Selecciona la fecha de reserva")
                .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                .build()

            selector.addOnPositiveButtonClickListener { seleccion ->
                val formato = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                formato.timeZone = TimeZone.getTimeZone("UTC")
                etFecha.setText(formato.format(Date(seleccion)))
                tilFecha.error = null
            }

            selector.show(supportFragmentManager, "selector_fecha")
        }

        findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            var valido = true

            if (etCliente.text.isNullOrBlank()) {
                tilCliente.error = "Ingrese el nombre del cliente"
                valido = false
            } else {
                tilCliente.error = null
            }

            if (etTelefono.text.isNullOrBlank()) {
                tilTelefono.error = "Ingrese el teléfono"
                valido = false
            } else {
                tilTelefono.error = null
            }

            if (etProducto.text.isNullOrBlank()) {
                tilProducto.error = "Ingrese el producto"
                valido = false
            } else {
                tilProducto.error = null
            }

            val talla = etTalla.text?.toString()?.toIntOrNull()
            if (talla == null) {
                tilTalla.error = "Ingrese una talla válida"
                valido = false
            } else {
                tilTalla.error = null
            }

            if (etFecha.text.isNullOrBlank()) {
                tilFecha.error = "Ingrese la fecha (AAAA-MM-DD)"
                valido = false
            } else {
                tilFecha.error = null
            }

            val cantidad = etCantidad.text?.toString()?.toIntOrNull()
            if (cantidad == null || cantidad <= 0) {
                tilCantidad.error = "Ingrese una cantidad mayor a 0"
                valido = false
            } else {
                tilCantidad.error = null
            }

            if (etPunto.text.isNullOrBlank()) {
                tilPunto.error = "Ingrese el punto de entrega"
                valido = false
            } else {
                tilPunto.error = null
            }

            val latitud = etLatitud.text?.toString()?.toDoubleOrNull()
            if (latitud == null) {
                tilLatitud.error = "Ingrese una latitud válida"
                valido = false
            } else {
                tilLatitud.error = null
            }

            val longitud = etLongitud.text?.toString()?.toDoubleOrNull()
            if (longitud == null) {
                tilLongitud.error = "Ingrese una longitud válida"
                valido = false
            } else {
                tilLongitud.error = null
            }

            if (!valido) {
                Toast.makeText(this, "Revise los campos marcados", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val reserva = Reserva(
                id = ReservaRepository.siguienteId(),
                clienteNombre = etCliente.text.toString(),
                telefono = etTelefono.text.toString(),
                producto = etProducto.text.toString(),
                talla = talla!!,
                fechaReserva = etFecha.text.toString(),
                cantidadPares = cantidad!!,
                estadoReserva = EstadoReserva.PENDIENTE,
                puntoEntrega = etPunto.text.toString(),
                latitud = latitud!!,
                longitud = longitud!!
            )

            ReservaRepository.agregar(reserva)
            Toast.makeText(this, "Reserva registrada", Toast.LENGTH_SHORT).show()
            setResult(Activity.RESULT_OK)
            finish()
        }
    }
}

private data class PuntoEntrega(
    val nombre: String,
    val latitud: Double,
    val longitud: Double
)
