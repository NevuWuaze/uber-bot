package com.driveradvisor.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.driveradvisor.data.entities.TripEntity

@Dao
interface TripDao {

    @Insert
    suspend fun insertTrip(trip: TripEntity)

    @Query("SELECT * FROM trips ORDER BY timestamp DESC")
    suspend fun getAllTrips(): List<TripEntity>

    @Query("DELETE FROM trips")
    suspend fun deleteAllTrips()
}
