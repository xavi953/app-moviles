package cl.duoc.reservaespacios.network.api

import cl.duoc.reservaespacios.network.NetworkURL
import cl.duoc.reservaespacios.network.dto.ClimaResponseDTO
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ExternalApiService {

    @GET("forecast")
    suspend fun obtenerClimaActual(
        @Query("latitude") latitude: Double = NetworkURL.VINA_DEL_MAR_LAT,
        @Query("longitude") longitude: Double = NetworkURL.VINA_DEL_MAR_LON,
        @Query("current_weather") currentWeather: Boolean = true
    ): Response<ClimaResponseDTO>
}
