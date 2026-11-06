package com.example.fimazaapp.data

object ReservaRepository {

    private val reservas = mutableListOf(
        Reserva(
            id = 1,
            clienteNombre = "Ana Torres",
            telefono = "987 654 321",
            producto = "Fimaza Runner",
            talla = 38,
            fechaReserva = "2026-11-12",
            cantidadPares = 1,
            estadoReserva = EstadoReserva.CONFIRMADO,
            puntoEntrega = "Tienda Fimaza Jockey Plaza",
            latitud = -12.0847,
            longitud = -76.9770
        ),
        Reserva(
            id = 2,
            clienteNombre = "Luis Ramírez",
            telefono = "912 345 678",
            producto = "Fimaza Street",
            talla = 42,
            fechaReserva = "2026-11-15",
            cantidadPares = 2,
            estadoReserva = EstadoReserva.PENDIENTE,
            puntoEntrega = "Tienda Fimaza Miraflores",
            latitud = -12.1219,
            longitud = -77.0297
        ),
        Reserva(
            id = 3,
            clienteNombre = "Carla Mendoza",
            telefono = "955 123 456",
            producto = "Fimaza Retro",
            talla = 36,
            fechaReserva = "2026-11-08",
            cantidadPares = 1,
            estadoReserva = EstadoReserva.FINALIZADO,
            puntoEntrega = "Tienda Fimaza Salaverry",
            latitud = -12.0890,
            longitud = -77.0520
        )
    )

    fun obtenerTodas(): List<Reserva> = reservas.toList()

    fun obtenerPorId(id: Int): Reserva? = reservas.firstOrNull { it.id == id }

    fun agregar(reserva: Reserva) {
        reservas.add(0, reserva)
    }

    fun siguienteId(): Int = (reservas.maxOfOrNull { it.id } ?: 0) + 1
}
