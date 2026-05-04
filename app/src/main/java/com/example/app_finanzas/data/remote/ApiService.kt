package com.example.app_finanzas.data.remote

import com.example.app_finanzas.data.model.Transaccion
import retrofit2.http.*

interface ApiService {

    @GET("transacciones")
    suspend fun getTransacciones(): List<Transaccion>

    @POST("transacciones")
    suspend fun addTransaccion(@Body t: Transaccion)
}