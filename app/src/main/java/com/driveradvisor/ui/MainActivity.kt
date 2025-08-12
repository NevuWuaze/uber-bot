package com.driveradvisor.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.driveradvisor.R
import com.driveradvisor.ui.PermissionHelper

class MainActivity : AppCompatActivity() {

    private lateinit var btnTripHistory: Button
    private lateinit var btnSettings: Button

    private val OVERLAY_PERMISSION_REQUEST_CODE = 1001
    private val NOTIFICATION_PERMISSION_REQUEST_CODE = 1002

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnTripHistory = findViewById(R.id.btn_trip_history)
        btnSettings = findViewById(R.id.btn_settings)

        btnTripHistory.setOnClickListener {
            val intent = Intent(this, TripHistoryActivity::class.java)
            startActivity(intent)
        }

        btnSettings.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }

        checkOverlayPermission()
        checkNotificationPermission()
    }

    private fun checkOverlayPermission() {
        val hasPermission = PermissionHelper.checkAndRequestOverlayPermission(this, OVERLAY_PERMISSION_REQUEST_CODE)
        if (!hasPermission) {
            PermissionHelper.showOverlayPermissionExplanation(this)
        }
    }

    private fun checkNotificationPermission() {
        val hasPermission = NotificationPermissionHelper.checkAndRequestNotificationPermission(this, NOTIFICATION_PERMISSION_REQUEST_CODE)
        if (!hasPermission) {
            NotificationPermissionHelper.showNotificationPermissionExplanation(this)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        when (requestCode) {
            OVERLAY_PERMISSION_REQUEST_CODE -> {
                if (!android.provider.Settings.canDrawOverlays(this)) {
                    PermissionHelper.showOverlayPermissionExplanation(this)
                }
            }
            NOTIFICATION_PERMISSION_REQUEST_CODE -> {
                // No direct way to check notification listener permission result, user must verify manually
            }
        }
    }
}
