package com.example.flightsearch.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.room3.util.TableInfo
import com.example.flightsearch.R
import com.example.flightsearch.data.Favorite
import com.example.flightsearch.data.Flight
import com.example.flightsearch.ui.icons.flightIcon
import com.example.flightsearch.ui.icons.flight_takeoff
import com.example.flightsearch.ui.icons.line_end_arrow_notch
import com.example.flightsearch.ui.icons.line_start
import com.example.flightsearch.ui.navigation.NavigationDestination
import com.example.flightsearch.ui.theme.FlightSearchTheme

object HomeDestination: NavigationDestination{
    override val route: String = "home"

    override val titleRes: Int = R.string.app_name
}

@Composable
fun HomeScreen() {

}


@Composable
private fun HomeBody(
    flightList: List<Flight>,
    onRemoveFlight: (Flight) -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp),
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        if (flightList.isEmpty()) {
            Text(
                text = "No Flights Found",
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(contentPadding)
            )
        } else {
            FavoriteFlightList(
                flightList = flightList,
                onRemoveFlight = onRemoveFlight,
                contentPadding = contentPadding,
                modifier = Modifier.padding(horizontal = dimensionResource(R.dimen.padding_small))
            )
        }
    }
}


@Composable
private fun FavoriteFlightList(
    flightList: List<Flight>,
    onRemoveFlight: (Flight) -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
    ) {
    LazyColumn(
        modifier = modifier,
        contentPadding = contentPadding
    ) {
        items(items = flightList) { flight ->
            FavoriteFlightListItem(
                flight = flight,
                onRemove = onRemoveFlight,
                modifier = Modifier.padding(8.dp)
                )
        }
    }
}

@Composable
private fun FavoriteFlightListItem(
    flight: Flight, onRemove: (Flight) -> Unit, modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp),modifier = Modifier.padding(20.dp)) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(imageVector = flight_takeoff, contentDescription = null)
                Icon(imageVector = line_start, contentDescription = null)
                Icon(
                    imageVector = flightIcon,
                    contentDescription = null,
                    modifier = Modifier.rotate(90.0F)
                )
                Icon(imageVector = line_end_arrow_notch, contentDescription = null)
                Icon(imageVector = flight_takeoff, contentDescription = null)
            }
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = flight.departureCode,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = flight.destinationCode,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FavoriteFlightListItemPreview() {
    FlightSearchTheme {
        FavoriteFlightListItem(
            flight = Flight("JFK", "FCO"),
            onRemove = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun FavoriteFlightListPreview() {
    FlightSearchTheme {
        FavoriteFlightList(
            flightList = listOf(Flight("JFK", "FCO"), Flight("MAD", "MEX"), Flight("ABC", "DEF")),
            onRemoveFlight = {},
            contentPadding = PaddingValues()
        )
    }
}