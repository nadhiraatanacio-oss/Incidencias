package com.example.incidencias.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.incidencias.screens.*
import com.example.incidencias.viewmodel.AuthViewModel
import com.example.incidencias.viewmodel.IncidenciaViewModel

@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController(),
    authViewModel: AuthViewModel = AuthViewModel(),
    incidenciaViewModel: IncidenciaViewModel = IncidenciaViewModel()
) {
    val estadoAuth by authViewModel.uiState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = if (estadoAuth.usuario == null) Screen.Login.route else Screen.Home.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = authViewModel,
                onLoginExitoso = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onIrARegistro = { navController.navigate(Screen.Register.route) }
            )
        }
        composable(Screen.Register.route) {
            RegisterScreen(
                viewModel = authViewModel,
                onRegistroExitoso = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onVolver = { navController.popBackStack() }
            )
        }
        composable(Screen.Home.route) {
            HomeScreen(
                authViewModel = authViewModel,
                onRegistrarIncidencia = { navController.navigate(Screen.RegistrarIncidencia.route) },
                onListarIncidencias = { navController.navigate(Screen.ListarIncidencias.route) },
                onCerrarSesion = {
                    authViewModel.cerrarSesion()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0)
                    }
                }
            )
        }
        composable(Screen.RegistrarIncidencia.route) {
            RegistrarIncidenciaScreen(
                viewModel = incidenciaViewModel,
                onVolver = { navController.popBackStack() }
            )
        }
        composable(Screen.ListarIncidencias.route) {
            ListarIncidenciasScreen(
                viewModel = incidenciaViewModel,
                onVolver = { navController.popBackStack() }
            )
        }
    }
}