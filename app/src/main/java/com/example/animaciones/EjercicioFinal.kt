package com.example.animaciones

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.clickable

private enum class FaseJuego { Inicio, Jugando, Fin }

private const val DURACION_PARTIDA = 30

private enum class Animal(val emoji: String, val puntos: Int) {
    Pollito("🐥", 1),
    Conejito("🐰", -2)
}

// El id sirve para saber si el animalito de una madriguera sigue siendo el mismo
private data class Aparicion(val id: Int, val animal: Animal)

@Composable
fun EjercicioFinal(onVolver: () -> Unit) {
    var fase by rememberSaveable { mutableStateOf(FaseJuego.Inicio) }
    var puntaje by rememberSaveable { mutableIntStateOf(0) }
    var tiempo by rememberSaveable { mutableIntStateOf(DURACION_PARTIDA) }
    val animales = remember {
        mutableStateListOf<Aparicion?>().apply { repeat(9) { add(null) } }
    }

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
    // Hace aparecer un animalito cada 0.8 s en una madriguera libre
    LaunchedEffect(fase) {
        if (fase == FaseJuego.Jugando) {
            for (i in animales.indices) animales[i] = null
            var contador = 0
            while (true) {
                delay(800)
                val libres = animales.indices.filter { animales[it] == null }
                if (libres.isNotEmpty()) {
                    val hueco = libres.random()
                    val animal = if (Random.nextInt(100) < 70) Animal.Pollito else Animal.Conejito
                    contador++
                    val aparicion = Aparicion(contador, animal)
                    animales[hueco] = aparicion
                    launch {
                        delay(1300)
                        if (animales[hueco]?.id == aparicion.id) animales[hueco] = null
                    }
                }
            }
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

                FaseJuego.Jugando -> PantallaJugando(
                    puntaje = puntaje,
                    tiempo = tiempo,
                    animales = animales,
                    onTocar = { indice ->
                        val aparicion = animales[indice]
                        if (aparicion != null) {
                            puntaje += aparicion.animal.puntos
                            animales[indice] = null
                        }
                    }
                )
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
private fun PantallaJugando(
    puntaje: Int,
    tiempo: Int,
    animales: List<Aparicion?>,
    onTocar: (Int) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("🐥 Puntos: ", style = MaterialTheme.typography.titleLarge)
                AnimatedContent(
                    targetState = puntaje,
                    transitionSpec = {
                        if (targetState > initialState) {
                            (slideInVertically { altura -> altura } + fadeIn()) togetherWith
                                    (slideOutVertically { altura -> -altura } + fadeOut())
                        } else {
                            (slideInVertically { altura -> -altura } + fadeIn()) togetherWith
                                    (slideOutVertically { altura -> altura } + fadeOut())
                        }
                    },
                    label = "puntaje"
                ) { valor ->
                    Text("$valor", style = MaterialTheme.typography.titleLarge)
                }
            }
            Text("⏱ $tiempo s", style = MaterialTheme.typography.titleLarge)
        }
        Spacer(modifier = Modifier.height(32.dp))
        Tablero(animales = animales, onTocar = onTocar)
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

@Composable
private fun Tablero(animales: List<Aparicion?>, onTocar: (Int) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        for (fila in 0 until 3) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                for (columna in 0 until 3) {
                    val indice = fila * 3 + columna
                    Madriguera(
                        aparicion = animales[indice],
                        onTocar = { onTocar(indice) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun Madriguera(
    aparicion: Aparicion?,
    onTocar: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Recordamos el último emoji para que se vea durante la animación de salida
    var ultimoEmoji by remember { mutableStateOf("🐥") }
    if (aparicion != null) ultimoEmoji = aparicion.animal.emoji

    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(CircleShape)
            .background(Color(0xFF8D6E63))
            .clickable(enabled = aparicion != null) { onTocar() },
        contentAlignment = Alignment.Center
    ) {
        AnimatedVisibility(
            visible = aparicion != null,
            enter = scaleIn(animationSpec = tween(250)) + fadeIn(animationSpec = tween(250)),
            exit = scaleOut(animationSpec = tween(200)) + fadeOut(animationSpec = tween(200))
        ) {
            Text(ultimoEmoji, fontSize = 44.sp)
        }
    }
}