package com.example.meuslocaisfavoritos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.room.Room
import com.example.meuslocaisfavoritos.data.*
import com.example.meuslocaisfavoritos.ui.theme.MeusLocaisFavoritosTheme
import com.example.meuslocaisfavoritos.view.LocalListScreen
import com.example.meuslocaisfavoritos.view.MapScreen

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {

    private lateinit var db: AppDatabase
    private lateinit var localDao: LocalDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializa o Room
        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "local-db"
        )
            .fallbackToDestructiveMigration()
            .build()
        localDao = db.localDao()

        setContent {
            MeusLocaisFavoritosTheme {
                val locaisSalvos by localDao.getAllLocais().collectAsState(initial = emptyList())

                Scaffold(
                    topBar = { TopAppBar(title = { Text("Meus Locais Favoritos") }) }
                ) { paddingValues ->

                    Column (Modifier.padding(paddingValues)) {
                        Box(Modifier.weight(2f)) {
                            MapScreen(localDao = localDao, locaisSalvos = locaisSalvos)
                        }

                        Box(Modifier.weight(1f)) {
                            LocalListScreen(locaisSalvos = locaisSalvos, localDao = localDao)
                        }
                    }
                }
            }
        }
    }
}