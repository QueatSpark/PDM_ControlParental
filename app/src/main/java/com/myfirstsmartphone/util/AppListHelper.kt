package com.myfirstsmartphone

import android.content.Context
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager

// Esta clase guarda el nombre y el paquete de cada app
data class AppInfo(
    val appName: String,
    val packageName: String
)

// Esta función obtiene la lista de apps instaladas (solo las del usuario)
fun getInstalledApps(context: Context): List<AppInfo> {
    val pm = context.packageManager
    val apps = mutableListOf<AppInfo>()

    val installedApps = if (android.os.Build.VERSION.SDK_INT >= 33) {
        pm.getInstalledApplications(PackageManager.ApplicationInfoFlags.of(0))
    } else {
        @Suppress("DEPRECATION")
        pm.getInstalledApplications(0)
    }

    for (app in installedApps) {
        // FLAG_SYSTEM oculta las apps del sistema, para que solo salgan las que descargó el usuario
        if (app.flags and ApplicationInfo.FLAG_SYSTEM == 0) {
            val name = pm.getApplicationLabel(app).toString()
            apps.add(AppInfo(name, app.packageName))
        }
    }

    // Las ordenamos alfabéticamente
    return apps.sortedBy { it.appName }
}