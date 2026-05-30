package com.example.pc1.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

enum class Actividad(val label: String, val caloriasPorMinuto: Int) {
    CORRER("Correr", 10),
    CAMINAR("Caminar", 5),
    NADAR("Nadar", 8),
    CICLISMO("Ciclismo", 7),
    YOGA("Yoga", 4)
}

enum class Intensidad(val label: String, val factor: Double) {
    BAJA("Baja", 0.8),
    MEDIA("Media", 1.0),
    ALTA("Alta", 1.2)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityTrackerScreen(onBack: () -> Unit) {
    var actividadSeleccionada by remember { mutableStateOf<Actividad?>(null) }
    var dropdownExpanded by remember { mutableStateOf(false) }
    var duracionTexto by remember { mutableStateOf("") }
    var intensidadSeleccionada by remember { mutableStateOf<Intensidad?>(null) }
    var resultado by remember { mutableStateOf<String?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Registro de Actividad Física",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Tipo de actividad",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            ExposedDropdownMenuBox(
                expanded = dropdownExpanded,
                onExpandedChange = { dropdownExpanded = !dropdownExpanded }
            ) {
                OutlinedTextField(
                    value = actividadSeleccionada?.label ?: "Seleccionar",
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, enabled = true)
                )
                ExposedDropdownMenu(
                    expanded = dropdownExpanded,
                    onDismissRequest = { dropdownExpanded = false }
                ) {
                    Actividad.entries.forEach { actividad ->
                        DropdownMenuItem(
                            text = { Text(actividad.label) },
                            onClick = {
                                actividadSeleccionada = actividad
                                dropdownExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = duracionTexto,
                onValueChange = { duracionTexto = it },
                label = { Text("Duración (minutos)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Intensidad",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Intensidad.entries.forEach { intensidad ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    RadioButton(
                        selected = intensidadSeleccionada == intensidad,
                        onClick = { intensidadSeleccionada = intensidad }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = intensidad.label,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val duracion = duracionTexto.toIntOrNull()
                    when {
                        actividadSeleccionada == null -> {
                            scope.launch {
                                snackbarHostState.showSnackbar("Debe seleccionar un tipo de actividad")
                            }
                        }
                        duracionTexto.isBlank() -> {
                            scope.launch {
                                snackbarHostState.showSnackbar("La duración es obligatoria")
                            }
                        }
                        duracion == null || duracion <= 0 -> {
                            scope.launch {
                                snackbarHostState.showSnackbar("La duración debe ser un número entero positivo")
                            }
                        }
                        intensidadSeleccionada == null -> {
                            scope.launch {
                                snackbarHostState.showSnackbar("Debe seleccionar una intensidad")
                            }
                        }
                        else -> {
                            val calorias = actividadSeleccionada!!.caloriasPorMinuto * duracion * intensidadSeleccionada!!.factor
                            resultado = "Calorías quemadas: ${"%.0f".format(calorias)} kcal"
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Calcular")
            }

            resultado?.let { msg ->
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = msg,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Regresar al menú principal")
            }
        }
    }
}
