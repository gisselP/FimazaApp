package com.example.fimazaapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fimazaapp.api.ClimaClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// Los estados posibles de la pantalla del clima.
sealed class EstadoClima {
    object Inicial : EstadoClima()
    object Cargando : EstadoClima()
    data class Exito(val mensaje: String) : EstadoClima()
    data class Error(val mensaje: String) : EstadoClima()
}

// El ViewModel consulta la API y guarda el estado.
// El Fragment solo lo observa y lo pinta en pantalla.
class ClimaViewModel : ViewModel() {

    private val _estado = MutableStateFlow<EstadoClima>(EstadoClima.Inicial)
    val estado: StateFlow<EstadoClima> = _estado

    // Coordenadas de la tienda Fimaza (Madreselvas 395, Carabayllo, Lima)
    private val latitud = -11.8999
    private val longitud = -77.0373

    fun consultarClima() {
        _estado.value = EstadoClima.Cargando

        // viewModelScope: la corrutina se cancela sola si el ViewModel se destruye
        viewModelScope.launch {
            try {
                val clima = ClimaClient.api.obtenerClima(latitud, longitud).current
                _estado.value = EstadoClima.Exito(
                    "${descripcion(clima.codigoClima)}\n" +
                        "🌡 Temperatura: ${clima.temperatura} °C\n" +
                        "💧 Humedad: ${clima.humedad} %\n" +
                        "💨 Viento: ${clima.viento} km/h"
                )
            } catch (e: Exception) {
                _estado.value = EstadoClima.Error("No se pudo consultar el clima: ${e.message}")
            }
        }
    }

    // Traduce el código WMO que devuelve Open-Meteo a un texto
    private fun descripcion(codigo: Int): String = when (codigo) {
        0 -> "☀️ Despejado"
        1, 2 -> "🌤 Parcialmente nublado"
        3 -> "☁️ Nublado"
        45, 48 -> "🌫 Neblina"
        in 51..57 -> "🌦 Llovizna"
        in 61..67, in 80..82 -> "🌧 Lluvia"
        in 95..99 -> "⛈ Tormenta"
        else -> "🌡 Clima actual"
    }
}
