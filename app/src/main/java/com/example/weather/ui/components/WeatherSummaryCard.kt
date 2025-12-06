package com.example.weather.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.weather.domain.model.HourlyForecast
import com.example.weather.domain.model.WeatherInfo

@Composable
fun WeatherSummaryCard(
    info: WeatherInfo,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = info.locationName,
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = "Now: %.1f °C, wind %.1f m/s"
                    .format(info.currentTemperature, info.currentWindSpeed),
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 8.dp)
            )
            Text(
                text = info.advice,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Composable
fun HourlyForecastList(
    hourly: List<HourlyForecast>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        for (item in hourly) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = item.time)
                Text(
                    text = "%.1f °C".format(item.temperature),
                    fontWeight = FontWeight.SemiBold
                )
                Text(text = "${item.precipitationProbability} %")
            }
        }
    }
}
