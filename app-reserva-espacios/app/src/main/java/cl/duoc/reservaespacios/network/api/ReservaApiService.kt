package cl.duoc.reservaespacios.network.api

import cl.duoc.reservaespacios.network.dto.*
import retrofit2.Response
import retrofit2.http.*

interface ReservaApiService {

    @GET("usuarios/ping")
    suspend fun ping(): Response<PingResponseDTO>

    @POST("usuarios/login")
    suspend fun login(@Body request: LoginRequestDTO): Response<UsuarioDTO>

    @GET("usuarios")
    suspend fun obtenerUsuarios(): Response<List<UsuarioDTO>>

    @PUT("usuarios/{correo}/foto")
    suspend fun actualizarFotoUsuario(
        @Path("correo") correo: String,
        @Body body: FotoUpdateDTO
    ): Response<UsuarioDTO>

    @GET("espacios")
    suspend fun obtenerEspacios(): Response<List<EspacioDTO>>

    @POST("espacios")
    suspend fun crearEspacio(@Body espacio: EspacioDTO): Response<EspacioDTO>

    @PUT("espacios/{nombre}")
    suspend fun actualizarEspacio(
        @Path("nombre") nombre: String,
        @Body espacio: EspacioDTO
    ): Response<EspacioDTO>

    @DELETE("espacios/{nombre}")
    suspend fun eliminarEspacio(@Path("nombre") nombre: String): Response<Unit>

    @GET("reservas")
    suspend fun obtenerReservas(): Response<List<ReservaDTO>>

    @POST("reservas")
    suspend fun crearReserva(@Body reserva: ReservaDTO): Response<ReservaDTO>

    @PUT("reservas/{id}")
    suspend fun actualizarReserva(
        @Path("id") id: Int,
        @Body reserva: ReservaDTO
    ): Response<ReservaDTO>

    @PATCH("reservas/{id}/estado")
    suspend fun cambiarEstadoReserva(
        @Path("id") id: Int,
        @Body request: CambioEstadoRequestDTO
    ): Response<ReservaDTO>

    @DELETE("reservas/{id}")
    suspend fun eliminarReserva(@Path("id") id: Int): Response<Unit>
}
