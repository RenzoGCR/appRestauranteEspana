package com.example.apprestaurantesespana

import android.provider.BaseColumns

// Cambiamos 'class' por 'object' para que las constantes sean accesibles directamente
object RestauranteContract {
    const val NOMBRE_BD = "RestaurantesEspana.db"
    const val VERSION = 1

    class Entrada : BaseColumns {
        companion object {
            const val TABLA = "restaurantes"
            const val IDCOL = "id"
            const val COLUMN_NOMBRE = "nombre"
            const val COLUMN_DIRECCION = "direccion"
            const val COLUMN_TIPO = "tipo"
            const val COLUMN_LATITUD = "latitud"
            const val COLUMN_LONGITUD = "longitud"
            const val COLUMN_CALIFICACION = "calificacion"
        }
    }
}