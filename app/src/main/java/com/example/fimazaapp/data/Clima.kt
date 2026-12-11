package com.example.fimazaapp.data

import com.google.gson.annotations.SerializedName

// Open-Meteo responde { "current": { "temperature_2m": 19.4, ... } }.
// Estas clases son el "molde" de ese JSON.
data class ClimaResponse(
    val current: ClimaActual
)

data class ClimaActual(
    @SerializedName("temperature_2m") val temperatura: Double,
    @SerializedName("relative_humidity_2m") val humedad: Int,
    @SerializedName("wind_speed_10m") val viento: Double,
    @SerializedName("weather_code") val codigoClima: Int
)
