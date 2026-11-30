package cl.duoc.reservaespacios

import cl.duoc.reservaespacios.utils.BLOQUES_HORARIOS_BASE
import cl.duoc.reservaespacios.utils.horaStringAMinutos
import cl.duoc.reservaespacios.utils.numeroFecha
import cl.duoc.reservaespacios.utils.numeroHora
import cl.duoc.reservaespacios.utils.sumarMins
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class FechasTest {

    @Test
    fun `numeroFecha ordena cronologicamente fechas completas`() {
        assertTrue(numeroFecha("01/12/2026") > numeroFecha("30/11/2026"))
        assertEquals(261130, numeroFecha("30/11/2026"))
    }

    @Test
    fun `numeroHora extrae la hora de inicio como entero`() {
        assertEquals(1001, numeroHora("10:01 - 11:20"))
        assertEquals(831, numeroHora("08:31 - 09:50"))
    }

    @Test
    fun `horaStringAMinutos convierte correctamente`() {
        assertEquals(511, horaStringAMinutos("08:31"))
        assertEquals(871, horaStringAMinutos("14:31"))
    }

    @Test
    fun `sumarMins suma minutos a una hora dada`() {
        assertEquals("09:50", sumarMins("08:30", 80))
    }

    @Test
    fun `bloques horarios base tienen 5 bloques ordenados`() {
        assertEquals(5, BLOQUES_HORARIOS_BASE.size)
        assertEquals("08:31", BLOQUES_HORARIOS_BASE.first().horaInicio)
        assertEquals("15:50", BLOQUES_HORARIOS_BASE.last().horaFin)
    }
}
