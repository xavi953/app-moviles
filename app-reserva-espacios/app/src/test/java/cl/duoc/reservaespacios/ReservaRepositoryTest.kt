package cl.duoc.reservaespacios

import cl.duoc.reservaespacios.data.repository.ReservaRepository
import cl.duoc.reservaespacios.data.room.ReservaDao
import cl.duoc.reservaespacios.model.Reserva
import cl.duoc.reservaespacios.network.api.ReservaApiService
import cl.duoc.reservaespacios.network.dto.ReservaDTO
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import retrofit2.Response
import java.io.IOException

class ReservaRepositoryTest {

    private val dao = mockk<ReservaDao>(relaxed = true)
    private val api = mockk<ReservaApiService>()

    @Test
    fun `cargarReservas sincroniza desde Spring Boot cuando hay conexion`() = runTest {
        val dto = ReservaDTO(
            id = 1,
            espacio = "Laboratorio LC4",
            fecha = "30/11/2026",
            horario = "10:01 - 11:20",
            motivo = "Recuperación DSY1105",
            estado = "Aprobada",
            correoUsuario = "nan.bernal@profesor.duoc.cl"
        )
        coEvery { api.obtenerReservas() } returns Response.success(listOf(dto))
        coEvery { dao.obtenerTodas() } returns listOf(dto.toEntity())

        val repo = ReservaRepository(dao, api)
        val resultado = repo.cargarReservas()

        assertEquals(1, resultado.size)
        assertEquals("Laboratorio LC4", resultado.first().espacio)
        coVerify { dao.insertarTodas(any()) }
    }

    @Test
    fun `cargarReservas usa fallback local Room si el backend no responde`() = runTest {
        val local = listOf(
            Reserva(2, "Sala S41", "01/12/2026", "08:31 - 09:50", "Ayudantía", "Pendiente", "nan.bernal@profesor.duoc.cl")
        )
        coEvery { api.obtenerReservas() } throws IOException("Servidor apagado")
        coEvery { dao.obtenerTodas() } returns local

        val repo = ReservaRepository(dao, api)
        val resultado = repo.cargarReservas()

        assertEquals(1, resultado.size)
        assertEquals("Sala S41", resultado.first().espacio)
    }

    @Test
    fun `agregar persiste en Room aunque el microservicio falle`() = runTest {
        val nueva = Reserva(12, "Anfiteatro", "02/12/2026", "11:31 - 12:50", "Charla EFT", "Pendiente", "agajardo@duoc.cl")
        coEvery { api.crearReserva(any()) } throws IOException("Sin red")

        val repo = ReservaRepository(dao, api)
        repo.agregar(nueva)

        coVerify { dao.insertar(nueva) }
    }
}
