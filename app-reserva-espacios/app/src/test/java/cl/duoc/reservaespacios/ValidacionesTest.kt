package cl.duoc.reservaespacios

import cl.duoc.reservaespacios.utils.validarCapacidad
import cl.duoc.reservaespacios.utils.validarCorreo
import cl.duoc.reservaespacios.utils.validarNombreEspacio
import cl.duoc.reservaespacios.utils.validarPassword
import cl.duoc.reservaespacios.utils.validarUbicacion
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class ValidacionesTest {

    @Test
    fun `correo docente valido pasa validacion`() {
        assertNull(validarCorreo("nan.bernal@profesor.duoc.cl"))
    }

    @Test
    fun `correo administrativo valido pasa validacion`() {
        assertNull(validarCorreo("agajardo@duoc.cl"))
    }

    @Test
    fun `correo de alumno duocuc es rechazado`() {
        assertEquals(
            "Esta app es solo para docentes y administrativos",
            validarCorreo("alumno@duocuc.cl")
        )
    }

    @Test
    fun `correo externo es rechazado`() {
        assertEquals("Usa tu correo institucional Duoc Uc", validarCorreo("usuario@gmail.com"))
    }

    @Test
    fun `correo vacio retorna mensaje de error`() {
        assertEquals("Ingresa tu correo", validarCorreo("   "))
    }

    @Test
    fun `password valida con minimo 6 caracteres y un numero`() {
        assertNull(validarPassword("nancy2026"))
    }

    @Test
    fun `password corta falla`() {
        assertEquals("Debe tener al menos 6 caracteres", validarPassword("ab12"))
    }

    @Test
    fun `password sin numero falla`() {
        assertEquals("Debe tener al menos un número", validarPassword("abcdef"))
    }

    @Test
    fun `nombre de espacio duplicado falla`() {
        assertEquals("Ya existe un espacio con ese nombre", validarNombreEspacio("Sala S41", true))
        assertNull(validarNombreEspacio("Sala S99", false))
    }

    @Test
    fun `capacidad valida y fuera de rango`() {
        assertNull(validarCapacidad("35"))
        assertEquals("Solo números", validarCapacidad("abc"))
        assertEquals("Tiene que ser al menos 1 persona", validarCapacidad("0"))
        assertEquals("Máximo 500 personas", validarCapacidad("501"))
    }

    @Test
    fun `ubicacion obligatoria`() {
        assertEquals("Ingresa dónde está el espacio", validarUbicacion(""))
        assertNull(validarUbicacion("Edificio Tecnológico CTI, piso 2"))
    }
}
