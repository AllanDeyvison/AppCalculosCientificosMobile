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

class Appparalelepipedo : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_appparalelepipedo)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val comprimento = findViewById<EditText>(R.id.edtvComprimento)
        val largura = findViewById<EditText>(R.id.edtvLargura)
        val altura = findViewById<EditText>(R.id.edtvAltura)
        val result = findViewById<TextView>(R.id.textresultP6)
        val btnResult = findViewById<Button>(R.id.btnResultF6)

        btnResult.setOnClickListener {
            try {
                val comprimentoD = comprimento.text.toString().toDouble()
                val alturaD = altura.text.toString().toDouble()
                val larguraD = largura.text.toString().toDouble()
                val are = 2 * (comprimentoD*larguraD + comprimentoD*alturaD + larguraD*alturaD)
                val volume = comprimentoD * larguraD * alturaD
                result.text = "Volume do paralelepípedo: ${volume.toString()} \n " +
                        "Área total do paralelepípedo: ${are.toString()}"
            }catch (e: Exception){
                Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
            }
        }
    }

}