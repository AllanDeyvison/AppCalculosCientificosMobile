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

class AppCelsius : AppCompatActivity() {
    @SuppressLint("WrongViewCast", "MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_app_celsius)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val grauCelsius = findViewById<EditText>(R.id.edtvCelsius)
        val btnResult = findViewById<Button>(R.id.btnResult)
        val result = findViewById<TextView>(R.id.textresult)

        btnResult.setOnClickListener {
            try {
                val celsius = grauCelsius.text.toString().toDouble()
                val fahrenheit = (celsius * 9/5) + 32
                result.text = "$celsius °C equivale a  ${fahrenheit.toString()}"
            }catch (e: Exception){
                Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
            }
        }


    }
}