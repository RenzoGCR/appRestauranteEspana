package com.example.apprestaurantesespana

data class Restaurante(
    val nombre: String,
    val direccion: String,
    val latitud: Double,
    val longitud: Double,
    val foto: String
)

object RestauranteProvider {
    fun cargarLista(): List<Restaurante> {
        return listOf(
            Restaurante("Restaurante Botín", "Madrid", 40.4137, -3.7077, "botin"),
            Restaurante("El Celler de Can Roca", "Girona", 41.9841, 2.8105, "can_roca"),
            Restaurante("Cañadío", "Santander", 43.4623, -3.8047, "canadio")
        )
    }
}