package com.example.incidencias.ui.theme

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun EncabezadoDegradado(
    titulo: String,
    subtitulo: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
            .background(
                Brush.horizontalGradient(listOf(PurplePrimary, BluePrimary, TurquoisePrimary))
            )
            .padding(horizontal = 24.dp, vertical = 28.dp)
    ) {
        Column {
            Text(titulo, style = MaterialTheme.typography.headlineMedium.copy(color = Color.White))
            Spacer(Modifier.height(4.dp))
            Text(subtitulo, style = MaterialTheme.typography.bodyMedium.copy(color = Color.White.copy(alpha = 0.85f)))
        }
    }
}

@Composable
fun ChipEstado(texto: String, modifier: Modifier = Modifier) {
    val color = when (texto) {
        "Pendiente" -> WarningAmber
        "En proceso" -> BluePrimary
        "Atendido" -> SuccessGreen
        else -> TextMuted
    }
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(color.copy(alpha = 0.15f))
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(texto, color = color, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
fun ChipPrioridad(texto: String, modifier: Modifier = Modifier) {
    val color = when (texto) {
        "Alta" -> ErrorRed
        "Media" -> WarningAmber
        "Baja" -> TurquoisePrimary
        else -> TextMuted
    }
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(color.copy(alpha = 0.15f))
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(texto, color = color, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
fun BotonDegradado(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    habilitado: Boolean = true,
    cargando: Boolean = false
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(
                if (habilitado) Brush.horizontalGradient(listOf(PurplePrimary, BluePrimary))
                else Brush.horizontalGradient(listOf(TextMuted, TextMuted))
            )
            .then(
                if (habilitado) Modifier else Modifier
            ),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.material3.TextButton(onClick = onClick, enabled = habilitado) {
            if (cargando) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(22.dp), strokeWidth = 2.dp)
            } else {
                Text(texto, color = Color.White, style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}