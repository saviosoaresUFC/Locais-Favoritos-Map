package com.example.meuslocaisfavoritos.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.meuslocaisfavoritos.data.LocalDao
import com.example.meuslocaisfavoritos.data.LocalFavorito
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.collections.forEach
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@Composable
fun MapScreen(
    localDao: LocalDao,
    locaisSalvos: List<LocalFavorito>
) {
    var showNameDialog by remember { mutableStateOf(false) }
    var tempLatLng by remember { mutableStateOf<LatLng?>(null) }
    var inputName by remember { mutableStateOf("") }
    var inputDescription by remember { mutableStateOf("") }

    var cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(LatLng(-4.9780, -39.0208), 10f)
    }

    // Mapa
    GoogleMap (
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState,
        onMapClick = { latLng ->
            tempLatLng = latLng
            showNameDialog = true // abre o modal
        }
    ) {
        locaisSalvos.forEach { local ->
            Marker (
                state = MarkerState(position = LatLng(local.latitude, local.longitude)),
                title = local.nome,
                snippet = local.descricao
            )
        }
    }

    // Modal
    if (showNameDialog) {
        Dialog(onDismissRequest = { showNameDialog = false }) {
            Card (Modifier.padding(16.dp)) {
                Column (
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Nomeie seu local", style = MaterialTheme.typography.titleLarge)
                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = inputName,
                        onValueChange = { inputName = it },
                        label = { Text("Nome do local") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words)
                    )
                    OutlinedTextField(
                        value = inputDescription,
                        onValueChange = { inputDescription = it },
                        label = { Text("Descrição (opcional)") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words)
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    Button (
                        onClick = {
                            val name = inputName.ifEmpty { "Local sem Nome" }

                            tempLatLng?.let {
                                val novoLocal = LocalFavorito(
                                    nome = name,
                                    descricao = inputDescription,
                                    latitude = it.latitude,
                                    longitude = it.longitude
                                )
                                CoroutineScope(Dispatchers.IO).launch { localDao.insertLocal(novoLocal) }
                            }
                            // reseta e fecha
                            inputName = ""
                            inputDescription = ""
                            showNameDialog = false
                        },
                        enabled = inputName.isNotEmpty()
                    ) {
                        Text("Salvar Local")
                    }
                }
            }
        }
    }
}