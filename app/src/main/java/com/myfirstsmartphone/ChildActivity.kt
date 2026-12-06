package com.myfirstsmartphone

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.myfirstsmartphone.adapter.ChildAppAdapter
import kotlinx.coroutines.launch

class ChildActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ChildAppAdapter
    private val whitelistManager = WhitelistManager(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_child)

        recyclerView = findViewById(R.id.recyclerViewChild)
        recyclerView.layoutManager = LinearLayoutManager(this)

        loadWhitelistApps()
    }

    private fun loadWhitelistApps() {
        lifecycleScope.launch {
            val whitelist = whitelistManager.getWhitelist()
            val allApps = getInstalledApps(this@ChildActivity)
            val allowedApps = allApps.filter { whitelist.contains(it.packageName) }

            if (allowedApps.isEmpty()) {
                Toast.makeText(this@ChildActivity, "No hay aplicaciones permitidas todavía", Toast.LENGTH_LONG).show()
            }

            adapter = ChildAppAdapter(allowedApps) { app ->
                launchApp(app.packageName)
            }
            recyclerView.adapter = adapter
        }
    }

    private fun launchApp(packageName: String) {
        try {
            val intent = packageManager.getLaunchIntentForPackage(packageName)
            if (intent != null) {
                startActivity(intent)
            } else {
                Toast.makeText(this, "No se puede abrir esta aplicación", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Error al abrir la aplicación", Toast.LENGTH_SHORT).show()
        }
    }
}