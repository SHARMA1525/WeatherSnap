package com.weathersnap.domain

data class City(
    val id: Int,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val country: String?,
    val state: String?
)

data class Weather(
    val temperature: Double,
    val humidity: Int,
    val pressure: Double,
    val windSpeed: Double,
    val condition: String,
    val weatherCode: Int
)

data class Report(
    val id: Int = 0,
    val cityName: String,
    val weather: Weather,
    val notes: String,
    val imagePath: String,
    val originalSize: Long,
    val compressedSize: Long,
    val timestamp: Long
)
