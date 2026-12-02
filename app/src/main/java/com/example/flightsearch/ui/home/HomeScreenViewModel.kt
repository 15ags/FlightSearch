package com.example.flightsearch.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flightsearch.data.Flight
import com.example.flightsearch.data.FlightsRepository
import com.example.flightsearch.data.UserPreferencesRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeScreenViewModel(
    private val flightsRepository: FlightsRepository,
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {
    val homeUiState: StateFlow<HomeUiState> =
        flightsRepository.getFavoriteAirportsStream()
            .combine(userPreferencesRepository.searchString) { favorites, searchString ->
                HomeUiState(favoritesList = favorites, searchString = searchString)
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = HomeUiState()
            )

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }

    suspend fun removeFlightFromFavorites(flight: Flight) {
        flightsRepository.deleteFavoriteFlight(flight)
    }

    fun setSearchString(searchString: String) {
        viewModelScope.launch {
            userPreferencesRepository.saveSearchString(searchString)
        }
    }
}

data class HomeUiState(
    val favoritesList: List<Flight> = listOf(),
    val searchString: String = ""
)