package com.example.weather.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weather.ui.screens.InfoScreen
import com.example.weather.ui.screens.MainScreen

object Destinations {
    const val MAIN = "main"
    const val INFO = "info"
}

@Composable
fun WeatherNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Destinations.MAIN
    ) {
        composable(Destinations.MAIN) {
            MainScreen(
                onNavigateToInfo = { navController.navigate(Destinations.INFO) }
            )
        }
        composable(Destinations.INFO) {
            InfoScreen(onBack = { navController.popBackStack() })
        }
    }
}
