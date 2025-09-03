package com.example.kotlin01

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.sqrt

class AppTorricelli : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_app_torricelli)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val velocidade = findViewById<EditText>(R.id.edtvVelocidade7)
        val aceleracao = findViewById<EditText>(R.id.edtvAceleracao7)
        val deslocamento = findViewById<EditText>(R.id.edtvDeslocamento7)
        val result = findViewById<TextView>(R.id.textResultT7)
        val btnResult = findViewById<Button>(R.id.btnResult7)

        btnResult.setOnClickListener {
            try {
                val velocidadeD = velocidade.text.toString().toDouble()
                val deslocamentoD = deslocamento.text.toString().toDouble()
                val aceleracaoD = aceleracao.text.toString().toDouble()

                val vQuadrado = (velocidadeD*velocidadeD) + 2 * aceleracaoD * deslocamentoD

                if (vQuadrado < 0){
                    println("Não existe solução real (velocidade final seria imaginária).")
                }
                else{
                    val v = sqrt(vQuadrado)
                    result.text = "\nVelocidade final v = ${v.toString()} m/s"
                }

            }catch (e: Exception){
                Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
            }
        }

    }
}