package com.example.app_finanzas.data.local

import androidx.room.*
import com.example.app_finanzas.data.model.Transaccion

@Dao
interface TransaccionDao {

    @Query("SELECT * FROM transacciones")
    suspend fun getAll(): List<Transaccion>

    @Insert
    suspend fun insert(transaccion: Transaccion)
}