package com.example.fimazaapp.data

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration

object ReservaRepository {

    private val collection = FirebaseFirestore.getInstance().collection("reservas")

    fun escucharTodas(onResult: (List<Reserva>) -> Unit): ListenerRegistration =
        collection.addSnapshotListener { snapshot, _ ->
            val lista = snapshot?.documents?.mapNotNull { doc ->
                runCatching {
                    Reserva(
                        id            = doc.id,
                        clienteNombre = doc.getString("clienteNombre") ?: "",
                        telefono      = doc.getString("telefono") ?: "",
                        producto      = doc.getString("producto") ?: "",
                        talla         = (doc.getLong("talla") ?: 0).toInt(),
                        fechaReserva  = doc.getString("fechaReserva") ?: "",
                        cantidadPares = (doc.getLong("cantidadPares") ?: 0).toInt(),
                        estadoReserva = EstadoReserva.valueOf(
                            doc.getString("estadoReserva") ?: "PENDIENTE"
                        ),
                        puntoEntrega  = doc.getString("puntoEntrega") ?: "",
                        latitud       = doc.getDouble("latitud") ?: 0.0,
                        longitud      = doc.getDouble("longitud") ?: 0.0
                    )
                }.getOrNull()
            } ?: emptyList()
            onResult(lista)
        }

    fun obtenerPorId(id: String, onResult: (Reserva?) -> Unit) {
        collection.document(id).get()
            .addOnSuccessListener { doc ->
                if (!doc.exists()) { onResult(null); return@addOnSuccessListener }
                val reserva = runCatching {
                    Reserva(
                        id            = doc.id,
                        clienteNombre = doc.getString("clienteNombre") ?: "",
                        telefono      = doc.getString("telefono") ?: "",
                        producto      = doc.getString("producto") ?: "",
                        talla         = (doc.getLong("talla") ?: 0).toInt(),
                        fechaReserva  = doc.getString("fechaReserva") ?: "",
                        cantidadPares = (doc.getLong("cantidadPares") ?: 0).toInt(),
                        estadoReserva = EstadoReserva.valueOf(
                            doc.getString("estadoReserva") ?: "PENDIENTE"
                        ),
                        puntoEntrega  = doc.getString("puntoEntrega") ?: "",
                        latitud       = doc.getDouble("latitud") ?: 0.0,
                        longitud      = doc.getDouble("longitud") ?: 0.0
                    )
                }.getOrNull()
                onResult(reserva)
            }
            .addOnFailureListener { onResult(null) }
    }

    fun agregar(reserva: Reserva, onSuccess: () -> Unit, onError: (Exception) -> Unit) {
        val datos = hashMapOf(
            "clienteNombre" to reserva.clienteNombre,
            "telefono"      to reserva.telefono,
            "producto"      to reserva.producto,
            "talla"         to reserva.talla,
            "fechaReserva"  to reserva.fechaReserva,
            "cantidadPares" to reserva.cantidadPares,
            "estadoReserva" to reserva.estadoReserva.name,
            "puntoEntrega"  to reserva.puntoEntrega,
            "latitud"       to reserva.latitud,
            "longitud"      to reserva.longitud
        )
        collection.add(datos)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onError(it) }
    }
}
