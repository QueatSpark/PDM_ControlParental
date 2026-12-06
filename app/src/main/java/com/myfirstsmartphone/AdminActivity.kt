package com.myfirstsmartphone

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.myfirstsmartphone.adapter.AppAdapter
import kotlinx.coroutines.launch

class AdminActivity : AppCompatActivity() {

    private lateinit var whitelistManager: WhitelistManager
    private lateinit var adapter: AppAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin)

        whitelistManager = WhitelistManager(this)

        // Usamos lifecycleScope para leer DataStore sin bloquear la pantalla
        lifecycleScope.launch {
            val apps = getInstalledApps(this@AdminActivity)
            val currentWhitelist = whitelistManager.getWhitelist()

            adapter = AppAdapter(apps, currentWhitelist)

            val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewApps)
            recyclerView.layoutManager = LinearLayoutManager(this@AdminActivity)
            recyclerView.adapter = adapter

            findViewById<MaterialButton>(R.id.btnSaveWhitelist).setOnClickListener {
                lifecycleScope.launch {
                    whitelistManager.saveWhitelist(adapter.getSelectedPackages())
                    finish()
                }
            }
        }
    }
}