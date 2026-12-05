package com.example.fimazaapp.data

data class Reserva(
    val id: String = "",
    val clienteNombre: String = "",
    val telefono: String = "",
    val producto: String = "",
    val talla: Int = 0,
    val fechaReserva: String = "",
    val cantidadPares: Int = 0,
    val estadoReserva: EstadoReserva = EstadoReserva.PENDIENTE,
    val puntoEntrega: String = "",
    val latitud: Double = 0.0,
    val longitud: Double = 0.0
)
