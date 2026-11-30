package cl.duoc.reservaespacios.data.repository

import cl.duoc.reservaespacios.data.room.ReservaDao
import cl.duoc.reservaespacios.model.Reserva
import cl.duoc.reservaespacios.model.reservasDePrueba
import cl.duoc.reservaespacios.network.api.ReservaApiService
import cl.duoc.reservaespacios.network.api.RetrofitClient
import cl.duoc.reservaespacios.network.dto.toDto

class ReservaRepository(
    private val dao: ReservaDao,
    private val api: ReservaApiService = RetrofitClient.reservaApiService
) {
    suspend fun cargarReservas(): List<Reserva> {
        try {
            val response = api.obtenerReservas()
            if (response.isSuccessful) {
                val remotas = response.body()?.map { it.toEntity() }.orEmpty()
                if (remotas.isNotEmpty()) {
                    dao.insertarTodas(remotas)
                    return dao.obtenerTodas()
                }
            }
        } catch (_: Exception) {
        }

        if (dao.obtenerTodas().isEmpty()) {
            dao.insertarTodas(reservasDePrueba)
        }
        return dao.obtenerTodas()
    }

    suspend fun agregar(reserva: Reserva) {
        dao.insertar(reserva)
        try {
            api.crearReserva(reserva.toDto())
        } catch (_: Exception) {
        }
    }

    suspend fun actualizar(reserva: Reserva) {
        dao.actualizar(reserva)
        try {
            api.actualizarReserva(reserva.id, reserva.toDto())
        } catch (_: Exception) {
        }
    }
}
