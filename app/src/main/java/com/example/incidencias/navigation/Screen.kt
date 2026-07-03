package com.example.incidencias.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object RegistrarIncidencia : Screen("registrar_incidencia")
    object ListarIncidencias : Screen("listar_incidencias")
}