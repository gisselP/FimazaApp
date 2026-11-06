package com.example.fimazaapp

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.fimazaapp.data.Reserva

class ReservaAdapter(
    private val onClick: (Reserva) -> Unit
) : ListAdapter<Reserva, ReservaAdapter.ReservaViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReservaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_reserva, parent, false)
        return ReservaViewHolder(view, onClick)
    }

    override fun onBindViewHolder(holder: ReservaViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ReservaViewHolder(
        itemView: View,
        private val onClick: (Reserva) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        private val tvProducto: TextView = itemView.findViewById(R.id.tvProducto)
        private val tvEstado: TextView = itemView.findViewById(R.id.tvEstado)
        private val tvCliente: TextView = itemView.findViewById(R.id.tvCliente)
        private val tvFecha: TextView = itemView.findViewById(R.id.tvFecha)
        private val tvPunto: TextView = itemView.findViewById(R.id.tvPunto)

        fun bind(reserva: Reserva) {
            tvProducto.text = reserva.producto
            tvEstado.text = reserva.estadoReserva.etiqueta
            tvEstado.backgroundTintList = ColorStateList.valueOf(reserva.estadoReserva.colorFondo())
            tvEstado.setTextColor(reserva.estadoReserva.colorTexto())
            tvCliente.text = "${reserva.clienteNombre} · ${reserva.telefono}"
            tvFecha.text = reserva.fechaReserva
            tvPunto.text = reserva.puntoEntrega
            itemView.setOnClickListener { onClick(reserva) }
        }
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Reserva>() {
            override fun areItemsTheSame(oldItem: Reserva, newItem: Reserva) =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: Reserva, newItem: Reserva) =
                oldItem == newItem
        }
    }
}
