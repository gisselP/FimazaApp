package com.example.fimazaapp.data

data class Reserva(
    val id: Int,
    val clienteNombre: String,
    val telefono: String,
    val producto: String,
    val talla: Int,
    val fechaReserva: String,
    val cantidadPares: Int,
    val estadoReserva: EstadoReserva,
    val puntoEntrega: String,
    val latitud: Double,
    val longitud: Double
)
