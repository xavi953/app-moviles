package cl.duoc.reservaespacios.network.dto

import com.google.gson.annotations.SerializedName

data class ClimaResponseDTO(
    @SerializedName("current_weather")
    val currentWeather: CurrentWeatherDTO?
)

data class CurrentWeatherDTO(
    val temperature: Double,
    val windspeed: Double,
    val weathercode: Int,
    @SerializedName("is_day")
    val isDay: Int = 1
)

data class ClimaSede(
    val temperaturaC: Double,
    val vientoKmh: Double,
    val descripcion: String,
    val esDia: Boolean
)

fun describirCodigoClima(code: Int): String = when (code) {
    0 -> "Despejado"
    1, 2 -> "Parcialmente nublado"
    3 -> "Nublado"
    45, 48 -> "Neblina costera"
    51, 53, 55 -> "Llovizna"
    61, 63, 65 -> "Lluvia"
    80, 81, 82 -> "Chubascos"
    95, 96, 99 -> "Tormenta"
    else -> "Clima variable"
}
