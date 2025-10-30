package com.example.helloformcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.helloformcompose.ui.theme.HelloFormComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HelloFormComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HelloForm()
                }
            }
        }
    }
}

@Composable
fun HelloForm() {
    // Estado persistente (sobrevive a rotaciones)
    var name by rememberSaveable { mutableStateOf("") }
    var greeting by rememberSaveable { mutableStateOf("") }

    // Controlador del teclado para ocultarlo
    val keyboardController = LocalSoftwareKeyboardController.current

    // Límite de caracteres
    val maxChars = 20

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título
        Text(
            text = "👋 Saludador",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )


        Spacer(modifier = Modifier.height(32.dp))

        // TextField con contador de caracteres
        OutlinedTextField(
            value = name,
            onValueChange = {
                // Reto 3: Limitar a 20 caracteres
                if (it.length <= maxChars) {
                    name = it
                }
            },
            label = { Text("Nombre") },
            placeholder = { Text("Escribe tu nombre...") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            // Reto 3: Contador de caracteres
            supportingText = {
                Text(
                    text = "${name.length}/$maxChars",
                    style = MaterialTheme.typography.bodySmall
                )
            },
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    if (name.isNotBlank()) {
                        greeting = "👋 Hola, $name"
                        keyboardController?.hide()
                    }
                }
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Button con validación
        Button(
            onClick = {
                // Lógica del saludo
                greeting = if (name.isBlank()) {
                    "Introduce tu nombre"
                } else {
                    "👋 Hola, $name"
                }
                // Reto 2: Ocultar teclado
                keyboardController?.hide()
            },
            // Reto 1: Botón deshabilitado si vacío
            enabled = name.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Saludar")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Resultado del saludo
        if (greeting.isNotEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (greeting.contains("Introduce")) {
                        MaterialTheme.colorScheme.errorContainer
                    } else {
                        MaterialTheme.colorScheme.primaryContainer
                    }
                )
            ) {
                Text(
                    text = greeting,
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}