package com.example.act28abr2026

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ImcActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_imc)

        val etPeso: EditText = findViewById(R.id.etPeso)
        val etAltura: EditText = findViewById(R.id.etAltura)
        val btnCalcular: Button = findViewById(R.id.btnCalcularImc)
        val tvValor: TextView = findViewById(R.id.tvImcValor)
        val tvCategoria: TextView = findViewById(R.id.tvImcCategoria)

        btnCalcular.setOnClickListener {
            val pesoStr = etPeso.text.toString()
            val alturaStr = etAltura.text.toString()

            if (pesoStr.isEmpty() || alturaStr.isEmpty()) {
                Toast.makeText(this, "Ingrese peso y altura", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val peso = pesoStr.toDouble()
            val altura = alturaStr.toDouble()

            if (altura <= 0) {
                Toast.makeText(this, "La altura debe ser mayor a 0", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Fórmula: IMC = peso / (altura * altura)
            val imc = peso / (altura * altura)
            tvValor.text = String.format("%.2f", imc)

            // Categorías
            val categoria = when {
                imc < 18.5 -> "Bajo peso"
                imc < 25.0 -> "Normal"
                imc < 30.0 -> "Sobrepeso"
                else -> "Obesidad"
            }
            tvCategoria.text = categoria
        }
    }
}
