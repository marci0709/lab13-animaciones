package com.example.animaciones

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private enum class EstadoPantalla { Cargando, Contenido, Error }

@Composable
fun Ejercicio4(onVolver: () -> Unit) {
    var estado by rememberSaveable { mutableStateOf(EstadoPantalla.Cargando) }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.fillMaxWidth().height(200.dp),
            contentAlignment = Alignment.Center
        ) {
            AnimatedContent(
                targetState = estado,
                transitionSpec = {
                    // El contenido nuevo espera 300 ms (lo que tarda en salir el anterior)
                    fadeIn(animationSpec = tween(durationMillis = 700, delayMillis = 300)) togetherWith
                            fadeOut(animationSpec = tween(durationMillis = 300))
                },
                label = "estadoPantalla"
            ) { estadoActual ->
                when (estadoActual) {
                    EstadoPantalla.Cargando -> Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator()
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Cargando datos...", style = MaterialTheme.typography.titleMedium)
                    }

                    EstadoPantalla.Contenido -> Text(
                        "¡Datos cargados correctamente!",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color(0xFF4CAF50)
                    )

                    EstadoPantalla.Error -> Text(
                        "Ocurrió un error al cargar los datos",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = { estado = EstadoPantalla.Cargando }) { Text("Cargando") }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { estado = EstadoPantalla.Contenido }) { Text("Contenido") }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { estado = EstadoPantalla.Error }) { Text("Error") }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(onClick = onVolver) { Text("Volver") }
    }
}