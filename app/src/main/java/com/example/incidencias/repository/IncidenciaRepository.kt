package com.example.incidencias.repository

import com.example.incidencias.model.Incidencia
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class IncidenciaRepository {

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()
    private val coleccion = db.collection("incidencias")

    suspend fun agregarIncidencia(incidencia: Incidencia): Result<Unit> {
        return try {
            val uid = auth.currentUser?.uid ?: return Result.failure(Exception("No hay usuario autenticado"))
            val correo = auth.currentUser?.email ?: ""
            val docRef = coleccion.document()

            val incidenciaConDatos = incidencia.copy(
                id = docRef.id,
                uidUsuario = uid,
                correoUsuario = correo,
                fechaRegistro = System.currentTimeMillis()
            )

            docRef.set(incidenciaConDatos).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun obtenerIncidenciasDelUsuario(): Flow<List<Incidencia>> = callbackFlow {
        val uid = auth.currentUser?.uid

        if (uid == null) {
            trySend(emptyList())
            close()
            return@callbackFlow
        }

        val listener = coleccion
            .whereEqualTo("uidUsuario", uid)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val lista = snapshot?.documents?.mapNotNull {
                    it.toObject(Incidencia::class.java)
                } ?: emptyList()
                trySend(lista)
            }

        awaitClose { listener.remove() }
    }

    suspend fun actualizarEstado(idIncidencia: String, nuevoEstado: String): Result<Unit> {
        return try {
            coleccion.document(idIncidencia).update("estado", nuevoEstado).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun eliminarIncidencia(idIncidencia: String): Result<Unit> {
        return try {
            coleccion.document(idIncidencia).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}