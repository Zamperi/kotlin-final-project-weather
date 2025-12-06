package com.example.weather.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weather.presentation.WeatherViewModel
import com.example.weather.ui.components.ErrorView
import com.example.weather.ui.components.HourlyForecastList
import com.example.weather.ui.components.LoadingView
import com.example.weather.ui.components.WeatherSummaryCard
import androidx.compose.runtime.collectAsState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onNavigateToInfo: () -> Unit,
    viewModel: WeatherViewModel = viewModel()
) {
    val state = viewModel.uiState

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Weather") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                actions = {
                    IconButton(onClick = onNavigateToInfo) {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = "Info"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = state.cityInput,
                onValueChange = viewModel::onCityChange,
                label = { Text("City") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text
                )
            )

            TextButton(
                onClick = { viewModel.loadWeather() },
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Text("Search weather")
            }

            if (state.isLoading) {
                LoadingView()
            }

            state.errorMessage?.let { msg ->
                ErrorView(message = msg)
            }

            state.weatherInfo?.let { info ->
                Spacer(modifier = Modifier.height(8.dp))
                WeatherSummaryCard(info = info)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Next hours",
                    style = MaterialTheme.typography.titleMedium
                )
                HourlyForecastList(
                    hourly = info.hourly,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}
