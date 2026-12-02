package com.example.flightsearch.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

private const val SEARCH_STRING_PREFERENCES_NAME = "search_string"

private val Context.datastore: DataStore<Preferences> by preferencesDataStore(name = SEARCH_STRING_PREFERENCES_NAME)
interface AppContainer {
    val offlineAirportsRepository: OfflineAirportsRepository
    val userPreferencesRepository: UserPreferencesRepository
}

class AppDataContainer(private val context: Context): AppContainer {
    override val offlineAirportsRepository: OfflineAirportsRepository by lazy {
        OfflineAirportsRepository(
            FlightSearchDatabase.getDatabase(context).airportDao(),
            FlightSearchDatabase.getDatabase(context).favoriteDao())
    }
    override val userPreferencesRepository: UserPreferencesRepository by lazy {
        UserPreferencesRepository(context.datastore)
    }
}