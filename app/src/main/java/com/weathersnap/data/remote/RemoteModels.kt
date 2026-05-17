package com.weathersnap.data.remote

import com.google.gson.annotations.SerializedName

data class GeocodingResponse(
    @SerializedName("results")
    val results: List<CityRemote>?
)

data class CityRemote(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("latitude")
    val latitude: Double,
    @SerializedName("longitude")
    val longitude: Double,
    @SerializedName("country")
    val country: String?,
    @SerializedName("admin1")
    val admin1: String?
)

data class WeatherResponse(
    @SerializedName("current")
    val current: CurrentWeatherRemote
)

data class CurrentWeatherRemote(
    @SerializedName("temperature_2m")
    val temperature: Double,
    @SerializedName("relative_humidity_2m")
    val humidity: Int,
    @SerializedName("surface_pressure")
    val pressure: Double,
    @SerializedName("wind_speed_10m")
    val windSpeed: Double,
    @SerializedName("weather_code")
    val weatherCode: Int
)
