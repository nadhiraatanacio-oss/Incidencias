package com.example.incidencias.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.incidencias.ui.theme.*
import com.example.incidencias.viewmodel.IncidenciaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrarIncidenciaScreen(
    viewModel: IncidenciaViewModel,
    onVolver: () -> Unit
) {
    val estado by viewModel.uiState.collectAsState()

    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }
    var prioridad by remember { mutableStateOf("Media") }
    var fecha by remember { mutableStateOf("") }
    var expandidoPrioridad by remember { mutableStateOf(false) }
    val prioridades = listOf("Baja", "Media", "Alta")

    LaunchedEffect(estado.exito) {
        if (estado.exito) {
            viewModel.resetExito()
            onVolver()
        }
    }

    Column(modifier = Modifier.fillMaxSize().background(BackgroundLight)) {
        EncabezadoDegradado(
            titulo = "Nueva incidencia",
            subtitulo = "Completa el formulario con los detalles del caso"
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth().animateContentSize(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {

                    OutlinedTextField(
                        value = titulo, onValueChange = { titulo = it },
                        label = { Text("Título") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = descripcion, onValueChange = { descripcion = it },
                        label = { Text("Descripción") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        minLines = 3
                    )
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = categoria, onValueChange = { categoria = it },
                        label = { Text("Categoría (ej: Infraestructura, Docente)") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(12.dp))

                    ExposedDropdownMenuBox(
                        expanded = expandidoPrioridad,
                        onExpandedChange = { expandidoPrioridad = it }
                    ) {
                        OutlinedTextField(
                            value = prioridad,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Prioridad") },
                            modifier = Modifier.fillMaxWidth().menuAnchor(),
                            shape = RoundedCornerShape(14.dp)
                        )
                        ExposedDropdownMenu(
                            expanded = expandidoPrioridad,
                            onDismissRequest = { expandidoPrioridad = false }
                        ) {
                            prioridades.forEach {
                                DropdownMenuItem(
                                    text = { Text(it) },
                                    onClick = { prioridad = it; expandidoPrioridad = false }
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = fecha, onValueChange = { fecha = it },
                        label = { Text("Fecha (dd/mm/aaaa)") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    )

                    estado.error?.let {
                        Spacer(Modifier.height(10.dp))
                        Text(it, color = ErrorRed, style = MaterialTheme.typography.bodyMedium)
                    }

                    Spacer(Modifier.height(20.dp))

                    BotonDegradado(
                        texto = "Guardar",
                        onClick = { viewModel.agregarIncidencia(titulo, descripcion, categoria, prioridad, fecha) },
                        habilitado = !estado.cargando,
                        cargando = estado.cargando
                    )

                    TextButton(
                        onClick = onVolver,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Text("Cancelar", color = TextMuted)
                    }
                }
            }
        }
    }
}