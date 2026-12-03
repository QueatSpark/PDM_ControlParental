import android.content.Context
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager

data class AppInfo(
    val appName: String,
    val packageName: String
)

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
        // Opcional: filtrar apps del sistema, solo mostrar apps instaladas por el usuario
        if (app.flags and ApplicationInfo.FLAG_SYSTEM == 0) {
            val name = pm.getApplicationLabel(app).toString()
            apps.add(AppInfo(name, app.packageName))
        }
    }
    return apps.sortedBy { it.appName }
}