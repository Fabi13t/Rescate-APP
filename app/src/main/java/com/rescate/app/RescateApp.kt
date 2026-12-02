package com.rescate.app
// Clase Application: se ejecuta al abrir la app (crea los canales de notificación)
import android.app.Application
import com.rescate.app.util.NotificationHelper
import org.osmdroid.config.Configuration

class RescateApp : Application() {
    override fun onCreate() {  // Al abrir: arma la pantalla y la navegación
        super.onCreate()
         
        Configuration.getInstance().apply {
            userAgentValue = packageName
            osmdroidBasePath = cacheDir
            osmdroidTileCache = cacheDir.resolve("tiles")
        }
        NotificationHelper.createChannels(this)
    }
}
