package com.example.fimazaapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fimazaapp.data.Integrante
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.firebase.firestore.FirebaseFirestore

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

        val rv = view.findViewById<RecyclerView>(R.id.rvIntegrantes)
        rv.layoutManager = LinearLayoutManager(requireContext())

        FirebaseFirestore.getInstance().collection("integrantes")
            .get()
            .addOnSuccessListener { docs ->
                if (!isAdded) return@addOnSuccessListener
                val lista = docs.mapNotNull { doc ->
                    val nombre = doc.getString("nombre") ?: return@mapNotNull null
                    Integrante(nombre, R.drawable.ic_person)
                }
                rv.adapter = IntegranteAdapter(lista)
            }

        val ubicacion = LatLng(-11.8999, -77.0373)
        val mapaFragment = SupportMapFragment.newInstance()
        childFragmentManager.beginTransaction()
            .replace(R.id.mapaContainer, mapaFragment)
            .commit()

        mapaFragment.getMapAsync { googleMap ->
            googleMap.addMarker(
                MarkerOptions()
                    .position(ubicacion)
                    .title("Tienda Fimaza")
                    .snippet("Madreselvas 395, Carabayllo")
            )
            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(ubicacion, 16f))
            googleMap.uiSettings.isZoomControlsEnabled = false
            googleMap.uiSettings.isScrollGesturesEnabled = false
            googleMap.uiSettings.isZoomGesturesEnabled = false
            googleMap.uiSettings.isTiltGesturesEnabled = false
            googleMap.uiSettings.isRotateGesturesEnabled = false
        }
    }
}
