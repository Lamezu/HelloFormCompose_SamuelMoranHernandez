👋 Compose — “Saludador”

🧠 Objetivo

Practicar el desarrollo con Jetpack Compose creando un formulario simple donde el usuario:

Escribe su nombre.

Pulsa un botón para saludar.

Ve un mensaje dinámico en pantalla.

🏗️ Estructura del proyecto

El proyecto se llama HelloFormCompose y contiene una sola pantalla principal (MainActivity) con un composable central llamado HelloForm().

Componentes principales

TextField: permite al usuario escribir su nombre.

Button: ejecuta la acción de saludo.

Text dentro de una Card: muestra el resultado del saludo.

Estado persistente con rememberSaveable para conservar los datos al rotar el dispositivo.

Control del teclado con LocalSoftwareKeyboardController para ocultarlo tras pulsar “Done” o el botón.

⚙️ Funcionamiento
Acción	Resultado esperado
Campo vacío + botón	Muestra “Introduce tu nombre” en una tarjeta roja.
Campo con texto + botón	Muestra “👋 Hola, <nombre>” en una tarjeta azul.
Pulsar “Done” en el teclado	Ejecuta el saludo y oculta el teclado.
Escribir más de 20 caracteres	Se bloquea la escritura (máx. 20).
Rotar pantalla	El texto y saludo se conservan.

💡 Código clave (resumen)
var name by rememberSaveable { mutableStateOf("") }
var greeting by rememberSaveable { mutableStateOf("") }

OutlinedTextField(
    value = name,
    onValueChange = { if (it.length <= 20) name = it },
    label = { Text("Nombre") },
    supportingText = { Text("${name.length}/20") },
    keyboardActions = KeyboardActions(
        onDone = {
            if (name.isNotBlank()) greeting = "👋 Hola, $name"
            keyboardController?.hide()
        }
    )
)

Button(
    onClick = {
        greeting = if (name.isBlank()) "Introduce tu nombre" else "👋 Hola, $name"
        keyboardController?.hide()
    },
    enabled = name.isNotBlank()
) {
    Text("Saludar")
}

🎯 Retos opcionales implementados

✅ Reto 1: Botón deshabilitado si el campo está vacío
✅ Reto 2: Ocultar teclado tras saludar
✅ Reto 3: Límite de 20 caracteres + contador dinámico

📸 Ejemplo visual

(Agrega aquí una captura o GIF de tu app funcionando)
Ejemplo:

🚀 Cómo probarlo

Clona este repositorio:

git clone https://github.com/tuusuario/HelloFormCompose.git


Ábrelo en Android Studio (Giraffe o superior).

Ejecuta la app en un emulador o dispositivo Android.

Escribe tu nombre, presiona Saludar, ¡y listo!
