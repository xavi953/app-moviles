package cl.duoc.reservaespacios.network.dto

data class PingResponseDTO(
    val status: String = "OK",
    val servicio: String = "reserva-espacios-api"
)
