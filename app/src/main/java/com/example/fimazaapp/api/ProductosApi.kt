package com.example.fimazaapp.api

import com.example.fimazaapp.data.ProductosResponse
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

// Define los endpoints de la API (≈ tus funciones axios.get del front)
interface ProductosApi {
    @GET("products/category/{categoria}")
    fun obtenerPorCategoria(@Path("categoria") categoria: String): Call<ProductosResponse>
}

// Crea una sola instancia de Retrofit (≈ axios.create({ baseURL }))
object RetrofitClient {
    val api: ProductosApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ProductosApi::class.java)
    }
}
