package com.driveradvisor.utils

import android.content.Context

data class TripData(
    val price: Double,
    val distanceKm: Double,
    val durationMin: Double,
    val travelToPickupKm: Double = 0.0,
    val travelToPickupMin: Double = 0.0,
    val travelFromDropoffKm: Double = 0.0,
    val travelFromDropoffMin: Double = 0.0,
    val baseFare: Double,
    val dynamicFare: Double,
    val serviceType: String
)

data class CostConfig(
    val fuelConsumptionLPer100Km: Double,
    val fuelPricePerL: Double,
    val costPerKm: Double,
    val tolls: Double,
    val maintenanceCost: Double,
    val uberCommissionPercent: Double
)

data class TripMetrics(
    val netEarnings: Double,
    val earningsPerHour: Double,
    val earningsPerKm: Double,
    val earningsPercent: Double
)

object TripCalculator {

    fun calculateMetrics(context: Context, trip: TripData): TripMetrics {
        val prefs = context.getSharedPreferences("driver_advisor_prefs", Context.MODE_PRIVATE)
        val costConfig = CostConfig(
            fuelConsumptionLPer100Km = prefs.getString("fuel_consumption", "10.0")?.toDoubleOrNull() ?: 10.0,
            fuelPricePerL = prefs.getString("fuel_price", "250.0")?.toDoubleOrNull() ?: 250.0,
            costPerKm = prefs.getString("cost_per_km", "10.0")?.toDoubleOrNull() ?: 10.0,
            tolls = prefs.getString("tolls", "0.0")?.toDoubleOrNull() ?: 0.0,
            maintenanceCost = prefs.getString("maintenance", "0.0")?.toDoubleOrNull() ?: 0.0,
            uberCommissionPercent = prefs.getString("uber_commission", "25.0")?.toDoubleOrNull() ?: 25.0
        )

        val totalFare = trip.price
        val totalDistance = trip.distanceKm + trip.travelToPickupKm + trip.travelFromDropoffKm
        val totalDurationHours = (trip.durationMin + trip.travelToPickupMin + trip.travelFromDropoffMin) / 60.0

        val fuelCost = (costConfig.fuelConsumptionLPer100Km / 100.0) * totalDistance * costConfig.fuelPricePerL
        val totalCosts = fuelCost + (costConfig.costPerKm * totalDistance) + costConfig.tolls + costConfig.maintenanceCost
        val commission = totalFare * (costConfig.uberCommissionPercent / 100.0)

        val netEarnings = totalFare - totalCosts - commission
        val earningsPerHour = if (totalDurationHours > 0) netEarnings / totalDurationHours else 0.0
        val earningsPerKm = if (totalDistance > 0) netEarnings / totalDistance else 0.0
        val earningsPercent = if (totalFare > 0) (netEarnings / totalFare) * 100 else 0.0

        return TripMetrics(
            netEarnings = netEarnings,
            earningsPerHour = earningsPerHour,
            earningsPerKm = earningsPerKm,
            earningsPercent = earningsPercent
        )
    }
}
