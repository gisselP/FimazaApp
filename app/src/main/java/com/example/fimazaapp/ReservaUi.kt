package com.example.fimazaapp

import android.graphics.Color
import com.example.fimazaapp.data.EstadoReserva

fun EstadoReserva.colorFondo(): Int = when (this) {
    EstadoReserva.PENDIENTE -> Color.parseColor("#FFB300")
    EstadoReserva.CONFIRMADO -> Color.parseColor("#4CAF50")
    EstadoReserva.FINALIZADO -> Color.parseColor("#9E9E9E")
}

fun EstadoReserva.colorTexto(): Int = when (this) {
    EstadoReserva.FINALIZADO -> Color.WHITE
    else -> Color.parseColor("#111111")
}
