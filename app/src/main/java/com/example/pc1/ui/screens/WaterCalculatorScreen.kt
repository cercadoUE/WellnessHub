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
import androidx.compose.material3.MaterialTheme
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

enum class Genero(val label: String, val factor: Double) {
    MASCULINO("Masculino", 1.02),
    FEMENINO("Femenino", 1.01),
    SIN_ESPECIFICAR("Sin especificar", 1.00)
}

@Composable
fun WaterCalculatorScreen(onBack: () -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var pesoTexto by remember { mutableStateOf("") }
    var generoSeleccionado by remember { mutableStateOf<Genero?>(null) }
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
                text = "Calculadora de consumo de agua",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = pesoTexto,
                onValueChange = { pesoTexto = it },
                label = { Text("Peso corporal (kg)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Género",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Genero.entries.forEach { genero ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    RadioButton(
                        selected = generoSeleccionado == genero,
                        onClick = { generoSeleccionado = genero }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = genero.label,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val peso = pesoTexto.toDoubleOrNull()
                    when {
                        nombre.isBlank() || pesoTexto.isBlank() -> {
                            scope.launch {
                                snackbarHostState.showSnackbar("Todos los campos son obligatorios")
                            }
                        }
                        peso == null || peso < 5 || peso > 200 -> {
                            scope.launch {
                                snackbarHostState.showSnackbar("El peso debe ser un número positivo entre 5 y 200")
                            }
                        }
                        generoSeleccionado == null -> {
                            scope.launch {
                                snackbarHostState.showSnackbar("Debe seleccionar un género")
                            }
                        }
                        else -> {
                            val litros = peso * 0.035 * generoSeleccionado!!.factor
                            resultado = "$nombre debe beber aproximadamente ${"%.2f".format(litros)} litros de agua al día"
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
