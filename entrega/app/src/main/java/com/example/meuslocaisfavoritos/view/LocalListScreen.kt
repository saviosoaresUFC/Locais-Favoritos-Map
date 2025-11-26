package com.example.meuslocaisfavoritos.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.meuslocaisfavoritos.data.LocalDao
import com.example.meuslocaisfavoritos.data.LocalFavorito
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.meuslocaisfavoritos.ui.theme.MapsGreen
import com.example.meuslocaisfavoritos.ui.theme.MapsBlue

@Composable
fun LocalListScreen(locaisSalvos: List<LocalFavorito>, localDao: LocalDao) {
    Column (Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        Text(
            "Locais Salvos:",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 8.dp, bottom = 12.dp)
        )

        LazyColumn (Modifier.fillMaxSize()) {
            items(locaisSalvos, key = { it.id }) { local ->
                Card (
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Row (
                        Modifier.fillMaxWidth().padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            // nome do Local
                            Text(local.nome, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold))
                            Text(local.descricao, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Normal))

                            // tags de coordenadas
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                CoordenadaTag(
                                    label = "Lat",
                                    value = "%.4f".format(local.latitude),
                                    isLatitude = true
                                )
                                CoordenadaTag(
                                    label = "Long",
                                    value = "%.4f".format(local.longitude),
                                    isLatitude = false
                                )
                            }
                        }

                        IconButton (
                            onClick = {
                                CoroutineScope(Dispatchers.IO).launch {
                                    localDao.deleteLocal(local)
                                }
                            }
                        ) {
                            Icon(
                                Icons.Filled.Delete,
                                contentDescription = "Excluir",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun CoordenadaTag(label: String, value: String, isLatitude: Boolean) {
    val backgroundColor = if (isLatitude) MapsGreen.copy(alpha = 0.1f) else MapsBlue.copy(alpha = 0.1f)
    val contentColor = if (isLatitude) MapsGreen else MapsBlue

    Row(
        modifier = Modifier
            .background(backgroundColor, RoundedCornerShape(4.dp))
            .padding(horizontal = 6.dp, vertical = 2.dp)
    ) {
        Text(
            text = "$label: ",
            color = contentColor,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp
        )
        Text(
            text = value,
            color = Color.Black.copy(alpha = 0.8f),
            fontSize = 12.sp
        )
    }
}