package com.example.pelhijos

import android.Manifest
import android.annotation.SuppressLint
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat

object Notificaciones {
    private const val CANAL_ID = "notificaciones_demo"

    fun crearCanal(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val canal = NotificationChannel(
                CANAL_ID,
                "Canal Default de mi Aplicacion",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Esta es una práctica"
            }
            context.getSystemService(NotificationManager::class.java)
                .createNotificationChannel(canal)
        }
    }

    fun permitidas(context: Context): Boolean {
        if (!NotificationManagerCompat.from(context).areNotificationsEnabled()) return false
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return ContextCompat.checkSelfPermission(
                context, Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        }
        return true
    }

    private fun plantilla(
        context: Context,
        icono: Int,
        titulo: String,
        mensaje: String
    ): NotificationCompat.Builder =
        NotificationCompat.Builder(context, CANAL_ID)
            .setSmallIcon(icono)
            .setContentTitle(titulo)
            .setContentText(mensaje)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)

    @SuppressLint("MissingPermission")
    private fun publicar(context: Context, id: Int, notification: Notification) {
        if (!permitidas(context)) return
        NotificationManagerCompat.from(context).notify(id, notification)
    }

    fun enviarBasica(context: Context) {
        val notificacion = plantilla(
            context,
            R.drawable.logo_pelhijos,
            "Pelhijos",
            "¡Gracias por descargar nuestra aplicación y ser parte de nuestra familia!"
        ).build()
        publicar(context, 101, notificacion)
    }

    fun enviarTextoLargo(context: Context) {
        val textoLargo =
            "¡Perfecto! ¡Ya estás enlistado para recibir información de esta pequeña bolita de pelos!"
        val notificacion = plantilla(context, R.drawable.logo_pelhijos, "Pelhijos", textoLargo)
            .setStyle(NotificationCompat.BigTextStyle().bigText(textoLargo))
            .build()
        publicar(context, 102, notificacion)
    }
}