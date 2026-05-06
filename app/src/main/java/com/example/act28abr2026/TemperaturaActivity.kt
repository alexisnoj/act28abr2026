package com.example.act28abr2026

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TemperaturaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_temperatura)

        val etCelsius: EditText = findViewById(R.id.etCelsius)
        val btnConvertir: Button = findViewById(R.id.btnConvertirTemp)
        val tvResultado: TextView = findViewById(R.id.tvResultadoTemp)

        btnConvertir.setOnClickListener {
            val celsiusStr = etCelsius.text.toString()

            if (celsiusStr.isEmpty()) {
                Toast.makeText(this, "Ingrese un valor en Celsius", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Fórmula: (C * 9/5) + 32
            val celsius = celsiusStr.toDouble()
            val fahrenheit = (celsius * 9/5) + 32

            tvResultado.text = "${String.format("%.2f", fahrenheit)}°F"
        }
    }
}
