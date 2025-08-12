package com.driveradvisor.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "trips")
data class TripEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val timestamp: Long,
    val price: Double,
    val distanceKm: Double,
    val durationMin: Double,
    val netEarnings: Double,
    val earningsPerHour: Double,
    val earningsPerKm: Double,
    val earningsPercent: Double,
    val recommendation: String
)
