package com.myfirstsmartphone

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Buscamos el botón que creamos en el layout (por su ID)
        val boton = findViewById<Button>(R.id.btnIrAdmin)

        // 2. Le decimos qué hacer cuando el usuario lo presione
        boton.setOnClickListener {
            // Creamos la "intención" de ir de esta pantalla a AdminActivity
            val intent = Intent(this, AdminActivity::class.java)
            startActivity(intent)
        }
    }
}