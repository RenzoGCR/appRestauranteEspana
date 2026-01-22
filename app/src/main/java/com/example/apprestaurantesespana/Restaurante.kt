package com.example.apprestaurantesespana

data class Restaurante(
    val id: Int,
    val nombre: String,
    val direccion: String,
    val tipo: String,
    val latitud: Double,
    val longitud: Double,
    val calificacion: Float
)