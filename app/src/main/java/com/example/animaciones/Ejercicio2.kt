package com.example.animaciones

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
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
fun Ejercicio2(onVolver: () -> Unit) {
    var esVerde by rememberSaveable { mutableStateOf(false) }
    var modo by rememberSaveable { mutableStateOf(0) } // 0 = tween, 1 = spring, 2 = sin animación

    val nombreModo = when (modo) {
        0 -> "tween (1 segundo)"
        1 -> "spring"
        else -> "sin animación (snap)"
    }

    val especificacion: AnimationSpec<Color> = when (modo) {
        0 -> tween(durationMillis = 1000)
        1 -> spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        )
        else -> snap()
    }

    val colorCuadro by animateColorAsState(
        targetValue = if (esVerde) Color(0xFF4CAF50) else Color(0xFF2196F3),
        animationSpec = especificacion,
        label = "colorCuadro"
    )

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(180.dp)
                .background(colorCuadro)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = { esVerde = !esVerde }) {
            Text("Cambiar color")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { modo = (modo + 1) % 3 }) {
            Text("Animación: $nombreModo")
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(onClick = onVolver) { Text("Volver") }
    }
}