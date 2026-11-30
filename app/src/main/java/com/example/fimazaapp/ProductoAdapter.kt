package com.example.fimazaapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.fimazaapp.data.Producto

class ProductoAdapter(private val productos: List<Producto>) :
    RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder>() {

    class ProductoViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val imgProducto: ImageView = vista.findViewById(R.id.imgProducto)
        val tvTitulo: TextView = vista.findViewById(R.id.tvTituloProducto)
        val tvMarca: TextView = vista.findViewById(R.id.tvMarcaProducto)
        val tvPrecio: TextView = vista.findViewById(R.id.tvPrecioProducto)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto, parent, false)
        return ProductoViewHolder(vista)
    }

    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        val producto = productos[position]
        holder.tvTitulo.text = producto.title
        holder.tvMarca.text = producto.brand ?: ""
        holder.tvPrecio.text = "$ ${producto.price}"
        // Glide descarga la imagen desde la URL y la muestra
        Glide.with(holder.itemView).load(producto.thumbnail).into(holder.imgProducto)
    }

    override fun getItemCount(): Int = productos.size
}
