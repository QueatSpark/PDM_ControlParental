package com.myfirstsmartphone

import android.accessibilityservice.AccessibilityService
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.view.accessibility.AccessibilityEvent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.jvm.java

class AppControlService : AccessibilityService() {

    private lateinit var whitelistManager: WhitelistManager
    private lateinit var db: BlockDatabase

    override fun onServiceConnected() {
        super.onServiceConnected()
        whitelistManager = WhitelistManager(this)
        db = BlockDatabase.getDatabase(this)

        // Iniciar el servicio en primer plano (Notificación persistente)
        startForegroundService(Intent(this, ForegroundService::class.java))
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            val packageName = event.packageName?.toString() ?: return

            // Ignorar el sistema y nuestra propia app
            if (packageName == "com.android.systemui" || packageName == applicationContext.packageName) return

            // Consultar DataStore en un hilo secundario (Corrutina)
            CoroutineScope(Dispatchers.IO).launch {
                if (!whitelistManager.isAllowed(packageName)) {
                    // Registrar en Room el intento de bloqueo
                    db.blockLogDao().insert(BlockLog(appName = packageName))

                    // Lanzar pantalla de bloqueo
                    val intent = Intent(this@AppControlService, LockActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        putExtra("blocked_package", packageName)
                    }
                    startActivity(intent)
                }
            }
        }
    }

    override fun onInterrupt() {}
}

// Servicio en Primer Plano para la notificación persistente
class ForegroundService : Service() {
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val channelId = "parental_channel"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, "Control Parental", NotificationManager.IMPORTANCE_LOW)
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }

        val notification = Notification.Builder(this, channelId)
            .setContentTitle("Control Parental Activo")
            .setContentText("Protegiendo el dispositivo...")
            .setSmallIcon(android.R.drawable.ic_lock_lock)
            .build()

        startForeground(1, notification)
        return START_STICKY
    }
    override fun onBind(intent: Intent?): IBinder? = null
}