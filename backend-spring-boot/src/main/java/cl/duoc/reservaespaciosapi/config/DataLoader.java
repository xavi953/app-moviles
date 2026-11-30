package cl.duoc.reservaespaciosapi.config;

import cl.duoc.reservaespaciosapi.model.EspacioEntity;
import cl.duoc.reservaespaciosapi.model.ReservaEntity;
import cl.duoc.reservaespaciosapi.model.UsuarioEntity;
import cl.duoc.reservaespaciosapi.repository.EspacioJpaRepository;
import cl.duoc.reservaespaciosapi.repository.ReservaJpaRepository;
import cl.duoc.reservaespaciosapi.repository.UsuarioJpaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final UsuarioJpaRepository usuarioRepo;
    private final EspacioJpaRepository espacioRepo;
    private final ReservaJpaRepository reservaRepo;

    public DataLoader(UsuarioJpaRepository usuarioRepo, EspacioJpaRepository espacioRepo, ReservaJpaRepository reservaRepo) {
        this.usuarioRepo = usuarioRepo;
        this.espacioRepo = espacioRepo;
        this.reservaRepo = reservaRepo;
    }

    private String fechaDesdeHoy(int dias) {
        return LocalDate.now().plusDays(dias).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    @Override
    public void run(String... args) {
        if (usuarioRepo.count() == 0) {
            usuarioRepo.saveAll(List.of(
                new UsuarioEntity("nan.bernal@profesor.duoc.cl", "Nancy", "Bernal", "Docente", "nancy2026", ""),
                new UsuarioEntity("leo.hernandez@profesor.duoc.cl", "Leonardo", "Hernández", "Docente", "leonardo2026", ""),
                new UsuarioEntity("jav.pena@profesor.duoc.cl", "Javier", "Peña", "Docente", "javier2026", ""),
                new UsuarioEntity("nat.herrera@profesor.duoc.cl", "Natalia", "Herrera", "Docente", "natalia2026", ""),
                new UsuarioEntity("ver.lobos@profesor.duoc.cl", "Verónica", "Lobos", "Docente", "veronica2026", ""),
                new UsuarioEntity("mar.alvarez@profesor.duoc.cl", "María Jesús", "Álvarez", "Docente", "maria2026", ""),
                new UsuarioEntity("agajardo@duoc.cl", "Alejandra", "Gajardo", "Administrativo", "alejandra2026", ""),
                new UsuarioEntity("rob.ertoto@duoc.cl", "Roberto", "Toto", "Administrativo", "roberto2026", ""),
                new UsuarioEntity("nic.olivaresz@duoc.cl", "Nicolás", "Olivares", "Administrador", "nicolas2026", ""),
                new UsuarioEntity("fra.olmos@duoc.cl", "Francisco", "Olmos", "Administrador", "francisco2026", ""),
                new UsuarioEntity("jor.espinoza@duoc.cl", "Jorge", "Espinoza", "Administrador", "jorge2026", "")
            ));
        }

        if (espacioRepo.count() == 0) {
            espacioRepo.saveAll(List.of(
                new EspacioEntity("Sala S41", 40, "Proyector · Pizarra", "Edificio Norte, piso 4", "Disponible", ""),
                new EspacioEntity("Estudio Sonido 1", 6, "Micrófonos · Consola", "Edificio Norte, piso 2", "Disponible", ""),
                new EspacioEntity("Set TV", 15, "Cámaras · Iluminación", "Edificio Norte, piso 2", "Disponible", ""),
                new EspacioEntity("Laboratorio de Diseño", 20, "Computadores · Tableta gráfica", "Edificio Norte, piso 1", "Disponible", ""),
                new EspacioEntity("Sala S54", 40, "Proyector · Pizarra", "Edificio Central", "Disponible", ""),
                new EspacioEntity("Anfiteatro", 120, "Proyector · Audio · Micrófono", "Edificio Central", "Disponible", ""),
                new EspacioEntity("Salas de Actuación", 25, "Espejos · Audio", "Edificio Sur, piso 5", "Disponible", ""),
                new EspacioEntity("Sala S302", 30, "Pantalla · Pizarra", "Edificio Tecnológico CTI, piso 3", "Disponible", ""),
                new EspacioEntity("Sala S604", 35, "Proyector · Pizarra", "Edificio Tecnológico CTI, piso 6", "Disponible", ""),
                new EspacioEntity("Sala S608", 40, "Mesas · Proyector", "Edificio Tecnológico CTI, piso 6", "Disponible", ""),
                new EspacioEntity("Sala S81", 25, "Proyector · Pizarra", "Edificio Sur, piso 8", "Disponible", ""),
                new EspacioEntity("Laboratorio LC3", 30, "Computadores · Proyector", "Edificio Tecnológico CTI, piso 2", "Disponible", ""),
                new EspacioEntity("Laboratorio LC4", 30, "Computadores · Proyector", "Edificio Tecnológico CTI, piso 2", "Disponible", ""),
                new EspacioEntity("Laboratorio LC5", 30, "Computadores · Proyector", "Edificio Tecnológico CTI, piso 2", "Disponible", ""),
                new EspacioEntity("Laboratorio LC47", 32, "Computadores · Proyector", "Edificio Norte, piso 4", "Disponible", "")
            ));
        }

        if (reservaRepo.count() == 0) {
            reservaRepo.saveAll(List.of(
                new ReservaEntity("Laboratorio LC4", fechaDesdeHoy(0), "14:31 - 15:50", "Recuperación de clase DSY1105", "Aprobada", "nan.bernal@profesor.duoc.cl", ""),
                new ReservaEntity("Laboratorio LC5", fechaDesdeHoy(3), "10:01 - 11:20", "Ayudantía de Aplicaciones Móviles", "Pendiente", "nan.bernal@profesor.duoc.cl", ""),
                new ReservaEntity("Laboratorio LC3", fechaDesdeHoy(2), "08:31 - 09:50", "Prueba atrasada de Estadística", "Pendiente", "nat.herrera@profesor.duoc.cl", ""),
                new ReservaEntity("Laboratorio LC5", fechaDesdeHoy(1), "13:01 - 14:20", "Revisión de proyecto Fullstack", "Aprobada", "jav.pena@profesor.duoc.cl", ""),
                new ReservaEntity("Sala S81", fechaDesdeHoy(4), "14:31 - 15:50", "Ayudantía de inglés", "Pendiente", "ver.lobos@profesor.duoc.cl", ""),
                new ReservaEntity("Sala S81", fechaDesdeHoy(4), "14:31 - 15:50", "Taller de conversación", "Pendiente", "mar.alvarez@profesor.duoc.cl", ""),
                new ReservaEntity("Laboratorio LC5", fechaDesdeHoy(5), "08:31 - 09:50", "Reforzamiento de Base de Datos", "Aprobada", "leo.hernandez@profesor.duoc.cl", ""),
                new ReservaEntity("Anfiteatro", fechaDesdeHoy(8), "11:31 - 12:50", "Charla de titulación", "Pendiente", "agajardo@duoc.cl", ""),
                new ReservaEntity("Laboratorio LC4", fechaDesdeHoy(-3), "08:31 - 09:50", "Recuperación de clase DSY1105", "Cancelada", "nan.bernal@profesor.duoc.cl", ""),
                new ReservaEntity("Sala S608", fechaDesdeHoy(-5), "11:31 - 12:50", "Ensayo de presentaciones", "Rechazada", "nan.bernal@profesor.duoc.cl", ""),
                new ReservaEntity("Laboratorio LC4", fechaDesdeHoy(7), "10:01 - 11:20", "Clase de reforzamiento DSY1105", "Aprobada", "nan.bernal@profesor.duoc.cl", "")
            ));
        }
    }
}
