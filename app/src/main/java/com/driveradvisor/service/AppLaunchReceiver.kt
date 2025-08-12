package com.driveradvisor.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.util.Log

class AppLaunchReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_PACKAGE_FIRST_LAUNCH || intent.action == Intent.ACTION_PACKAGE_REPLACED) {
            val packageName = intent.data?.encodedSchemeSpecificPart
            if (packageName == "com.ubercab") {
                Log.d("AppLaunchReceiver", "Uber app launched")
                // TODO: Trigger overlay or notification listener activation if needed
            }
        }
    }
}
