package com.example.flightsearch.data

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase

@Database(entities = [Favorite::class, Airport::class], version = 1, exportSchema = false)
abstract class FlightSearchDatabase: RoomDatabase() {
    
    abstract fun favoriteDao(): FavoriteDao
    abstract fun airportDao(): AirportDao

    companion object {
        @Volatile
        private var Instance: FlightSearchDatabase? = null

        fun getDatabase(context: Context): FlightSearchDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, FlightSearchDatabase::class.java, "flight_search")
                    .createFromAsset("database/flight_search.db")
                    .build()
                    .also { Instance = it }
            }
        }
    }
}