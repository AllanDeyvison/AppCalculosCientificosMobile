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

class AppFahrenheit : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_app_fahrenheit)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val graufahrenheit = findViewById<EditText>(R.id.edtvFahrenheit)
        val btnResult = findViewById<Button>(R.id.btnResult2)
        val result = findViewById<TextView>(R.id.textresult2)

        btnResult.setOnClickListener {
            try {
                val fahrenheit = graufahrenheit.text.toString().toDouble()
                val celsius = (fahrenheit - 32) * 5/9
                result.text = "$fahrenheit °F equivale a ${celsius.toString()} °C"
            }catch (e: Exception){
                Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
            }
        }
    }
}