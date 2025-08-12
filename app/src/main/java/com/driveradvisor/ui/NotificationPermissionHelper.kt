package com.driveradvisor.ui

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.provider.Settings
import androidx.appcompat.app.AlertDialog

object NotificationPermissionHelper {

    fun checkAndRequestNotificationPermission(activity: Activity, requestCode: Int): Boolean {
        if (!Settings.canDrawOverlays(activity)) {
            val intent = Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)
            activity.startActivityForResult(intent, requestCode)
            return false
        }
        return true
    }

    fun showNotificationPermissionExplanation(context: Context) {
        AlertDialog.Builder(context)
            .setTitle("Permiso de notificaciones")
            .setMessage("La app necesita permiso para leer las notificaciones de Uber y detectar viajes entrantes.")
            .setPositiveButton("Aceptar") { dialog, _ -> dialog.dismiss() }
            .show()
    }
}
