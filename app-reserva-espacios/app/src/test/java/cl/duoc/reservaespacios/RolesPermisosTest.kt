package cl.duoc.reservaespacios

import cl.duoc.reservaespacios.utils.esRolAdministrativo
import cl.duoc.reservaespacios.utils.tituloBarraRol
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RolesPermisosTest {

    @Test
    fun `docente no tiene permisos administrativos`() {
        assertFalse(esRolAdministrativo("Docente"))
        assertEquals("", tituloBarraRol("Docente"))
    }

    @Test
    fun `administrativo tiene permisos y muestra vista administrativo`() {
        assertTrue(esRolAdministrativo("Administrativo"))
        assertEquals("VISTA ADMINISTRATIVO", tituloBarraRol("Administrativo"))
    }

    @Test
    fun `administrador tiene permisos y muestra vista administrador`() {
        assertTrue(esRolAdministrativo("Administrador"))
        assertEquals("VISTA ADMINISTRADOR", tituloBarraRol("Administrador"))
    }
}
