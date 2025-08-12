package com.driveradvisor.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.driveradvisor.data.entities.TripEntity

@Database(entities = [TripEntity::class], version = 1)
abstract class TripHistoryDatabase : RoomDatabase() {
    abstract fun tripDao(): TripDao

    companion object {
        @Volatile
        private var INSTANCE: TripHistoryDatabase? = null

        fun getDatabase(context: Context): TripHistoryDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TripHistoryDatabase::class.java,
                    "trip_history_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
