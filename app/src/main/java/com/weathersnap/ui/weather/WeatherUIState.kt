package com.weathersnap.ui.weather

import com.weathersnap.domain.City
import com.weathersnap.domain.Weather

data class WeatherUIState(
    val searchQuery: String = "",
    val suggestions: List<City> = emptyList(),
    val selectedCity: City? = null,
    val weather: Weather? = null,
    val isLoading: Boolean = false,
    val isSearching: Boolean = false,
    val error: String? = null
)
