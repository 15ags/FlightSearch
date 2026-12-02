package com.example.flightsearch.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AirportDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(airport: Airport)

    @Update
    suspend fun update(airport: Airport)

    @Delete
    suspend fun delete(airport: Airport)

    @Query("SELECT * FROM airport WHERE LOWER(iata_code) = LOWER(:input) OR LOWER(name) = LOWER(:input)")
    fun searchAirport(input: String): Flow<List<Airport>?>

    @Query("SELECT * FROM airport WHERE iata_code = :iata")
    fun getAirport(iata: String): Flow<Airport?>

    @Query("SELECT * FROM airport ORDER BY passengers DESC")
    fun getAllAirports(): Flow<List<Airport>>
}