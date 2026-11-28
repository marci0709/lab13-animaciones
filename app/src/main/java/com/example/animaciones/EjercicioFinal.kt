package com.example.animaciones

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

private enum class FaseJuego { Inicio, Jugando, Fin }

private const val DURACION_PARTIDA = 30

@Composable
fun EjercicioFinal(onVolver: () -> Unit) {
    var fase by rememberSaveable { mutableStateOf(FaseJuego.Inicio) }
    var puntaje by rememberSaveable { mutableIntStateOf(0) }
    var tiempo by rememberSaveable { mutableIntStateOf(DURACION_PARTIDA) }

    // Cuenta regresiva: se reinicia cada vez que cambia la fase
    LaunchedEffect(fase) {
        if (fase == FaseJuego.Jugando) {
            while (tiempo > 0) {
                delay(1000)
                tiempo--
            }
            fase = FaseJuego.Fin
        }
    }

    Box(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        AnimatedContent(
            targetState = fase,
            transitionSpec = {
                fadeIn(animationSpec = tween(durationMillis = 500, delayMillis = 200)) togetherWith
                        fadeOut(animationSpec = tween(durationMillis = 200))
            },
            label = "faseJuego"
        ) { faseActual ->
            when (faseActual) {
                FaseJuego.Inicio -> PantallaInicio(
                    onJugar = {
                        puntaje = 0
                        tiempo = DURACION_PARTIDA
                        fase = FaseJuego.Jugando
                    },
                    onVolver = onVolver
                )

                FaseJuego.Jugando -> PantallaJugando(puntaje = puntaje, tiempo = tiempo)

                FaseJuego.Fin -> PantallaFin(
                    puntaje = puntaje,
                    onReintentar = {
                        puntaje = 0
                        tiempo = DURACION_PARTIDA
                        fase = FaseJuego.Jugando
                    },
                    onVolver = onVolver
                )
            }
        }
    }
}

@Composable
private fun PantallaInicio(onJugar: () -> Unit, onVolver: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🐥🐰", style = MaterialTheme.typography.displayLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Granja Pop", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "Toca a los pollitos 🐥 (+1)\nNo despiertes a los conejitos 🐰 (-2)",
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = onJugar) { Text("¡Jugar!") }
        TextButton(onClick = onVolver) { Text("Volver") }
    }
}

@Composable
private fun PantallaJugando(puntaje: Int, tiempo: Int) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("🐥 Puntos: $puntaje", style = MaterialTheme.typography.titleLarge)
            Text("⏱ $tiempo s", style = MaterialTheme.typography.titleLarge)
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text("Aquí irá el tablero de madrigueras")
    }
}

@Composable
private fun PantallaFin(puntaje: Int, onReintentar: () -> Unit, onVolver: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("¡Se acabó el tiempo!", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(12.dp))
        Text("Puntaje final: $puntaje", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = onReintentar) { Text("Jugar de nuevo") }
        TextButton(onClick = onVolver) { Text("Volver") }
    }
}