package com.example.apprestaurantesespana

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBOpenHelper private constructor(context: Context?) :
    SQLiteOpenHelper(context, RestauranteContract.NOMBRE_BD, null, RestauranteContract.VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        try {
            db.execSQL(
                "CREATE TABLE ${RestauranteContract.Entrada.TABLA} (" +
                        "${RestauranteContract.Entrada.IDCOL} INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "${RestauranteContract.Entrada.COLUMN_NOMBRE} TEXT NOT NULL, " +
                        "${RestauranteContract.Entrada.COLUMN_DIRECCION} TEXT, " +
                        "${RestauranteContract.Entrada.COLUMN_TIPO} TEXT, " +
                        "${RestauranteContract.Entrada.COLUMN_LATITUD} REAL, " +
                        "${RestauranteContract.Entrada.COLUMN_LONGITUD} REAL, " +
                        "${RestauranteContract.Entrada.COLUMN_CALIFICACION} REAL);"
            )
            inicializarBBDD(db)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS ${RestauranteContract.Entrada.TABLA};")
        onCreate(db)
    }

    private fun inicializarBBDD(db: SQLiteDatabase) {
        // Aquí integramos la lista de tu archivo restaurantes.kt
        val restaurantes = listOf(
            ContentValues().apply {
                put(RestauranteContract.Entrada.COLUMN_NOMBRE, "La Paella Dorada")
                put(RestauranteContract.Entrada.COLUMN_DIRECCION, "Calle Mayor 12, Madrid")
                put(RestauranteContract.Entrada.COLUMN_TIPO, "Española")
                put(RestauranteContract.Entrada.COLUMN_LATITUD, 40.4168)
                put(RestauranteContract.Entrada.COLUMN_LONGITUD, -3.7038)
                put(RestauranteContract.Entrada.COLUMN_CALIFICACION, 4.7f)
            },
            ContentValues().apply {
                put(RestauranteContract.Entrada.COLUMN_NOMBRE, "Trattoria Bella")
                put(RestauranteContract.Entrada.COLUMN_DIRECCION, "Plaza Italia 5, Barcelona")
                put(RestauranteContract.Entrada.COLUMN_TIPO, "Italiana")
                put(RestauranteContract.Entrada.COLUMN_LATITUD, 41.3851)
                put(RestauranteContract.Entrada.COLUMN_LONGITUD, 2.1734)
                put(RestauranteContract.Entrada.COLUMN_CALIFICACION, 4.5f)
            },
            ContentValues().apply {
                put(RestauranteContract.Entrada.COLUMN_NOMBRE, "Sushi Tokyo")
                put(RestauranteContract.Entrada.COLUMN_DIRECCION, "Av. Gran Vía 23, Valencia")
                put(RestauranteContract.Entrada.COLUMN_TIPO, "Japonesa")
                put(RestauranteContract.Entrada.COLUMN_LATITUD, 39.4699)
                put(RestauranteContract.Entrada.COLUMN_LONGITUD, -0.3763)
                put(RestauranteContract.Entrada.COLUMN_CALIFICACION, 4.8f)
            },
            ContentValues().apply {
                put(RestauranteContract.Entrada.COLUMN_NOMBRE, "El Faro de Cádiz")
                put(RestauranteContract.Entrada.COLUMN_DIRECCION, "Paseo Marítimo 2, Cádiz")
                put(RestauranteContract.Entrada.COLUMN_TIPO, "Andaluza")
                put(RestauranteContract.Entrada.COLUMN_LATITUD, 36.5291)
                put(RestauranteContract.Entrada.COLUMN_LONGITUD, -6.2947)
                put(RestauranteContract.Entrada.COLUMN_CALIFICACION, 4.9f)
            },
            ContentValues().apply {
                put(RestauranteContract.Entrada.COLUMN_NOMBRE, "Casa Lola Málaga")
                put(RestauranteContract.Entrada.COLUMN_DIRECCION, "Calle Mariscos 15, Málaga")
                put(RestauranteContract.Entrada.COLUMN_TIPO, "Marisquería")
                put(RestauranteContract.Entrada.COLUMN_LATITUD, 36.7213)
                put(RestauranteContract.Entrada.COLUMN_LONGITUD, -4.4214)
                put(RestauranteContract.Entrada.COLUMN_CALIFICACION, 4.6f)
            },
            ContentValues().apply {
                put(RestauranteContract.Entrada.COLUMN_NOMBRE, "Verde Vida")
                put(RestauranteContract.Entrada.COLUMN_DIRECCION, "Calle Verde 7, Zaragoza")
                put(RestauranteContract.Entrada.COLUMN_TIPO, "Vegetariana")
                put(RestauranteContract.Entrada.COLUMN_LATITUD, 41.6488)
                put(RestauranteContract.Entrada.COLUMN_LONGITUD, -0.8891)
                put(RestauranteContract.Entrada.COLUMN_CALIFICACION, 4.6f)
            },
            ContentValues().apply {
                put(RestauranteContract.Entrada.COLUMN_NOMBRE, "Asado Porteño")
                put(RestauranteContract.Entrada.COLUMN_DIRECCION, "Av. Argentina 22, Sevilla")
                put(RestauranteContract.Entrada.COLUMN_TIPO, "Argentina")
                put(RestauranteContract.Entrada.COLUMN_LATITUD, 37.3891)
                put(RestauranteContract.Entrada.COLUMN_LONGITUD, -5.9845)
                put(RestauranteContract.Entrada.COLUMN_CALIFICACION, 4.9f)
            },
            ContentValues().apply {
                put(RestauranteContract.Entrada.COLUMN_NOMBRE, "Bangkok Nights")
                put(RestauranteContract.Entrada.COLUMN_DIRECCION, "Calle Siam 3, Granada")
                put(RestauranteContract.Entrada.COLUMN_TIPO, "Tailandesa")
                put(RestauranteContract.Entrada.COLUMN_LATITUD, 37.1773)
                put(RestauranteContract.Entrada.COLUMN_LONGITUD, -3.5986)
                put(RestauranteContract.Entrada.COLUMN_CALIFICACION, 4.4f)
            },
            ContentValues().apply {
                put(RestauranteContract.Entrada.COLUMN_NOMBRE, "Le Bistro")
                put(RestauranteContract.Entrada.COLUMN_DIRECCION, "Rue Eiffel 10, San Sebastián")
                put(RestauranteContract.Entrada.COLUMN_TIPO, "Francesa")
                put(RestauranteContract.Entrada.COLUMN_LATITUD, 43.3129)
                put(RestauranteContract.Entrada.COLUMN_LONGITUD, -1.9748)
                put(RestauranteContract.Entrada.COLUMN_CALIFICACION, 4.7f)
            },
            ContentValues().apply {
                put(RestauranteContract.Entrada.COLUMN_NOMBRE, "Curry Palace")
                put(RestauranteContract.Entrada.COLUMN_DIRECCION, "Calle Bombay 18, Palma")
                put(RestauranteContract.Entrada.COLUMN_TIPO, "India")
                put(RestauranteContract.Entrada.COLUMN_LATITUD, 39.5696)
                put(RestauranteContract.Entrada.COLUMN_LONGITUD, 2.6502)
                put(RestauranteContract.Entrada.COLUMN_CALIFICACION, 4.5f)
            },
            // ... (añade aquí el resto de elementos de tu lista)
            ContentValues().apply {
                put(RestauranteContract.Entrada.COLUMN_NOMBRE, "Casa Dragón")
                put(RestauranteContract.Entrada.COLUMN_DIRECCION, "Paseo Imperial 15, Bilbao")
                put(RestauranteContract.Entrada.COLUMN_TIPO, "China")
                put(RestauranteContract.Entrada.COLUMN_LATITUD, 43.2627)
                put(RestauranteContract.Entrada.COLUMN_LONGITUD, -2.9253)
                put(RestauranteContract.Entrada.COLUMN_CALIFICACION, 4.2f)
            }
        )

        for (res in restaurantes) {
            db.insert(RestauranteContract.Entrada.TABLA, null, res)
        }
    }

    companion object {
        private var instance: DBOpenHelper? = null
        fun getInstance(context: Context?): DBOpenHelper {
            if (instance == null) instance = DBOpenHelper(context)
            return instance!!
        }
    }
}