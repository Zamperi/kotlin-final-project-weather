package com.example.weather.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weather.data.repository.WeatherRepository
import com.example.weather.domain.model.WeatherInfo
import kotlinx.coroutines.launch

data class WeatherUiState(
    val cityInput: String = "",
    val isLoading: Boolean = false,
    val weatherInfo: WeatherInfo? = null,
    val errorMessage: String? = null
)

class WeatherViewModel(
    private val repository: WeatherRepository = WeatherRepository()
) : ViewModel() {

    var uiState by mutableStateOf(WeatherUiState())
        private set

    fun onCityChange(newCity: String) {
        uiState = uiState.copy(cityInput = newCity)
    }

    fun loadWeather() {
        val city = uiState.cityInput.trim()
        if (city.isEmpty()) {
            uiState = uiState.copy(errorMessage = "Please enter a city name.")
            return
        }

        uiState = uiState.copy(isLoading = true, errorMessage = null)

        viewModelScope.launch {
            try {
                val info = repository.getWeather(city)
                uiState = uiState.copy(
                    isLoading = false,
                    weatherInfo = info,
                    errorMessage = null
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    weatherInfo = null,
                    errorMessage = e.message ?: "Failed to load weather data."
                )
            }
        }
    }

    fun clearError() {
        uiState = uiState.copy(errorMessage = null)
    }
}
