package com.example.tarea_2

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ConfirmacionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmacion)

        val txtNombre1 = findViewById<TextView>(R.id.txtNombre1)
        val txtNombre2 = findViewById<TextView>(R.id.txtNombre2)
        val txtNombre3 = findViewById<TextView>(R.id.txtNombre3)
        val btnAceptar = findViewById<Button>(R.id.btnAceptar)
        val btnCancelar = findViewById<Button>(R.id.btnCancelar)

        val nombre1 = intent.getStringExtra("nombre1") ?: ""
        val nombre2 = intent.getStringExtra("nombre2") ?: ""
        val nombre3 = intent.getStringExtra("nombre3") ?: ""

        txtNombre1.text = getString(R.string.formato_personaje, 1, nombre1)
        txtNombre2.text = getString(R.string.formato_personaje, 2, nombre2)
        txtNombre3.text = getString(R.string.formato_personaje, 3, nombre3)

        btnAceptar.setOnClickListener {
            Toast.makeText(this, getString(R.string.nombres_confirmados), Toast.LENGTH_SHORT).show()
        }

        btnCancelar.setOnClickListener {
            Toast.makeText(this, getString(R.string.operacion_cancelada), Toast.LENGTH_SHORT).show()
            finishAffinity()
        }
    }
}

