package com.example.incidencias.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.incidencias.model.Incidencia
import com.example.incidencias.ui.theme.*
import com.example.incidencias.viewmodel.IncidenciaViewModel
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.background
@Composable
fun ListarIncidenciasScreen(
    viewModel: IncidenciaViewModel,
    onVolver: () -> Unit
) {
    val estado by viewModel.uiState.collectAsState()
    var incidenciaAEliminar by remember { mutableStateOf<Incidencia?>(null) }

    Column(modifier = Modifier.fillMaxSize().background(BackgroundLight)) {
        EncabezadoDegradado(
            titulo = "Mis incidencias",
            subtitulo = "${estado.lista.size} reporte(s) registrado(s)"
        )

        if (estado.lista.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                Text("Aún no registraste incidencias.", color = TextMuted)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                itemsIndexed(estado.lista) { index, incidencia ->
                    var visible by remember { mutableStateOf(false) }
                    LaunchedEffect(Unit) { visible = true }

                    AnimatedVisibility(
                        visible = visible,
                        enter = fadeIn(tween(300, delayMillis = index * 60)) +
                                slideInVertically(tween(300, delayMillis = index * 60)) { it / 4 }
                    ) {
                        TarjetaIncidencia(
                            incidencia = incidencia,
                            onCambiarEstado = { nuevoEstado -> viewModel.actualizarEstado(incidencia.id, nuevoEstado) },
                            onEliminar = { incidenciaAEliminar = incidencia }
                        )
                    }
                }
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {
            OutlinedButton(
                onClick = onVolver,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Volver")
            }
        }
    }

    incidenciaAEliminar?.let { incidencia ->
        AlertDialog(
            onDismissRequest = { incidenciaAEliminar = null },
            title = { Text("Eliminar incidencia") },
            text = { Text("¿Seguro que deseas eliminar \"${incidencia.titulo}\"?") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.eliminarIncidencia(incidencia.id)
                    incidenciaAEliminar = null
                }) { Text("Eliminar", color = ErrorRed) }
            },
            dismissButton = {
                TextButton(onClick = { incidenciaAEliminar = null }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
fun TarjetaIncidencia(
    incidencia: Incidencia,
    onCambiarEstado: (String) -> Unit,
    onEliminar: () -> Unit
) {
    var expandido by remember { mutableStateOf(false) }
    val estados = listOf("Pendiente", "En proceso", "Atendido")

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    incidencia.titulo,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = onEliminar) {
                    Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = ErrorRed)
                }
            }

            Spacer(Modifier.height(4.dp))
            Text(incidencia.descripcion, style = MaterialTheme.typography.bodyMedium, maxLines = 2)
            Spacer(Modifier.height(10.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ChipPrioridad(incidencia.prioridad)
                Box {
                    androidx.compose.foundation.layout.Box(
                        modifier = Modifier
                    ) {
                        androidx.compose.material3.Surface(
                            onClick = { expandido = true },
                            shape = RoundedCornerShape(50),
                            color = androidx.compose.ui.graphics.Color.Transparent
                        ) {
                            ChipEstado(incidencia.estado)
                        }
                        DropdownMenu(expanded = expandido, onDismissRequest = { expandido = false }) {
                            estados.forEach { opcion ->
                                DropdownMenuItem(
                                    text = { Text(opcion) },
                                    onClick = {
                                        onCambiarEstado(opcion)
                                        expandido = false
                                    }
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(6.dp))
            Text("Categoría: ${incidencia.categoria}  •  Fecha: ${incidencia.fecha}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}