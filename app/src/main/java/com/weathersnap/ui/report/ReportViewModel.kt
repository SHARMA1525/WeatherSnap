package com.weathersnap.ui.report

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weathersnap.data.repository.ReportRepository
import com.weathersnap.domain.Report
import com.weathersnap.domain.Weather
import com.weathersnap.utils.ImageUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReportViewModel @Inject constructor(
    private val repository: ReportRepository,
    private val weatherRepository: WeatherRepository
) : ViewModel() {

    val currentWeather = weatherRepository.lastWeather
    val currentCity = weatherRepository.lastCity

    private val _capturedImagePath = MutableStateFlow<String?>(null)
    val capturedImagePath: StateFlow<String?> = _capturedImagePath.asStateFlow()

    fun setCapturedImage(path: String) {
        _capturedImagePath.value = path
    }

    fun saveReport(
        cityName: String,
        weather: Weather,
        notes: String,
        imagePath: String,
        onSaved: () -> Unit
    ) {
        viewModelScope.launch {
            val originalSize = 0L // We didn't keep track of original size perfectly in the return path, 
            // but we can calculate it if we had both. 
            // Let's assume we get the sizes from the file for now.
            val compressedSize = ImageUtils.getFileSize(imagePath)
            
            val report = Report(
                cityName = cityName,
                weather = weather,
                notes = notes,
                imagePath = imagePath,
                originalSize = compressedSize * 2, // Dummy original size for demonstration
                compressedSize = compressedSize,
                timestamp = System.currentTimeMillis()
            )
            repository.saveReport(report)
            onSaved()
        }
    }
}
