package com.driveradvisor.ui

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.appcompat.app.AlertDialog

object PermissionHelper {

    fun checkAndRequestOverlayPermission(activity: Activity, requestCode: Int): Boolean {
        if (!Settings.canDrawOverlays(activity)) {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + activity.packageName)
            )
            activity.startActivityForResult(intent, requestCode)
            return false
        }
        return true
    }

    fun showOverlayPermissionExplanation(context: Context) {
        AlertDialog.Builder(context)
            .setTitle("Permiso de superposición")
            .setMessage("La app necesita permiso para mostrar la ventana flotante sobre otras aplicaciones.")
            .setPositiveButton("Aceptar") { dialog, _ -> dialog.dismiss() }
            .show()
    }
}
