package com.example.incidencias.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.incidencias.ui.theme.*
import com.example.incidencias.viewmodel.AuthViewModel

@Composable
fun RegisterScreen(
    viewModel: AuthViewModel,
    onRegistroExitoso: () -> Unit,
    onVolver: () -> Unit
) {
    val estado by viewModel.uiState.collectAsState()
    var correo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    LaunchedEffect(estado.usuario) {
        if (estado.usuario != null) onRegistroExitoso()
    }

    Column(modifier = Modifier.fillMaxSize().background(BackgroundLight)) {
        EncabezadoDegradado(
            titulo = "Crear cuenta",
            subtitulo = "Regístrate para empezar a reportar incidencias"
        )

        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    OutlinedTextField(
                        value = correo,
                        onValueChange = { correo = it },
                        label = { Text("Correo") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Contraseña") },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    )

                    estado.error?.let {
                        Spacer(Modifier.height(10.dp))
                        Text(it, color = ErrorRed, style = MaterialTheme.typography.bodyMedium)
                    }

                    Spacer(Modifier.height(20.dp))

                    BotonDegradado(
                        texto = "Registrarme",
                        onClick = { viewModel.registrar(correo, password) },
                        habilitado = !estado.cargando,
                        cargando = estado.cargando
                    )

                    TextButton(
                        onClick = onVolver,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Text("Ya tengo cuenta, volver", color = PurplePrimary)
                    }
                }
            }
        }
    }
}