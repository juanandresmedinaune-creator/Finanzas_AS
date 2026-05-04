package com.example.app_finanzas.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_finanzas.data.model.Transaccion
import com.example.app_finanzas.data.repository.TransaccionesRepository
import kotlinx.coroutines.launch

class MainViewModel(
    private val repo: TransaccionesRepository
) : ViewModel() {

    var lista by mutableStateOf<List<Transaccion>>(emptyList())
        private set

    fun cargar() {
        viewModelScope.launch {
            lista = repo.getAll()
        }
    }

    fun agregar(t: Transaccion) {
        viewModelScope.launch {
            repo.insert(t)
            cargar()
        }
    }
}