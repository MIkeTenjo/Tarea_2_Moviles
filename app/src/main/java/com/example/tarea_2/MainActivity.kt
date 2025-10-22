package com.example.tarea_2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nombre1 = findViewById<EditText>(R.id.nombre1)
        val btnBorrar = findViewById<Button>(R.id.btnBorrar1)
        val btnSiguiente = findViewById<Button>(R.id.btnSiguiente1)

        btnBorrar.setOnClickListener {
            nombre1.text.clear()
        }

        btnSiguiente.setOnClickListener {
            val intent = Intent(this, Personaje2Activity::class.java)
            intent.putExtra("nombre1", nombre1.text.toString())
            startActivity(intent)
        }
    }
}