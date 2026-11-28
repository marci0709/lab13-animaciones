package com.example.animaciones

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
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

@Composable
fun Ejercicio3(onVolver: () -> Unit) {
    var movido by rememberSaveable { mutableStateOf(false) }
    var ordenInvertido by rememberSaveable { mutableStateOf(false) }

    val tamano by animateDpAsState(
        targetValue = if (movido) 140.dp else 80.dp,
        animationSpec = tween(durationMillis = 800),
        label = "tamano"
    )
    val desplazamientoX by animateDpAsState(
        targetValue = if (movido) 150.dp else 0.dp,
        animationSpec = tween(durationMillis = 800),
        label = "desplazamientoX"
    )
    val desplazamientoY by animateDpAsState(
        targetValue = if (movido) 120.dp else 0.dp,
        animationSpec = tween(durationMillis = 800),
        label = "desplazamientoY"
    )

    val colorCuadro = Color(0xFFFFC107)

    // Orden A: offset primero -> se mueve el cuadro completo (fondo + contenido)
    // Orden B: offset al final -> el fondo se queda quieto y solo se mueve el contenido
    val modificadorCuadro = if (!ordenInvertido) {
        Modifier
            .offset(x = desplazamientoX, y = desplazamientoY)
            .size(tamano)
            .background(colorCuadro)
    } else {
        Modifier
            .size(tamano)
            .background(colorCuadro)
            .offset(x = desplazamientoX, y = desplazamientoY)
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.fillMaxWidth().height(320.dp)
        ) {
            Box(
                modifier = modificadorCuadro,
                contentAlignment = Alignment.Center
            ) {
                Text("Cuadro")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { movido = !movido }) {
            Text("Mover y cambiar tamaño")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { ordenInvertido = !ordenInvertido }) {
            Text(
                if (ordenInvertido) "Orden: size, background, offset"
                else "Orden: offset, size, background"
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(onClick = onVolver) { Text("Volver") }
    }
}