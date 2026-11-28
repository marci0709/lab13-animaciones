package com.example.animaciones

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.unit.dp

@Composable
fun AnimacionesApp() {
    var pantalla by rememberSaveable { mutableStateOf("menu") }

    if (pantalla != "menu") {
        BackHandler { pantalla = "menu" }
    }

    when (pantalla) {
        "menu" -> MenuPrincipal(onElegir = { pantalla = it })
        "Ejercicio 1: AnimatedVisibility" -> Ejercicio1(onVolver = { pantalla = "menu" })
        "Ejercicio 2: animateColorAsState" -> Ejercicio2(onVolver = { pantalla = "menu" })
        "Ejercicio 3: Tamaño y posición" -> Ejercicio3(onVolver = { pantalla = "menu" })
        "Ejercicio 4: AnimatedContent" -> Ejercicio4(onVolver = { pantalla = "menu" })
        "Ejercicio final: Videojuego" -> EjercicioFinal(onVolver = { pantalla = "menu" })
        else -> PantallaPendiente(nombre = pantalla, onVolver = { pantalla = "menu" })
    }
}

@Composable
fun MenuPrincipal(onElegir: (String) -> Unit) {
    val opciones = listOf(
        "Ejercicio 1: AnimatedVisibility",
        "Ejercicio 2: animateColorAsState",
        "Ejercicio 3: Tamaño y posición",
        "Ejercicio 4: AnimatedContent",
        "Ejercicio final: Videojuego"
    )
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Laboratorio 13: Animaciones")
        opciones.forEach { nombre ->
            Button(onClick = { onElegir(nombre) }, modifier = Modifier.fillMaxWidth()) {
                Text(nombre)
            }
        }
    }
}

@Composable
fun PantallaPendiente(nombre: String, onVolver: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Pendiente: $nombre")
        TextButton(onClick = onVolver) { Text("Volver") }
    }
}