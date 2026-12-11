package com.example.fimazaapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch

class InicioFragment : Fragment() {

    private lateinit var viewModel: ClimaViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_inicio, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnConsultar = view.findViewById<Button>(R.id.btnConsultarClima)
        val txtResultado = view.findViewById<TextView>(R.id.txtResultadoClima)
        val progreso = view.findViewById<ProgressBar>(R.id.progresoClima)

        viewModel = ViewModelProvider(this)[ClimaViewModel::class.java]

        btnConsultar.setOnClickListener { viewModel.consultarClima() }

        // Observa el estado del ViewModel mientras la pantalla está visible
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.estado.collect { estado ->
                    progreso.visibility = if (estado is EstadoClima.Cargando) View.VISIBLE else View.GONE
                    btnConsultar.isEnabled = estado !is EstadoClima.Cargando

                    when (estado) {
                        is EstadoClima.Inicial -> txtResultado.text = "Aquí aparecerá el clima de Carabayllo"
                        is EstadoClima.Cargando -> txtResultado.text = "Consultando el clima..."
                        is EstadoClima.Exito -> txtResultado.text = estado.mensaje
                        is EstadoClima.Error -> txtResultado.text = estado.mensaje
                    }
                }
            }
        }
    }
}
