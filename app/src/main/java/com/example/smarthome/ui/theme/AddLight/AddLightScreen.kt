package com.example.smarthome.ui.theme.AddLight

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.navigation.NavController
import com.example.smarthome.ui.theme.light.LightViewModel


@Composable
@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

fun AddLightScreen(
    navController: NavController,
    lightViewModel: LightViewModel,
    onSaveClick: (String) -> Unit,
    onBackClick: () -> Unit
) {
    var lightName by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Añadir Luz") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // Campo de texto
            OutlinedTextField(
                value = lightName,
                onValueChange = { lightName = it },
                label = { Text("Nombre de la luz") },
                modifier = Modifier.fillMaxWidth()
            )

            // Botón de guardar
            Button(
                onClick = {
                    if (lightName.isNotBlank()) {
                        onSaveClick(lightName)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar Luz")
            }
        }
    }
}
