package com.weathersnap.data.repository

import com.weathersnap.data.local.ReportDao
import com.weathersnap.data.local.ReportEntity
import com.weathersnap.domain.Report
import com.weathersnap.domain.Weather
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReportRepository @Inject constructor(
    private val reportDao: ReportDao
) {
    fun getAllReports(): Flow<List<Report>> {
        return reportDao.getAllReports().map { entities ->
            entities.map { entity ->
                Report(
                    id = entity.id,
                    cityName = entity.cityName,
                    weather = Weather(
                        temperature = entity.temperature,
                        humidity = entity.humidity,
                        pressure = entity.pressure,
                        windSpeed = entity.windSpeed,
                        condition = entity.condition,
                        weatherCode = 0 // Code not stored, condition is enough
                    ),
                    notes = entity.notes,
                    imagePath = entity.imagePath,
                    originalSize = entity.originalSize,
                    compressedSize = entity.compressedSize,
                    timestamp = entity.timestamp
                )
            }
        }
    }

    suspend fun saveReport(report: Report) {
        val entity = ReportEntity(
            cityName = report.cityName,
            temperature = report.weather.temperature,
            condition = report.weather.condition,
            humidity = report.weather.humidity,
            windSpeed = report.weather.windSpeed,
            pressure = report.weather.pressure,
            notes = report.notes,
            imagePath = report.imagePath,
            originalSize = report.originalSize,
            compressedSize = report.compressedSize,
            timestamp = report.timestamp
        )
        reportDao.insertReport(entity)
    }
}
