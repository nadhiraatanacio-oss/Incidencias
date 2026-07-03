package com.example.incidencias.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.incidencias.repository.AuthRepository
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AuthUiState(
    val usuario: FirebaseUser? = null,
    val cargando: Boolean = false,
    val error: String? = null
)

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _uiState = MutableStateFlow(AuthUiState(usuario = repository.usuarioActual()))
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun registrar(correo: String, password: String) {
        if (correo.isBlank() || password.isBlank()) {
            _uiState.value = _uiState.value.copy(error = "Completa todos los campos")
            return
        }
        _uiState.value = _uiState.value.copy(cargando = true, error = null)
        viewModelScope.launch {
            val resultado = repository.registrar(correo, password)
            resultado.onSuccess { user ->
                _uiState.value = _uiState.value.copy(usuario = user, cargando = false)
            }.onFailure { e ->
                _uiState.value = _uiState.value.copy(cargando = false, error = e.message ?: "Error al registrar")
            }
        }
    }

    fun iniciarSesion(correo: String, password: String) {
        if (correo.isBlank() || password.isBlank()) {
            _uiState.value = _uiState.value.copy(error = "Completa todos los campos")
            return
        }
        _uiState.value = _uiState.value.copy(cargando = true, error = null)
        viewModelScope.launch {
            val resultado = repository.iniciarSesion(correo, password)
            resultado.onSuccess { user ->
                _uiState.value = _uiState.value.copy(usuario = user, cargando = false)
            }.onFailure { e ->
                _uiState.value = _uiState.value.copy(cargando = false, error = e.message ?: "Credenciales inválidas")
            }
        }
    }

    fun cerrarSesion() {
        repository.cerrarSesion()
        _uiState.value = AuthUiState(usuario = null)
    }

    fun limpiarError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}