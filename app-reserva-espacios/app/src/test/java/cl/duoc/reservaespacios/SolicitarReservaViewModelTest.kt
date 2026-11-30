package cl.duoc.reservaespacios

import cl.duoc.reservaespacios.ui.viewmodel.SolicitarReservaViewModel
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class SolicitarReservaViewModelTest {

    @Test
    fun `cargarDatosIniciales inicializa campos y valida motivo`() {
        val vm = SolicitarReservaViewModel()
        vm.cargarDatosIniciales("Laboratorio LC4", "30-11-2026", "10:01")

        assertEquals("Laboratorio LC4", vm.espacio)
        assertEquals("30/11/2026", vm.fecha)
        assertEquals("10:01 - 11:20", vm.obtenerHorarioFinal())
        assertFalse(vm.formularioEsValido())

        vm.cambiarMotivo("Recuperación de clase DSY1105")
        assertTrue(vm.formularioEsValido())
    }

    @Test
    fun `obtenerBloquesFinDisponibles filtra bloques desde hora inicio`() {
        val vm = SolicitarReservaViewModel()
        vm.cargarDatosIniciales("Sala S41", "01-12-2026", "13:01")

        val bloques = vm.obtenerBloquesFinDisponibles()
        assertEquals(2, bloques.size)
        assertEquals("14:20", bloques.first().horaFin)
        assertEquals("15:50", bloques.last().horaFin)
    }
}
