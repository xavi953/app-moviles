package cl.duoc.reservaespacios.network.dto

import cl.duoc.reservaespacios.model.Usuario

data class LoginRequestDTO(
    val correo: String,
    val password: String
)

data class FotoUpdateDTO(
    val foto: String
)

data class UsuarioDTO(
    val correo: String,
    val nombre: String,
    val apellido: String,
    val rol: String,
    val password: String = "",
    val foto: String = ""
) {
    fun toEntity(): Usuario = Usuario(
        correo = correo,
        nombre = nombre,
        apellido = apellido,
        rol = rol,
        password = password,
        foto = foto
    )
}

fun Usuario.toDto(): UsuarioDTO = UsuarioDTO(
    correo = correo,
    nombre = nombre,
    apellido = apellido,
    rol = rol,
    password = password,
    foto = foto
)
