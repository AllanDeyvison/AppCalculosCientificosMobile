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

class AppEnergia : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_app_energia)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val velocidade = findViewById<EditText>(R.id.edtvVelocidade5)
        val massa = findViewById<EditText>(R.id.edtvmassa5)
        val result = findViewById<TextView>(R.id.textResultE5)
        val btnResult = findViewById<Button>(R.id.btnResultE5)

        btnResult.setOnClickListener {
            try {
                val velocidadeD = velocidade.text.toString().toDouble()
                val massaD = massa.text.toString().toDouble()
                val energia = (massaD * (velocidadeD * velocidadeD))/ 2
                result.text = "A energia cinética é: ${energia.toString()} J"
            }catch (e: Exception){
                Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
}