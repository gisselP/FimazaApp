package com.example.fimazaapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fimazaapp.data.ReservaRepository
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ReservasFragment : Fragment() {

    private lateinit var adapter: ReservaAdapter
    private lateinit var tvVacio: TextView

    private val nuevaReservaLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            cargarReservas()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_reservas, container, false)

        tvVacio = view.findViewById(R.id.tvVacio)
        val recyclerView = view.findViewById<RecyclerView>(R.id.rvReservas)
        val fabNuevaReserva = view.findViewById<FloatingActionButton>(R.id.fabNuevaReserva)

        adapter = ReservaAdapter { reserva ->
            val intent = Intent(requireContext(), DetalleReservaActivity::class.java)
            intent.putExtra(DetalleReservaActivity.EXTRA_ID, reserva.id)
            startActivity(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        fabNuevaReserva.setOnClickListener {
            nuevaReservaLauncher.launch(Intent(requireContext(), NuevaReservaActivity::class.java))
        }

        cargarReservas()
        return view
    }

    override fun onResume() {
        super.onResume()
        if (::adapter.isInitialized) {
            cargarReservas()
        }
    }

    private fun cargarReservas() {
        val reservas = ReservaRepository.obtenerTodas()
        adapter.submitList(reservas)
        tvVacio.visibility = if (reservas.isEmpty()) View.VISIBLE else View.GONE
    }
}
