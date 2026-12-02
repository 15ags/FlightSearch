package com.example.flightsearch.data

import kotlinx.coroutines.flow.Flow

interface FlightsRepository {
    fun getAllAirportsStream(): Flow<List<Airport>>

    fun getAirportStream(iata: String): Flow<Airport?>

    fun getAirportSearchStream(input: String): Flow<List<Airport>?>

    suspend fun insertAirport(airport: Airport)

    suspend fun updateAirport(airport: Airport)

    suspend fun deleteAirport(airport: Airport)

    fun getFavoriteAirportsStream(): Flow<List<Flight>>

    suspend fun insertFavoriteFlight(flight: Flight)

    suspend fun updateFavoriteFlight(flight: Flight)

    suspend fun deleteFavoriteFlight(flight: Flight)
}