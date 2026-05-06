package com.example.act28abr2026

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * Actividad para el cálculo de factura de hasta 5 productos.
 */
class FacturaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_factura)

        val btnCalcular: Button = findViewById(R.id.btnCalcularFactura)
        val layoutResultados: LinearLayout = findViewById(R.id.layoutResultados)

        val tvSubtotal: TextView = findViewById(R.id.tvSubtotal)
        val tvDescuento: TextView = findViewById(R.id.tvDescuento)
        val tvIva: TextView = findViewById(R.id.tvIva)
        val tvTotal: TextView = findViewById(R.id.tvTotal)

        // Arrays para facilitar el acceso a los EditText
        val cants = arrayOf(
            findViewById<EditText>(R.id.etCant1),
            findViewById<EditText>(R.id.etCant2),
            findViewById<EditText>(R.id.etCant3),
            findViewById<EditText>(R.id.etCant4),
            findViewById<EditText>(R.id.etCant5)
        )
        val precs = arrayOf(
            findViewById<EditText>(R.id.etPrec1),
            findViewById<EditText>(R.id.etPrec2),
            findViewById<EditText>(R.id.etPrec3),
            findViewById<EditText>(R.id.etPrec4),
            findViewById<EditText>(R.id.etPrec5)
        )

        btnCalcular.setOnClickListener {
            var subtotal = 0.0
            var algunProducto = false

            for (i in 0 until 5) {
                val cantStr = cants[i].text.toString()
                val precStr = precs[i].text.toString()

                if (cantStr.isNotEmpty() && precStr.isNotEmpty()) {
                    val cant = cantStr.toDouble()
                    val prec = precStr.toDouble()
                    subtotal += cant * prec
                    algunProducto = true
                }
            }

            if (!algunProducto) {
                Toast.makeText(this, "Ingrese al menos un producto con cantidad y precio", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Aplicar lógica: Descuento del 10% si el subtotal supera los Q500
            val descuento = if (subtotal > 500) subtotal * 0.10 else 0.0
            val subtotalConDescuento = subtotal - descuento
            
            // IVA del 12% sobre el subtotal con descuento
            val iva = subtotalConDescuento * 0.12
            val totalFinal = subtotalConDescuento + iva

            // Mostrar resultados
            tvSubtotal.text = "Subtotal: Q${String.format("%.2f", subtotal)}"
            tvDescuento.text = "Descuento (10%): Q${String.format("%.2f", descuento)}"
            tvIva.text = "IVA (12%): Q${String.format("%.2f", iva)}"
            tvTotal.text = "Total Final: Q${String.format("%.2f", totalFinal)}"

            layoutResultados.visibility = View.VISIBLE
        }
    }
}
