package com.example.kotlin01

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class TelaMenu : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tela_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnEx1 = findViewById<Button>(R.id.btnCelsius)
        val btnEx2 = findViewById<Button>(R.id.btnEnergia)
        val btnEx3 = findViewById<Button>(R.id.btnFahrenheit)
        val btnEx4 = findViewById<Button>(R.id.btnTorricelli)
        val btnEx5 = findViewById<Button>(R.id.btnDiluicao)
        val btnEx6 = findViewById<Button>(R.id.btnparalelepipedo)
        val btnEx7 = findViewById<Button>(R.id.btnVelocidade)
        val btnEx8 = findViewById<Button>(R.id.btnForca)

        btnEx1.setOnClickListener {
            val in1 = Intent(this, AppCelsius::class.java)
            startActivity(in1)
        }
        btnEx2.setOnClickListener {
            val in1 = Intent(this, AppEnergia::class.java)
            startActivity(in1)
        }
        btnEx3.setOnClickListener {
            val in1 = Intent(this, AppFahrenheit::class.java)
            startActivity(in1)
        }
        btnEx4.setOnClickListener {
            val in1 = Intent(this, AppTorricelli::class.java)
            startActivity(in1)
        }
        btnEx5.setOnClickListener {
            val in1 = Intent(this, AppDiluicao::class.java)
            startActivity(in1)
        }
        btnEx6.setOnClickListener {
            val in1 = Intent(this, Appparalelepipedo::class.java)
            startActivity(in1)
        }
        btnEx7.setOnClickListener {
            val in1 = Intent(this, AppVelocidade::class.java)
            startActivity(in1)
        }
        btnEx8.setOnClickListener {
            val in1 = Intent(this, AppForca::class.java)
            startActivity(in1)
        }
    }
}