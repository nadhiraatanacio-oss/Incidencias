package com.example.incidencias.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.incidencias.model.Incidencia
import com.example.incidencias.repository.IncidenciaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class IncidenciaUiState(
    val lista: List<Incidencia> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null,
    val exito: Boolean = false
)

class IncidenciaViewModel : ViewModel() {

    private val repository = IncidenciaRepository()

    private val _uiState = MutableStateFlow(IncidenciaUiState())
    val uiState: StateFlow<IncidenciaUiState> = _uiState.asStateFlow()

    init {
        escucharIncidencias()
    }

    private fun escucharIncidencias() {
        viewModelScope.launch {
            repository.obtenerIncidenciasDelUsuario().collect { lista ->
                _uiState.value = _uiState.value.copy(lista = lista)
            }
        }
    }

    fun agregarIncidencia(
        titulo: String,
        descripcion: String,
        categoria: String,
        prioridad: String,
        fecha: String
    ) {
        if (titulo.isBlank() || descripcion.isBlank() || categoria.isBlank() || prioridad.isBlank() || fecha.isBlank()) {
            _uiState.value = _uiState.value.copy(error = "Completa todos los campos")
            return
        }
        _uiState.value = _uiState.value.copy(cargando = true, error = null, exito = false)
        viewModelScope.launch {
            val incidencia = Incidencia(
                titulo = titulo,
                descripcion = descripcion,
                categoria = categoria,
                prioridad = prioridad,
                estado = "Pendiente",
                fecha = fecha
            )
            val resultado = repository.agregarIncidencia(incidencia)
            resultado.onSuccess {
                _uiState.value = _uiState.value.copy(cargando = false, exito = true)
            }.onFailure { e ->
                _uiState.value = _uiState.value.copy(cargando = false, error = e.message ?: "Error al guardar")
            }
        }
    }

    fun actualizarEstado(id: String, nuevoEstado: String) {
        viewModelScope.launch {
            repository.actualizarEstado(id, nuevoEstado)
        }
    }

    fun eliminarIncidencia(id: String) {
        viewModelScope.launch {
            repository.eliminarIncidencia(id)
        }
    }

    fun resetExito() {
        _uiState.value = _uiState.value.copy(exito = false)
    }
}