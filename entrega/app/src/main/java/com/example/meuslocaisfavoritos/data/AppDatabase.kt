package com.example.meuslocaisfavoritos.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [LocalFavorito::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun localDao(): LocalDao

}