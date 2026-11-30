package cl.duoc.reservaespacios.network.dto

import cl.duoc.reservaespacios.model.Espacio

data class EspacioDTO(
    val nombre: String,
    val capacidad: Int,
    val equipamiento: String,
    val ubicacion: String,
    val estado: String = "Disponible",
    val foto: String = ""
) {
    fun toEntity(): Espacio = Espacio(
        nombre = nombre,
        capacidad = capacidad,
        equipamiento = equipamiento,
        ubicacion = ubicacion,
        estado = estado,
        foto = foto
    )
}

fun Espacio.toDto(): EspacioDTO = EspacioDTO(
    nombre = nombre,
    capacidad = capacidad,
    equipamiento = equipamiento,
    ubicacion = ubicacion,
    estado = estado,
    foto = foto
)
