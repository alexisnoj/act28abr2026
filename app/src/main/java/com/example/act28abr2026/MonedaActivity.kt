package com.example.act28abr2026

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MonedaActivity : AppCompatActivity() {

    private val TASA_CAMBIO = 7.80 // 1 USD = 7.80 GTQ

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_moneda)

        val etQuetzales: EditText = findViewById(R.id.etQuetzales)
        val btnConvertir: Button = findViewById(R.id.btnConvertirMoneda)
        val tvResultado: TextView = findViewById(R.id.tvResultadoMoneda)

        btnConvertir.setOnClickListener {
            val quetzalesStr = etQuetzales.text.toString()

            if (quetzalesStr.isEmpty()) {
                Toast.makeText(this, "Ingrese la cantidad en Quetzales", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val quetzales = quetzalesStr.toDouble()
            val dolares = quetzales / TASA_CAMBIO

            tvResultado.text = "$${String.format("%.2f", dolares)}"
        }
    }
}
