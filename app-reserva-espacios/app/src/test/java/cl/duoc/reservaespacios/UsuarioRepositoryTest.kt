package cl.duoc.reservaespacios

import cl.duoc.reservaespacios.data.repository.ResultadoLogin
import cl.duoc.reservaespacios.data.repository.UsuarioRepository
import cl.duoc.reservaespacios.data.room.UsuarioDao
import cl.duoc.reservaespacios.model.Usuario
import cl.duoc.reservaespacios.network.api.ReservaApiService
import cl.duoc.reservaespacios.network.dto.UsuarioDTO
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import retrofit2.Response
import java.io.IOException

class UsuarioRepositoryTest {

    private val dao = mockk<UsuarioDao>(relaxed = true)
    private val api = mockk<ReservaApiService>()

    @Test
    fun `autenticar con microservicio exitoso retorna Exito`() = runTest {
        val dto = UsuarioDTO("nan.bernal@profesor.duoc.cl", "Nancy", "Bernal", "Docente", "nancy2026")
        coEvery { api.login(any()) } returns Response.success(dto)

        val resultado = UsuarioRepository(dao, api).autenticar("nan.bernal@profesor.duoc.cl", "nancy2026")

        assertTrue(resultado is ResultadoLogin.Exito)
        assertEquals("Nancy", (resultado as ResultadoLogin.Exito).usuario.nombre)
    }

    @Test
    fun `autenticar con HTTP 401 retorna PasswordIncorrecta`() = runTest {
        coEvery { api.login(any()) } returns Response.error(
            401,
            "Unauthorized".toResponseBody("application/json".toMediaType())
        )

        val resultado = UsuarioRepository(dao, api).autenticar("nan.bernal@profesor.duoc.cl", "mala123")
        assertTrue(resultado is ResultadoLogin.PasswordIncorrecta)
    }

    @Test
    fun `autenticar cae a Room cuando el backend esta offline`() = runTest {
        val usuarioLocal = Usuario("fra.olmos@duoc.cl", "Francisco", "Olmos", "Administrador", "francisco2026")
        coEvery { api.login(any()) } throws IOException("Sin conexion")
        coEvery { dao.obtenerTodos() } returns listOf(usuarioLocal)
        coEvery { dao.buscarPorCorreo("fra.olmos@duoc.cl") } returns usuarioLocal

        val resultado = UsuarioRepository(dao, api).autenticar("fra.olmos@duoc.cl", "francisco2026")
        assertTrue(resultado is ResultadoLogin.Exito)
    }
}
