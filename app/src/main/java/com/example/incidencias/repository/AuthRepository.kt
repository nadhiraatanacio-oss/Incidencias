package com.example.incidencias.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await

class AuthRepository {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    fun usuarioActual(): FirebaseUser? = auth.currentUser

    suspend fun registrar(correo: String, password: String): Result<FirebaseUser> {
        return try {
            val resultado = auth.createUserWithEmailAndPassword(correo, password).await()
            val user = resultado.user
            if (user != null) Result.success(user)
            else Result.failure(Exception("No se pudo crear el usuario"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun iniciarSesion(correo: String, password: String): Result<FirebaseUser> {
        return try {
            val resultado = auth.signInWithEmailAndPassword(correo, password).await()
            val user = resultado.user
            if (user != null) Result.success(user)
            else Result.failure(Exception("Credenciales inválidas"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun cerrarSesion() {
        auth.signOut()
    }
}