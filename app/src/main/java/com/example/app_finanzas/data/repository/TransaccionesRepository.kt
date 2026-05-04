package com.example.app_finanzas.data.repository

import com.example.app_finanzas.data.local.TransaccionDao
import com.example.app_finanzas.data.model.Transaccion
import com.example.app_finanzas.data.remote.RetrofitClient

class TransaccionesRepository(private val dao: TransaccionDao) {

    suspend fun getAll(): List<Transaccion> {
        return try {
            val remote = RetrofitClient.api.getTransacciones()
            remote
        } catch (e: Exception) {
            dao.getAll()
        }
    }

    suspend fun insert(t: Transaccion) {
        dao.insert(t)
        try {
            RetrofitClient.api.addTransaccion(t)
        } catch (_: Exception) {}
    }
}