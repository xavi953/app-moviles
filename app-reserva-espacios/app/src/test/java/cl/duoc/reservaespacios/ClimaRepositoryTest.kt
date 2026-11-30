package cl.duoc.reservaespacios

import cl.duoc.reservaespacios.data.repository.ClimaRepository
import cl.duoc.reservaespacios.network.api.ExternalApiService
import cl.duoc.reservaespacios.network.dto.ClimaResponseDTO
import cl.duoc.reservaespacios.network.dto.CurrentWeatherDTO
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import retrofit2.Response
import java.io.IOException

class ClimaRepositoryTest {

    private val externalApi = mockk<ExternalApiService>()

    @Test
    fun `obtenerClimaVinaDelMar mapea respuesta de Open-Meteo correctamente`() = runTest {
        val dto = ClimaResponseDTO(CurrentWeatherDTO(19.5, 14.2, 0, 1))
        coEvery { externalApi.obtenerClimaActual(any(), any(), any()) } returns Response.success(dto)

        val clima = ClimaRepository(externalApi).obtenerClimaVinaDelMar()

        assertNotNull(clima)
        assertEquals(19.5, clima?.temperaturaC)
        assertEquals("Despejado", clima?.descripcion)
        assertTrue(clima?.esDia == true)
    }

    @Test
    fun `obtenerClimaVinaDelMar retorna null ante error de red`() = runTest {
        coEvery { externalApi.obtenerClimaActual(any(), any(), any()) } throws IOException("Timeout")
        assertNull(ClimaRepository(externalApi).obtenerClimaVinaDelMar())
    }
}
