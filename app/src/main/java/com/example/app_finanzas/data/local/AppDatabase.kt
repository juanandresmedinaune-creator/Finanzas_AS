package com.example.app_finanzas.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.app_finanzas.data.model.Transaccion

@Database(entities = [Transaccion::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transaccionDao(): TransaccionDao
}