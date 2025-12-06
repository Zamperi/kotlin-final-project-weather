package com.example.weather.data.repository

import com.example.weather.data.remote.OpenMeteoApi
import com.example.weather.domain.logic.runningAdvice
import com.example.weather.domain.model.HourlyForecast
import com.example.weather.domain.model.WeatherInfo
import org.json.JSONObject

class WeatherRepository(
    private val api: OpenMeteoApi = OpenMeteoApi()
) {

    suspend fun getWeather(city: String): WeatherInfo {
        if (city.isBlank()) throw IllegalArgumentException("City is empty")

        val (_, forecast) = api.fetchWeatherForCity(city)

        return mapForecastToWeatherInfo(city, forecast)
    }

    private fun mapForecastToWeatherInfo(
        city: String,
        forecast: JSONObject
    ): WeatherInfo {
        val current = forecast.getJSONObject("current")
        val hourly = forecast.getJSONObject("hourly")

        val currentTemp = current.getDouble("temperature_2m")
        val currentWind = current.getDouble("wind_speed_10m")

        val times = hourly.getJSONArray("time")
        val temps = hourly.getJSONArray("temperature_2m")
        val winds = hourly.getJSONArray("wind_speed_10m")
        val precip = hourly.getJSONArray("precipitation_probability")

        val hourlyList = mutableListOf<HourlyForecast>()
        val count = minOf(times.length(), temps.length(), winds.length(), precip.length(), 6)

        for (i in 0 until count) {
            hourlyList += HourlyForecast(
                time = times.getString(i).substring(11, 16), // HH:MM
                temperature = temps.getDouble(i),
                windSpeed = winds.getDouble(i),
                precipitationProbability = precip.getInt(i)
            )
        }

        val firstHour = hourlyList.firstOrNull()
        val advice = if (firstHour != null) {
            runningAdvice(
                temperature = firstHour.temperature,
                windSpeed = firstHour.windSpeed,
                precipitationProbability = firstHour.precipitationProbability
            )
        } else {
            "No forecast data available."
        }

        return WeatherInfo(
            locationName = city,
            currentTemperature = currentTemp,
            currentWindSpeed = currentWind,
            hourly = hourlyList,
            advice = advice
        )
    }
}
