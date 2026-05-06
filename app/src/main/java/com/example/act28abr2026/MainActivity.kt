package com.example.act28abr2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

/**
 * Actividad Principal que funciona como menú de navegación.
 * Permite acceder a las 5 utilidades de la aplicación.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar botones y configurar listeners
        setupNavigation()
    }

    private fun setupNavigation() {
        val btnFactura: Button = findViewById(R.id.btnFactura)
        val btnTemperatura: Button = findViewById(R.id.btnTemperatura)
        val btnImc: Button = findViewById(R.id.btnImc)
        val btnMoneda: Button = findViewById(R.id.btnMoneda)
        val btnAhorcado: Button = findViewById(R.id.btnAhorcado)

        // Navegación a Factura
        btnFactura.setOnClickListener {
            startActivity(Intent(this, FacturaActivity::class.java))
        }

        // Navegación a Temperatura
        btnTemperatura.setOnClickListener {
            startActivity(Intent(this, TemperaturaActivity::class.java))
        }

        // Navegación a IMC
        btnImc.setOnClickListener {
            startActivity(Intent(this, ImcActivity::class.java))
        }

        // Navegación a Moneda
        btnMoneda.setOnClickListener {
            startActivity(Intent(this, MonedaActivity::class.java))
        }

        // Navegación a Ahorcado
        btnAhorcado.setOnClickListener {
            startActivity(Intent(this, AhorcadoActivity::class.java))
        }
    }
}