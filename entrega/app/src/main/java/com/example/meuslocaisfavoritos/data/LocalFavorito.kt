package com.example.meuslocaisfavoritos.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "locais_favoritos")
data class LocalFavorito(

    @PrimaryKey(autoGenerate = true) val id: Int = 0,

    val nome: String,
    val descricao: String,
    val latitude: Double,
    val longitude: Double

)