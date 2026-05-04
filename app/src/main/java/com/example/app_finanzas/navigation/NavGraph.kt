package com.example.app_finanzas.navigation

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*

import com.example.app_finanzas.Screen.Inicio
import com.example.app_finanzas.Screen.Transacciones
import com.example.app_finanzas.Screen.Agregar
import com.example.app_finanzas.Screen.Analisis
import com.example.app_finanzas.Screen.Perfil
import com.example.app_finanzas.viewmodel.MainViewModel
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*

@Composable
fun NavGraph(viewModel: MainViewModel) {

    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = { navController.navigate("inicio") },
                    label = { Text("Inicio") },
                    icon = {}
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("transacciones") },
                    label = { Text("Movimientos") },
                    icon = {}
                )
            }
        }
    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = "inicio",
            modifier = Modifier.padding(padding)
        ) {
            composable("inicio") { Inicio(viewModel) }
            composable("transacciones") { Transacciones(viewModel) }
            composable("agregar") { Agregar(viewModel) }
            composable("analisis") { Analisis() }
            composable("perfil") { Perfil() }
        }
    }
}