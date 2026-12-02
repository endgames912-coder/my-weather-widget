package com.endgames.myweather

import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

data class WeatherDay(
    val date: String,
    val probability: Int,
    val precipitation: Double,
    val snowfall: Double,
    val weatherCode: Int
)

data class WeatherData(
    val temperature: Double,
    val feelsLike: Double,
    val humidity: Int,
    val windSpeed: Double,
    val weatherCode: Int,
    val days: List<WeatherDay>
)

object WeatherRepository {

    fun getWeather(): WeatherData {
        val address =
            "https://api.open-meteo.com/v1/forecast" +
            "?latitude=40.0844" +
            "&longitude=65.3792" +
            "&current=temperature_2m,relative_humidity_2m,apparent_temperature,weather_code,wind_speed_10m" +
            "&daily=precipitation_probability_max,precipitation_sum,snowfall_sum,weather_code" +
            "&timezone=Asia%2FTashkent" +
            "&forecast_days=7"

        val connection =
            URL(address).openConnection() as HttpURLConnection

        try {
            connection.connectTimeout = 15000
            connection.readTimeout = 15000
            connection.requestMethod = "GET"

            val response = connection.inputStream
                .bufferedReader()
                .use { it.readText() }

            val json = JSONObject(response)
            val current = json.getJSONObject("current")
            val daily = json.getJSONObject("daily")

            val dates = daily.getJSONArray("time")
            val probabilities =
                daily.getJSONArray("precipitation_probability_max")
            val precipitation =
                daily.getJSONArray("precipitation_sum")
            val snowfall =
                daily.getJSONArray("snowfall_sum")
            val codes = daily.getJSONArray("weather_code")

            val days = (0 until dates.length()).map { i ->
                WeatherDay(
                    date = dates.getString(i),
                    probability = probabilities.optInt(i),
                    precipitation = precipitation.optDouble(i),
                    snowfall = snowfall.optDouble(i),
                    weatherCode = codes.optInt(i)
                )
            }

            return WeatherData(
                temperature = current.getDouble("temperature_2m"),
                feelsLike = current.getDouble("apparent_temperature"),
                humidity = current.getInt("relative_humidity_2m"),
                windSpeed = current.getDouble("wind_speed_10m"),
                weatherCode = current.getInt("weather_code"),
                days = days
            )
        } finally {
            connection.disconnect()
        }
    }
}
