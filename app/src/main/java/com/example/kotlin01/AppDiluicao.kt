package com.example.kotlin01

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AppDiluicao : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_app_diluicao)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtC1 = findViewById<EditText>(R.id.edtC1)
        val edtV1 = findViewById<EditText>(R.id.edtV1)
        val edtC2 = findViewById<EditText>(R.id.edtC2)
        val edtV2 = findViewById<EditText>(R.id.edtV2)
        val tvResultado = findViewById<TextView>(R.id.tvResultadoDil)
        val btnCalcular = findViewById<Button>(R.id.btnCalcularDil)

        btnCalcular.setOnClickListener {
            try {
                val c1 = edtC1.text.toString().toDoubleOrNull()
                val v1 = edtV1.text.toString().toDoubleOrNull()
                val c2 = edtC2.text.toString().toDoubleOrNull()
                val v2 = edtV2.text.toString().toDoubleOrNull()

                var resultadoText = ""

                when {
                    c1 == null && v1 != null && c2 != null && v2 != null -> {
                        val calcC1 = (c2 * v2) / v1
                        resultadoText = "C1 = $calcC1"
                    }
                    v1 == null && c1 != null && c2 != null && v2 != null -> {
                        val calcV1 = (c2 * v2) / c1
                        resultadoText = "V1 = $calcV1"
                    }
                    c2 == null && c1 != null && v1 != null && v2 != null -> {
                        val calcC2 = (c1 * v1) / v2
                        resultadoText = "C2 = $calcC2"
                    }
                    v2 == null && c1 != null && v1 != null && c2 != null -> {
                        val calcV2 = (c1 * v1) / c2
                        resultadoText = "V2 = $calcV2"
                    }
                    else -> {
                        Toast.makeText(this, "Deixe exatamente um campo vazio para calcular", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }
                }

                tvResultado.text = resultadoText

            } catch (e: Exception) {
                Toast.makeText(this, "Digite valores válidos", Toast.LENGTH_SHORT).show()
            }
        }

    }
}