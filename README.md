# Juego del Ahorcado

Aplicación móvil para Android que reproduce el juego tradicional del ahorcado. Fue desarrollada en Kotlin y permite ingresar una palabra secreta para que otro jugador intente descubrirla letra por letra.

## Objetivo

El objetivo del proyecto es aplicar conceptos fundamentales del desarrollo móvil en Android, como el manejo de eventos, validación de entradas, control del estado de una aplicación y creación de elementos gráficos personalizados.

## Funcionalidades

- Registro de una palabra secreta.
- Ocultamiento de la palabra mediante guiones bajos.
- Validación para impedir palabras vacías o caracteres que no sean letras.
- Ingreso de letras mediante el teclado del dispositivo.
- Revelación automática de las letras acertadas.
- Registro y visualización de los errores cometidos.
- Dibujo progresivo del ahorcado.
- Mensajes para indicar si el jugador ganó o perdió.
- Visualización de la palabra correcta al perder.
- Opción para reiniciar el juego.

## Tecnologías utilizadas

- Kotlin
- Android Studio
- Android SDK
- XML
- AndroidX
- Canvas
- Gradle con Kotlin DSL

## Requisitos

Para ejecutar el proyecto se necesita:

- Android Studio.
- Java 11 o una versión compatible.
- Android SDK 24 o superior.
- Emulador de Android o dispositivo físico.

La aplicación establece las siguientes versiones:

- SDK mínimo: 24
- SDK objetivo: 36
- SDK de compilación: 36

## Estructura principal

### MainActivity.kt

Controla la lógica principal de la aplicación:

- Obtiene y valida la palabra secreta.
- Inicializa el estado de la partida.
- Procesa cada letra introducida.
- Actualiza la palabra mostrada.
- Registra los errores.
- Verifica si el jugador ganó o perdió.
- Permite comenzar una nueva partida.

### AhorcadoCanvas.kt

Es una vista personalizada que utiliza Canvas para dibujar:

- La base de la horca.
- El poste.
- La cuerda.
- La cabeza.
- El tronco.
- Los brazos.
- Las piernas.

Las partes del cuerpo se dibujan progresivamente según la cantidad de errores cometidos.

### activity_main.xml

Define la interfaz gráfica de la aplicación e incluye:

- Título del juego.
- Campo para introducir la palabra secreta.
- Botón para iniciar o reiniciar.
- Espacio para mostrar la palabra oculta.
- Campo para ingresar letras.
- Contador de errores.
- Área gráfica del ahorcado.

## Instalación y ejecución

1. Descargar o clonar el proyecto.
2. Abrir la carpeta `Ahorcado` en Android Studio.
3. Esperar a que Gradle sincronice las dependencias.
4. Seleccionar un emulador o conectar un dispositivo Android.
5. Presionar **Run** para compilar y ejecutar la aplicación.

## Instrucciones de uso

1. Introducir una palabra secreta.
2. Presionar el botón **Iniciar Juego**.
3. Ingresar una letra en el campo habilitado.
4. Revisar las letras descubiertas y el contador de errores.
5. Continuar hasta completar la palabra o alcanzar el límite de errores.
6. Presionar **Reiniciar Juego** para comenzar otra partida.

## Aprendizajes obtenidos

Con este proyecto se practicaron los siguientes conceptos:

- Desarrollo de aplicaciones Android con Kotlin.
- Diseño de interfaces mediante XML.
- Manejo de botones y campos de texto.
- Uso de `TextWatcher` para procesar entradas.
- Validación de datos.
- Control del estado de una partida.
- Creación de vistas personalizadas.
- Dibujo de elementos gráficos mediante Canvas.
- Actualización dinámica de la interfaz.

## Estado del proyecto

Proyecto académico funcional desarrollado como práctica de programación móvil.

## Autor

María
