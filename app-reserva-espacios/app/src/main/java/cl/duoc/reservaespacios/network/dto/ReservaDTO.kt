package cl.duoc.reservaespacios.network.dto

import cl.duoc.reservaespacios.model.Reserva

data class ReservaDTO(
    val id: Int = 0,
    val espacio: String,
    val fecha: String,
    val horario: String,
    val motivo: String,
    val estado: String,
    val correoUsuario: String = "",
    val horaIngreso: String = ""
) {
    fun toEntity(): Reserva = Reserva(
        id = id,
        espacio = espacio,
        fecha = fecha,
        horario = horario,
        motivo = motivo,
        estado = estado,
        correoUsuario = correoUsuario,
        horaIngreso = horaIngreso
    )
}

data class CambioEstadoRequestDTO(
    val estado: String,
    val horaIngreso: String = ""
)

fun Reserva.toDto(): ReservaDTO = ReservaDTO(
    id = id,
    espacio = espacio,
    fecha = fecha,
    horario = horario,
    motivo = motivo,
    estado = estado,
    correoUsuario = correoUsuario,
    horaIngreso = horaIngreso
)
