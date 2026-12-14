package com.example.weatherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.weatherapp.ui.theme.WeatherAppTheme

// 1. Модель даних теми "Погода"
data class CityWeather(
    val id: Int,
    val cityName: String,
    val condition: String,
    val badgeText: String,
    val temperature: String,
    val feelsLike: String,
    val humidity: String,
    val windSpeed: String,
    @DrawableRes val imageRes: Int
)

// 2. Список із 3 об'єктів окремо від верстки
val sampleWeatherList = listOf(
    CityWeather(
        id = 1,
        cityName = "Івано-Франківськ",
        condition = "Сонячно",
        badgeText = "Ясно • 14:00",
        temperature = "+18°C",
        feelsLike = "+17°C",
        humidity = "48%",
        windSpeed = "3.2 м/с",
        imageRes = R.drawable.ic_wb_sunny
    ),
    CityWeather(
        id = 2,
        cityName = "Львів",
        condition = "Хмарно з проясненнями",
        badgeText = "Хмарно • 14:00",
        temperature = "+15°C",
        feelsLike = "+13°C",
        humidity = "64%",
        windSpeed = "5.1 м/с",
        imageRes = R.drawable.ic_cloud
    ),
    CityWeather(
        id = 3,
        cityName = "Київ",
        condition = "Невеликий дощ",
        badgeText = "Опади • 14:00",
        temperature = "+12°C",
        feelsLike = "+10°C",
        humidity = "82%",
        windSpeed = "6.4 м/с",
        imageRes = R.drawable.ic_water_drop
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeatherAppTheme {
                WeatherMainScreen(cities = sampleWeatherList)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherMainScreen(cities: List<CityWeather>) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Погода",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            // Заголовок секції та кнопки керування (без функціоналу за умовою)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Обрані міста",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Актуальний стан атмосфери та основні показники",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Оновити")
                        }
                        OutlinedButton(
                            onClick = { },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("+ Додати місто")
                        }
                    }
                }
            }

            // Картки об'єктів
            items(cities) { city ->
                WeatherCityCard(weather = city)
            }
        }
    }
}

@Composable
fun WeatherCityCard(weather: CityWeather) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Задіяно Box: зображення + підпис-позначка поверх нього
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Image(
                    painter = painterResource(id = weather.imageRes),
                    contentDescription = weather.condition,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .size(72.dp)
                        .align(Alignment.Center)
                )

                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primary
                ) {
                    Text(
                        text = weather.badgeText,
                        color = MaterialTheme.colorScheme.onPrimary,
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
// Задіяно Row: назва міста зліва, температура справа
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = weather.cityName,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = weather.condition,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = weather.temperature,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            HorizontalDivider()

            // Характеристики з роботи 1 у рядку
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                WeatherCharacteristicItem(label = "Відчувається", value = weather.feelsLike)
                WeatherCharacteristicItem(label = "Вологість", value = weather.humidity)
                WeatherCharacteristicItem(label = "Вітер", value = weather.windSpeed)
            }

            // Кнопка перегляду деталей (заглушка без функціоналу)
            TextButton(
                onClick = { },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Прогноз на 7 днів →")
            }
        }
    }
}

@Composable
fun WeatherCharacteristicItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.Start) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WeatherMainScreenPreview() {
    WeatherAppTheme {
        WeatherMainScreen(cities = sampleWeatherList)
    }
}
