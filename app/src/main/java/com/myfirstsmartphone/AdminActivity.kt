package com.myfirstsmartphone

import WhitelistManager
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.myfirstsmartphone.adapter.AppAdapter
import getInstalledApps

class AdminActivity : AppCompatActivity() {

    private lateinit var whitelistManager: WhitelistManager
    private lateinit var adapter: AppAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin)

        whitelistManager = WhitelistManager(this)
        val currentWhitelist = whitelistManager.getWhitelist()

        // Obtenemos la lista de apps
        val apps = getInstalledApps(this)

        // Inicializamos el adaptador
        adapter = AppAdapter(apps, currentWhitelist)

        // Configuramos el RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewApps)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Configuramos el botón de guardar
        findViewById<Button>(R.id.btnSaveWhitelist).setOnClickListener {
            val selected = adapter.getSelectedPackages()
            whitelistManager.saveWhitelist(selected)
            finish() // Cierra la pantalla al guardar
        }
    }
}