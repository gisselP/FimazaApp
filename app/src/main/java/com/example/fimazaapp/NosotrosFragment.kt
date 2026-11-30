package com.example.fimazaapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fimazaapp.data.Integrante

class NosotrosFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_nosotros, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Lista de integrantes. Completa aquí nombres y apellidos reales.
        // Para usar una foto, pega la imagen en res/drawable y cambia R.drawable.ic_person.
        val integrantes = listOf(
            Integrante("Gissel", R.drawable.ic_person),
            Integrante("Francisco", R.drawable.ic_person),
            Integrante("José", R.drawable.ic_person)
        )

        val rv = view.findViewById<RecyclerView>(R.id.rvIntegrantes)
        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.adapter = IntegranteAdapter(integrantes)
    }
}
