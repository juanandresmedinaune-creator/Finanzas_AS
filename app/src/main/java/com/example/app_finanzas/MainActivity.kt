package com.example.app_finanzas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room

import com.example.app_finanzas.data.local.AppDatabase
import com.example.app_finanzas.data.repository.TransaccionesRepository
import com.example.app_finanzas.navigation.NavGraph
import com.example.app_finanzas.ui.theme.App_finanzasTheme
import com.example.app_finanzas.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "mi_plata_db"
        ).build()

        val repo = TransaccionesRepository(db.transaccionDao())
        val viewModel = MainViewModel(repo)

        setContent {
            App_finanzasTheme {
                NavGraph(viewModel)
            }
        }
    }
}