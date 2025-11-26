package com.example.meuslocaisfavoritos.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface LocalDao {

    @Query("SELECT * FROM locais_favoritos ORDER BY id DESC")
    fun getAllLocais(): Flow<List<LocalFavorito>> // FLOW observa as mudanças no Compose

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLocal(local: LocalFavorito)

    @Delete
    suspend fun deleteLocal(local: LocalFavorito)

}