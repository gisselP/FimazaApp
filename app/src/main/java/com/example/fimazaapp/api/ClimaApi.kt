package com.example.fimazaapp.api

import com.example.fimazaapp.data.ClimaResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

// API del clima Open-Meteo (gratis, no necesita API key).
// Ejemplo de URL final:
// https://api.open-meteo.com/v1/forecast?latitude=-11.8999&longitude=-77.0373&current=...
interface ClimaApi {
    @GET("v1/forecast")
    suspend fun obtenerClima(
        @Query("latitude") latitud: Double,
        @Query("longitude") longitud: Double,
        @Query("current") campos: String = "temperature_2m,relative_humidity_2m,wind_speed_10m,weather_code",
        @Query("timezone") zonaHoraria: String = "America/Lima"
    ): ClimaResponse
}

// Instancia de Retrofit propia, porque la URL base es distinta a la del catálogo.
object ClimaClient {
    val api: ClimaApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.open-meteo.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ClimaApi::class.java)
    }
}
