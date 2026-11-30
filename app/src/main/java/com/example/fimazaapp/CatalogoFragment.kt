package com.example.fimazaapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fimazaapp.api.RetrofitClient
import com.example.fimazaapp.data.ProductosResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CatalogoFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_catalogo, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rv = view.findViewById<RecyclerView>(R.id.rvProductos)
        val progreso = view.findViewById<ProgressBar>(R.id.progreso)
        val tvError = view.findViewById<TextView>(R.id.tvError)

        // Cuadrícula de 2 columnas
        rv.layoutManager = GridLayoutManager(requireContext(), 2)

        // Llama a la API (≈ un axios.get dentro de onMounted)
        RetrofitClient.api.obtenerPorCategoria("mens-shoes")
            .enqueue(object : Callback<ProductosResponse> {
                override fun onResponse(
                    call: Call<ProductosResponse>,
                    response: Response<ProductosResponse>
                ) {
                    if (!isAdded) return
                    progreso.visibility = View.GONE
                    val lista = response.body()?.products
                    if (response.isSuccessful && lista != null) {
                        rv.adapter = ProductoAdapter(lista)
                    } else {
                        tvError.visibility = View.VISIBLE
                    }
                }

                override fun onFailure(call: Call<ProductosResponse>, t: Throwable) {
                    if (!isAdded) return
                    progreso.visibility = View.GONE
                    tvError.visibility = View.VISIBLE
                }
            })
    }
}
