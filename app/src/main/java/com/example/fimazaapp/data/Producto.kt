package com.example.fimazaapp.data

// La API responde { "products": [ ... ] }. Estas clases son el "molde" del JSON.
data class ProductosResponse(
    val products: List<Producto>
)

data class Producto(
    val id: Int,
    val title: String,
    val brand: String?,
    val price: Double,
    val thumbnail: String
)
