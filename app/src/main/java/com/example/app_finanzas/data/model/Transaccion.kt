package com.example.app_finanzas.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transacciones")
data class Transaccion(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val tipo: String,
    val monto: Double,
    val categoria: String
)