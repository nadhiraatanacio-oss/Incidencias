package com.example.incidencias.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.example.incidencias.ui.theme.*
import com.example.incidencias.viewmodel.AuthViewModel

@Composable
fun HomeScreen(
    authViewModel: AuthViewModel,
    onRegistrarIncidencia: () -> Unit,
    onListarIncidencias: () -> Unit,
    onCerrarSesion: () -> Unit
) {
    val estado by authViewModel.uiState.collectAsState()
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    Column(modifier = Modifier.fillMaxSize().background(BackgroundLight)) {
        EncabezadoDegradado(
            titulo = "Incidencias Académicas",
            subtitulo = estado.usuario?.email ?: ""
        )

        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(400)) + slideInVertically(tween(400)) { it / 3 }
            ) {
                TarjetaAccion(
                    icono = Icons.Filled.AddCircle,
                    titulo = "Registrar incidencia",
                    descripcion = "Reporta un nuevo caso académico",
                    colores = listOf(PurplePrimary, BluePrimary),
                    onClick = onRegistrarIncidencia
                )
            }

            Spacer(Modifier.height(16.dp))

            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(500)) + slideInVertically(tween(500)) { it / 3 }
            ) {
                TarjetaAccion(
                    icono = Icons.AutoMirrored.Filled.List,
                    titulo = "Listar incidencias",
                    descripcion = "Revisa y actualiza tus reportes",
                    colores = listOf(TurquoisePrimary, BluePrimary),
                    onClick = onListarIncidencias
                )
            }

            Spacer(Modifier.height(24.dp))

            OutlinedButton(
                onClick = onCerrarSesion,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Cerrar sesión")
            }
        }
    }
}

@Composable
fun TarjetaAccion(
    icono: androidx.compose.ui.graphics.vector.ImageVector,
    titulo: String,
    descripcion: String,
    colores: List<androidx.compose.ui.graphics.Color>,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(colores))
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icono, contentDescription = null, tint = SurfaceWhite, modifier = Modifier.size(36.dp))
            Spacer(Modifier.width(16.dp))
            Column {
                Text(titulo, style = MaterialTheme.typography.titleMedium.copy(color = SurfaceWhite))
                Text(descripcion, style = MaterialTheme.typography.bodyMedium.copy(color = SurfaceWhite.copy(alpha = 0.85f)))
            }
        }
    }
}