package com.example.flightsearch.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class OfflineAirportsRepository(
    private val airportDao: AirportDao,
    private val favoriteDao: FavoriteDao
    ): FlightsRepository {
    override fun getAllAirportsStream(): Flow<List<Airport>> = airportDao.getAllAirports()

    override fun getAirportStream(iata: String): Flow<Airport?> = airportDao.getAirport(iata)

    override fun getAirportSearchStream(input: String): Flow<List<Airport>?> = airportDao.searchAirport(input)

    override suspend fun insertAirport(airport: Airport) = airportDao.insert(airport)

    override suspend fun updateAirport(airport: Airport) = airportDao.update(airport)

    override suspend fun deleteAirport(airport: Airport) = airportDao.delete(airport)

    override fun getFavoriteAirportsStream(): Flow<List<Flight>> =
        favoriteDao.getFavorites().map { favorites ->
            favorites?.map { it.flight } ?: emptyList()
        }

    override suspend fun insertFavoriteFlight(flight: Flight) = favoriteDao.insert(Favorite(departureCode = flight.departureCode, destinationCode = flight.destinationCode))

    override suspend fun updateFavoriteFlight(flight: Flight) = favoriteDao.update(Favorite(departureCode = flight.departureCode, destinationCode = flight.destinationCode))

    override suspend fun deleteFavoriteFlight(flight: Flight) = favoriteDao.delete(Favorite(departureCode = flight.departureCode, destinationCode = flight.destinationCode))
}