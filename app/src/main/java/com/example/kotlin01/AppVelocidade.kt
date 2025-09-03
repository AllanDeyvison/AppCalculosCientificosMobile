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

class AppVelocidade : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_app_velocidade)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val distancia = findViewById<EditText>(R.id.edtvDistancia)
        val tempo = findViewById<EditText>(R.id.edtvTempo)
        val result = findViewById<TextView>(R.id.textresultV3)
        val btnResult = findViewById<Button>(R.id.btnResultV3)

        btnResult.setOnClickListener {
            try {
                val distanciaD = distancia.text.toString().toDouble()
                val tempoD = tempo.text.toString().toDouble()
                val velocidade = distanciaD / tempoD
                result.text = "A velocidade é: ${velocidade.toString()} m/s"
            }catch (e: Exception){
                Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
            }
        }

    }
}