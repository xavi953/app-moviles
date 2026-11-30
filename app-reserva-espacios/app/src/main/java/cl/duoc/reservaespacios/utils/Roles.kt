package cl.duoc.reservaespacios.utils

fun esRolAdministrativo(rol: String): Boolean =
    rol.equals("Administrador", ignoreCase = true) ||
        rol.equals("Administrativo", ignoreCase = true)

fun tituloBarraRol(rol: String): String = when {
    rol.equals("Administrativo", ignoreCase = true) -> "VISTA ADMINISTRATIVO"
    rol.equals("Administrador", ignoreCase = true) -> "VISTA ADMINISTRADOR"
    else -> ""
}
