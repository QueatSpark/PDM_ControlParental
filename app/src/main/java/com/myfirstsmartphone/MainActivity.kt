package com.myfirstsmartphone

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.text.TextUtils
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnIrAdmin = findViewById<MaterialButton>(R.id.btnIrAdmin)
        val btnActivarServicio = findViewById<MaterialButton>(R.id.btnActivarServicio)
        val btnModoNino = findViewById<MaterialButton>(R.id.btnModoNino)

        btnIrAdmin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        btnModoNino.setOnClickListener {
            startActivity(Intent(this, ChildActivity::class.java))
        }

        btnActivarServicio.setOnClickListener {
            if (isAccessibilityServiceEnabled()) {
                Toast.makeText(this, "El servicio ya está activo", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                startActivity(intent)
                Toast.makeText(this, "Busca 'My First Smartphone' y actívalo", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun isAccessibilityServiceEnabled(): Boolean {
        val service = "${packageName}/${AppControlService::class.java.canonicalName}"
        val enabledServices = Settings.Secure.getString(contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES)
            ?: return false

        val splitter = TextUtils.SimpleStringSplitter(':')
        splitter.setString(enabledServices)

        while (splitter.hasNext()) {
            if (splitter.next().equals(service, ignoreCase = true)) {
                return true
            }
        }
        return false
    }
}