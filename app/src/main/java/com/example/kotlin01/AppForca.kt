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

class AppForca : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_app_forca)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val aceleracao = findViewById<EditText>(R.id.edtvaceleracao)
        val massa = findViewById<EditText>(R.id.edtvMassa)
        val result = findViewById<TextView>(R.id.textresultF4)
        val btnResult = findViewById<Button>(R.id.btnResultF4)

        btnResult.setOnClickListener {
            try {
                val aceleracaoD = aceleracao.text.toString().toDouble()
                val massaD = massa.text.toString().toDouble()
                val forca = massaD * aceleracaoD
                result.text = "A força resultante é: ${forca.toString()}"
            }catch (e: Exception){
                Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
            }
        }
    }
}