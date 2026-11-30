package cl.duoc.reservaespacios.data.repository

import cl.duoc.reservaespacios.network.api.ExternalApiService
import cl.duoc.reservaespacios.network.api.RetrofitClient
import cl.duoc.reservaespacios.network.dto.ClimaSede
import cl.duoc.reservaespacios.network.dto.describirCodigoClima

class ClimaRepository(
    private val externalApi: ExternalApiService = RetrofitClient.externalApiService
) {
    suspend fun obtenerClimaVinaDelMar(): ClimaSede? {
        return try {
            val response = externalApi.obtenerClimaActual()
            if (response.isSuccessful) {
                val actual = response.body()?.currentWeather ?: return null
                ClimaSede(
                    temperaturaC = actual.temperature,
                    vientoKmh = actual.windspeed,
                    descripcion = describirCodigoClima(actual.weathercode),
                    esDia = actual.isDay == 1
                )
            } else {
                null
            }
        } catch (_: Exception) {
            null
        }
    }
}
