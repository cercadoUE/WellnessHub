package com.example.pc1.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onNavigateToWaterCalculator: () -> Unit,
    onNavigateToActivityTracker: () -> Unit,
    onNavigateToCarCatalog: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Menú Principal",
            style = MaterialTheme.typography.headlineLarge,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = onNavigateToWaterCalculator,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculadora de consumo de agua")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onNavigateToActivityTracker,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registro de actividad física")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onNavigateToCarCatalog,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Catálogo de Autos deportivos")
        }
    }
}
