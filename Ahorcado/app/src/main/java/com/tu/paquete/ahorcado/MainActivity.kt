package com.tu.paquete.ahorcado //

import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var palabraSecreta: String? = null
    private var palabraMostrada = StringBuilder()
    private var erroresActuales = 0
    private val maxErrores = 7

    // Vistas
    private lateinit var etPalabraSecreta: EditText
    private lateinit var btnIniciar: Button
    private lateinit var tvPalabraOculta: TextView
    private lateinit var etEntradaTeclado: EditText
    private lateinit var tvIntentos: TextView
    private lateinit var ahorcaditoCanvas: AhorcadoCanvas

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar componentes visuales
        etPalabraSecreta = findViewById(R.id.etPalabraSecreta)
        btnIniciar = findViewById(R.id.btnIniciar)
        tvPalabraOculta = findViewById(R.id.tvPalabraOculta)
        etEntradaTeclado = findViewById(R.id.etEntradaTeclado)
        tvIntentos = findViewById(R.id.tvIntentos)
        ahorcaditoCanvas = findViewById(R.id.ahorcaditoCanvas)

        // Evento para procesar e iniciar la palabra oculta
        btnIniciar.setOnClickListener {
            val entrada = etPalabraSecreta.text.toString().trim().uppercase()

            if (entrada.isEmpty()) {
                etPalabraSecreta.error = "La palabra no puede estar vacía"
            } else if (!entrada.all { it.isLetter() }) {
                etPalabraSecreta.error = "La palabra solo debe contener letras"
            } else {
                // Configurar condiciones iniciales del juego
                palabraSecreta = entrada
                erroresActuales = 0
                palabraMostrada.clear()

                // Llenar con guiones bajos segun la longitud
                for (i in entrada.indices) {
                    palabraMostrada.append("_")
                }

                // Actualizar interfaz
                actualizarPantalla()
                ahorcaditoCanvas.setErrores(0)

                // Intercambiar visibilidad de las vistas
                etPalabraSecreta.visibility = View.GONE
                btnIniciar.visibility = View.GONE
                tvPalabraOculta.visibility = View.VISIBLE
                etEntradaTeclado.visibility = View.VISIBLE
                tvIntentos.visibility = View.VISIBLE
                ahorcaditoCanvas.visibility = View.VISIBLE

                etEntradaTeclado.requestFocus()
            }
        }

        // Listener para procesar letras de manera automática desde el teclado nativo
        etEntradaTeclado.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                val letraInsertada = s.toString().trim().uppercase()
                if (letraInsertada.isNotEmpty()) {
                    procesarLetra(letraInsertada[0])
                    etEntradaTeclado.setText("") // Limpiar casilla para la siguiente letra
                }
            }
        })
    }

    private fun procesarLetra(letra: Char) {
        val palabra = palabraSecreta
        if (palabra == null) return

        var letraAcertada = false

        // Verificar si la letra ingresada se encuentra dentro del texto real
        for (i in palabra.indices) {
            if (palabra[i] == letra) {
                palabraMostrada.setCharAt(i, letra)
                letraAcertada = true
            }
        }

        if (!letraAcertada) {
            erroresActuales++
            ahorcaditoCanvas.setErrores(erroresActuales)
        }

        actualizarPantalla()
        verificarEstadoDelJuego(palabra)
    }

    private fun actualizarPantalla() {
        // Formatear la cadena para poner espacios entre los guiones bajos
        val textoConEspacios = palabraMostrada.toString().chunked(1).joinToString(" ")
        tvPalabraOculta.text = textoConEspacios
        tvIntentos.text = "Errores: $erroresActuales / $maxErrores"
    }

    private fun verificarEstadoDelJuego(palabraOriginal: String) {
        if (!palabraMostrada.contains('_')) {
            Toast.makeText(this, "¡Ganaste!", Toast.LENGTH_LONG).show()
            finalizarJuego()
        } else if (erroresActuales >= maxErrores) {
            Toast.makeText(this, "Perdiste. La palabra era: $palabraOriginal", Toast.LENGTH_LONG).show()
            tvPalabraOculta.text = palabraOriginal.chunked(1).joinToString(" ")
            finalizarJuego()
        }
    }

    private fun finalizarJuego() {
        etEntradaTeclado.visibility = View.GONE
        etPalabraSecreta.text.clear()
        etPalabraSecreta.visibility = View.VISIBLE
        btnIniciar.visibility = View.VISIBLE
        btnIniciar.text = "Reiniciar Juego"
    }
}