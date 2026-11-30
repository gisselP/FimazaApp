package com.example.fimazaapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fimazaapp.data.Integrante

// El adapter es el "v-for": convierte cada Integrante de la lista en una tarjeta
class IntegranteAdapter(private val integrantes: List<Integrante>) :
    RecyclerView.Adapter<IntegranteAdapter.IntegranteViewHolder>() {

    // El ViewHolder guarda las vistas de UNA tarjeta para reutilizarlas al hacer scroll
    class IntegranteViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val imgIntegrante: ImageView = vista.findViewById(R.id.imgIntegrante)
        val tvNombre: TextView = vista.findViewById(R.id.tvNombreIntegrante)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IntegranteViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_integrante, parent, false)
        return IntegranteViewHolder(vista)
    }

    override fun onBindViewHolder(holder: IntegranteViewHolder, position: Int) {
        val integrante = integrantes[position]
        holder.tvNombre.text = integrante.nombre
        holder.imgIntegrante.setImageResource(integrante.imagen)
    }

    override fun getItemCount(): Int = integrantes.size
}
