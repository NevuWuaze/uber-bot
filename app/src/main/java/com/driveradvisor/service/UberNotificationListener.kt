package com.driveradvisor.service

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log
import android.view.WindowManager
import com.driveradvisor.ui.OverlayView
import com.driveradvisor.utils.TripCalculator
import com.driveradvisor.utils.TripData
import com.driveradvisor.utils.CostConfig
import com.driveradvisor.service.NotificationParser

class UberNotificationListener : NotificationListenerService() {

    private var overlayView: OverlayView? = null

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        sbn?.let {
            val packageName = it.packageName
            if (packageName == "com.ubercab") {
                val notification = it.notification
                val extras = notification.extras
                val title = extras.getString("android.title")
                val text = extras.getCharSequence("android.text")?.toString()

                Log.d("UberNotificationListener", "Notification received: Title: \$title, Text: \$text")

                // Parse notification content to extract trip data (price, distance, time, etc.)
                val price = NotificationParser.extractPrice(text)
                val distanceKm = NotificationParser.extractDistance(text)
                val durationMin = NotificationParser.extractDuration(text)
                val serviceType = NotificationParser.extractServiceType(text)

                val tripData = TripData(
                    price = price,
                    distanceKm = distanceKm,
                    durationMin = durationMin,
                    baseFare = 5.0, // Could be extracted or configured
                    dynamicFare = 0.0, // Could be extracted or configured
                    serviceType = serviceType
                )
                val costConfig = CostConfig(
                    fuelConsumptionLPer100Km = 8.0,
                    fuelPricePerL = 1.2,
                    costPerKm = 0.1,
                    tolls = 0.0,
                    maintenanceCost = 0.05,
                    uberCommissionPercent = 25.0
                )

                val metrics = TripCalculator.calculateMetrics(tripData, costConfig)

                val recommendation = when {
                    metrics.netEarnings < 10 -> "RECHAZAR"
                    metrics.earningsPercent < 20 -> "NEUTRO"
                    else -> "ACEPTAR"
                }

                showOverlay(metrics, recommendation)
            }
        }
    }

    private fun showOverlay(metrics: com.driveradvisor.utils.TripMetrics, recommendation: String) {
        if (overlayView == null) {
            overlayView = OverlayView(applicationContext)
        }
        overlayView?.show(metrics, recommendation)
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification?) {
        // Optionally hide overlay when notification removed
        overlayView?.hide()
    }
}
