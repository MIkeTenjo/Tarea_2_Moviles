package com.example.tarea_2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.*

class Personaje2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_personaje2)

        val nombre2 = findViewById<EditText>(R.id.nombre2)
        val btnAtras = findViewById<Button>(R.id.btnAtras2)
        val btnBorrar = findViewById<Button>(R.id.btnBorrar2)
        val btnSiguiente = findViewById<Button>(R.id.btnSiguiente2)

        val nombre1 = intent.getStringExtra("nombre1") ?: ""

        btnBorrar.setOnClickListener {
            nombre2.text.clear()
        }

        btnAtras.setOnClickListener {
            finish() // regresa al personaje 1
        }

        btnSiguiente.setOnClickListener {
            val intent = Intent(this, Personaje3Activity::class.java)
            intent.putExtra("nombre1", nombre1)
            intent.putExtra("nombre2", nombre2.text.toString())
            startActivity(intent)
        }
    }
}
