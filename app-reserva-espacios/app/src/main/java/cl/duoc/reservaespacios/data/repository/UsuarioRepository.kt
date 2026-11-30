package cl.duoc.reservaespacios.data.repository

import cl.duoc.reservaespacios.data.room.UsuarioDao
import cl.duoc.reservaespacios.model.Usuario
import cl.duoc.reservaespacios.model.usuariosDePrueba
import cl.duoc.reservaespacios.network.api.ReservaApiService
import cl.duoc.reservaespacios.network.api.RetrofitClient
import cl.duoc.reservaespacios.network.dto.FotoUpdateDTO
import cl.duoc.reservaespacios.network.dto.LoginRequestDTO

sealed interface ResultadoLogin {
    data class Exito(val usuario: Usuario) : ResultadoLogin
    data object UsuarioNoEncontrado : ResultadoLogin
    data object PasswordIncorrecta : ResultadoLogin
}

class UsuarioRepository(
    private val dao: UsuarioDao,
    private val api: ReservaApiService = RetrofitClient.reservaApiService
) {
    suspend fun cargarUsuarios(): List<Usuario> {
        try {
            val response = api.obtenerUsuarios()
            if (response.isSuccessful) {
                val remotos = response.body()?.map { it.toEntity() }.orEmpty()
                if (remotos.isNotEmpty()) {
                    dao.insertarTodos(remotos)
                    return dao.obtenerTodos()
                }
            }
        } catch (_: Exception) {
        }

        if (dao.obtenerTodos().isEmpty()) {
            dao.insertarTodos(usuariosDePrueba)
        }
        return dao.obtenerTodos()
    }

    suspend fun buscarPorCorreo(correo: String): Usuario? = dao.buscarPorCorreo(correo)

    suspend fun autenticar(correo: String, password: String): ResultadoLogin {
        val correoLimpio = correo.trim().lowercase()

        try {
            val response = api.login(LoginRequestDTO(correoLimpio, password))
            if (response.isSuccessful) {
                val usuarioRemoto = response.body()?.toEntity()
                if (usuarioRemoto != null) {
                    dao.insertar(usuarioRemoto.copy(password = password))
                    return ResultadoLogin.Exito(usuarioRemoto)
                }
            } else if (response.code() == 404) {
                return ResultadoLogin.UsuarioNoEncontrado
            } else if (response.code() == 401) {
                return ResultadoLogin.PasswordIncorrecta
            }
        } catch (_: Exception) {
        }

        if (dao.obtenerTodos().isEmpty()) {
            dao.insertarTodos(usuariosDePrueba)
        }
        val local = dao.buscarPorCorreo(correoLimpio) ?: return ResultadoLogin.UsuarioNoEncontrado
        return if (local.password == password) {
            ResultadoLogin.Exito(local)
        } else {
            ResultadoLogin.PasswordIncorrecta
        }
    }

    suspend fun actualizarUsuario(usuario: Usuario) {
        dao.actualizar(usuario)
        try {
            api.actualizarFotoUsuario(usuario.correo, FotoUpdateDTO(usuario.foto))
        } catch (_: Exception) {
        }
    }

    suspend fun verificarConexionBackend(): Boolean {
        return try {
            api.ping().isSuccessful
        } catch (_: Exception) {
            false
        }
    }
}
