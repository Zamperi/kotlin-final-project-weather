package com.example.weather.data.remote

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URLEncoder
import java.net.URL

class OpenMeteoApi {

    suspend fun fetchWeatherForCity(city: String): Pair<JSONObject, JSONObject> =
        withContext(Dispatchers.IO) {
            val encoded = URLEncoder.encode(city, "UTF-8")
            val geoUrl =
                "https://geocoding-api.open-meteo.com/v1/search?name=$encoded&count=1&language=en&format=json"

            val geoJson = requestJson(geoUrl)

            val results = geoJson.optJSONArray("results")
                ?: throw IllegalStateException("No results from geocoding")

            if (results.length() == 0) {
                throw IllegalStateException("City not found")
            }

            val first = results.getJSONObject(0)
            val latitude = first.getDouble("latitude")
            val longitude = first.getDouble("longitude")

            val forecastUrl =
                "https://api.open-meteo.com/v1/forecast" +
                        "?latitude=$latitude&longitude=$longitude" +
                        "&current=temperature_2m,wind_speed_10m" +
                        "&hourly=temperature_2m,precipitation_probability,wind_speed_10m" +
                        "&timezone=auto"

            val forecastJson = requestJson(forecastUrl)

            Pair(geoJson, forecastJson)
        }

    private fun requestJson(urlString: String): JSONObject {
        val url = URL(urlString)
        val connection = (url.openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 10000
            readTimeout = 10000
        }

        return connection.inputStream.bufferedReader().use { reader ->
            val body = reader.readText()
            JSONObject(body)
        }
    }
}
