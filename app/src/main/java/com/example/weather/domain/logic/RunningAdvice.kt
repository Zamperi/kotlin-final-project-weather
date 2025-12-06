package com.example.weather.domain.logic

fun runningAdvice(
    temperature: Double,
    windSpeed: Double,
    precipitationProbability: Int
): String {
    return when {
        precipitationProbability >= 70 -> "Heavy rain expected – indoor workout is safer."
        temperature < -5 -> "Very cold – dress warmly or consider skipping."
        temperature in -5.0..5.0 && windSpeed > 10 -> "Chilly and windy – short easy run only."
        temperature in 5.0..20.0 && windSpeed <= 8 && precipitationProbability < 50 ->
            "Great conditions for an easy run."
        temperature > 25 -> "Hot weather – stay hydrated and keep it easy."
        else -> "Conditions are okay, adjust effort to how you feel."
    }
}
