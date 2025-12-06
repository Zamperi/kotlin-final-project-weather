package com.example.weather.domain.model

data class HourlyForecast(
    val time: String,
    val temperature: Double,
    val windSpeed: Double,
    val precipitationProbability: Int
)

data class WeatherInfo(
    val locationName: String,
    val currentTemperature: Double,
    val currentWindSpeed: Double,
    val hourly: List<HourlyForecast>,
    val advice: String
)
