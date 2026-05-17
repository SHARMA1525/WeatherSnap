package com.weathersnap.data.repository

import com.weathersnap.data.remote.GeocodingApiService
import com.weathersnap.data.remote.WeatherApiService
import com.weathersnap.domain.City
import com.weathersnap.domain.Weather
import com.weathersnap.utils.mapWeatherCode
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WeatherRepository @Inject constructor(
    private val geocodingApi: GeocodingApiService,
    private val weatherApi: WeatherApiService
) {
    var lastCity: City? = null
    var lastWeather: Weather? = null

    suspend fun searchCity(query: String): List<City> {
        val response = geocodingApi.searchCity(query)
        return response.results?.map {
            City(
                id = it.id,
                name = it.name,
                latitude = it.latitude,
                longitude = it.longitude,
                country = it.country,
                state = it.admin1
            )
        } ?: emptyList()
    }

    suspend fun getWeather(lat: Double, lon: Double): Weather {
        val response = weatherApi.getWeather(lat, lon)
        val current = response.current
        val weather = Weather(
            temperature = current.temperature,
            humidity = current.humidity,
            pressure = current.pressure,
            windSpeed = current.windSpeed,
            condition = mapWeatherCode(current.weatherCode),
            weatherCode = current.weatherCode
        )
        lastWeather = weather
        return weather
    }
}
