# Weather App

A simple Android application built with Kotlin and Jetpack Compose that
fetches real-time weather data using the Open-Meteo API. The app
demonstrates clean MVVM architecture, state management with a ViewModel,
and a modular structure with clear separation of concerns.

<img src="docs/final-UI.png" width="300">


## Features

-   Search weather by city name\
-   Current temperature and wind speed\
-   Hourly forecast for the next hours\
-   Simple running-condition advice based on weather\
-   Error handling and loading states\
-   Navigation between main screen and info page\
-   Light theming using custom Material 3 colors and typography

## Architecture

The project follows the MVVM pattern:

-   **Model**: Data classes (WeatherInfo, HourlyForecast) and domain
    logic\
-   **Repository**: Handles API calls and JSON parsing\
-   **ViewModel**: Business logic, UI state management\
-   **View (Compose)**: UI screens and components reacting to state

## APIs Used

-   **Open-Meteo Geocoding API** -- city to coordinates\
-   **Open-Meteo Forecast API** -- current weather and hourly forecast

## How It Works

1.  User enters a city name\
2.  ViewModel triggers weather loading\
3.  Repository calls Open-Meteo API\
4.  JSON is mapped to domain models\
5.  UI updates with loading, error, or weather data

## Requirements

-   Android Studio\
-   Kotlin\
-   Jetpack Compose