package com.example.act28abr2026

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AhorcadoActivity : AppCompatActivity() {

    private val palabras = listOf("KOTLIN", "ANDROID", "ESTUDIANTE", "MOVIL", "PROGRAMA", "JAVA", "XML")
    private lateinit var palabraSeleccionada: String
    private lateinit var palabraOculta: CharArray
    private var intentosRestantes = 6
    private val letrasUsadas = mutableListOf<Char>()

    private lateinit var tvPalabra: TextView
    private lateinit var tvIntentos: TextView
    private lateinit var tvUsadas: TextView
    private lateinit var etLetra: EditText
    private lateinit var btnProbar: Button
    private lateinit var btnReiniciar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ahorcado)

        tvPalabra = findViewById(R.id.tvPalabraOculta)
        tvIntentos = findViewById(R.id.tvIntentos)
        tvUsadas = findViewById(R.id.tvLetrasUsadas)
        etLetra = findViewById(R.id.etLetra)
        btnProbar = findViewById(R.id.btnProbarLetra)
        btnReiniciar = findViewById(R.id.btnReiniciar)

        iniciarJuego()

        btnProbar.setOnClickListener {
            val letraStr = etLetra.text.toString().uppercase()
            if (letraStr.isEmpty()) {
                Toast.makeText(this, "Ingresa una letra", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val letra = letraStr[0]
            etLetra.text.clear()

            if (letrasUsadas.contains(letra)) {
                Toast.makeText(this, "Ya usaste esa letra", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            letrasUsadas.add(letra)
            procesarLetra(letra)
        }

        btnReiniciar.setOnClickListener {
            iniciarJuego()
        }
    }

    private fun iniciarJuego() {
        palabraSeleccionada = palabras.random().uppercase()
        palabraOculta = CharArray(palabraSeleccionada.length) { '_' }
        intentosRestantes = 6
        letrasUsadas.clear()

        actualizarUI()
        btnProbar.isEnabled = true
        btnReiniciar.visibility = View.GONE
    }

    private fun procesarLetra(letra: Char) {
        var acierto = false
        for (i in palabraSeleccionada.indices) {
            if (palabraSeleccionada[i] == letra) {
                palabraOculta[i] = letra
                acierto = true
            }
        }

        if (!acierto) {
            intentosRestantes--
        }

        actualizarUI()
        verificarEstado()
    }

    private fun actualizarUI() {
        tvPalabra.text = palabraOculta.joinToString(" ")
        tvIntentos.text = "Intentos restantes: $intentosRestantes"
        tvUsadas.text = "Letras usadas: ${letrasUsadas.joinToString(", ")}"
    }

    private fun verificarEstado() {
        if (!palabraOculta.contains('_')) {
            Toast.makeText(this, "¡FELICIDADES! Ganaste", Toast.LENGTH_LONG).show()
            terminarJuego()
        } else if (intentosRestantes <= 0) {
            Toast.makeText(this, "PERDISTE. La palabra era: $palabraSeleccionada", Toast.LENGTH_LONG).show()
            terminarJuego()
        }
    }

    private fun terminarJuego() {
        btnProbar.isEnabled = false
        btnReiniciar.visibility = View.VISIBLE
    }
}
