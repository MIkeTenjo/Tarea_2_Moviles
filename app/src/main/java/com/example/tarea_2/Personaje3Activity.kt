package com.example.tarea_2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.*

class Personaje3Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_personaje3)

        val nombre3 = findViewById<EditText>(R.id.nombre3)
        val btnAtras = findViewById<Button>(R.id.btnAtras3)
        val btnBorrar = findViewById<Button>(R.id.btnBorrar3)
        val btnSiguiente = findViewById<Button>(R.id.btnSiguiente3)

        val nombre1 = intent.getStringExtra("nombre1") ?: ""
        val nombre2 = intent.getStringExtra("nombre2") ?: ""

        btnBorrar.setOnClickListener {
            nombre3.text.clear()
        }

        btnAtras.setOnClickListener {
            finish()
        }

        btnSiguiente.setOnClickListener {
            val intent = Intent(this, ConfirmacionActivity::class.java)
            intent.putExtra("nombre1", nombre1)
            intent.putExtra("nombre2", nombre2)
            intent.putExtra("nombre3", nombre3.text.toString())
            startActivity(intent)
        }
    }
}
