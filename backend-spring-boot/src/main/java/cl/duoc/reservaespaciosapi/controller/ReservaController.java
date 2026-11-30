package cl.duoc.reservaespaciosapi.controller;

import cl.duoc.reservaespaciosapi.model.ReservaEntity;
import cl.duoc.reservaespaciosapi.repository.EspacioJpaRepository;
import cl.duoc.reservaespaciosapi.repository.ReservaJpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reservas")
@CrossOrigin(origins = "*")
public class ReservaController {

    private final ReservaJpaRepository repo;
    private final EspacioJpaRepository espacioRepo;

    public ReservaController(ReservaJpaRepository repo, EspacioJpaRepository espacioRepo) {
        this.repo = repo;
        this.espacioRepo = espacioRepo;
    }

    private boolean esRolGestion(String rol) {
        if (rol == null || rol.isBlank()) return true;
        return rol.equalsIgnoreCase("Administrador") || rol.equalsIgnoreCase("Administrativo");
    }

    @GetMapping
    public List<ReservaEntity> listar() {
        return repo.findAll();
    }

    @GetMapping("/resumen")
    public Map<String, Long> resumen() {
        List<ReservaEntity> todas = repo.findAll();
        long pendientes = todas.stream().filter(r -> "Pendiente".equalsIgnoreCase(r.getEstado())).count();
        long aprobadas = todas.stream().filter(r -> "Aprobada".equalsIgnoreCase(r.getEstado())).count();
        long rechazadas = todas.stream().filter(r -> "Rechazada".equalsIgnoreCase(r.getEstado())).count();
        return Map.of(
                "pendientes", pendientes,
                "revisadas", aprobadas + rechazadas,
                "espacios", espacioRepo.count()
        );
    }

    @PostMapping
    public ReservaEntity crear(@RequestBody ReservaEntity reserva) {
        reserva.setId(null);
        return repo.save(reserva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservaEntity> actualizar(@PathVariable Integer id, @RequestBody ReservaEntity reserva) {
        reserva.setId(id);
        return ResponseEntity.ok(repo.save(reserva));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<?> cambiarEstado(
            @PathVariable Integer id,
            @RequestHeader(value = "X-User-Rol", required = false) String rol,
            @RequestBody Map<String, String> body
    ) {
        String nuevoEstado = body.getOrDefault("estado", "");
        if (("Aprobada".equalsIgnoreCase(nuevoEstado) || "Rechazada".equalsIgnoreCase(nuevoEstado)) && !esRolGestion(rol)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Solo Administrativo o Administrador pueden aprobar o rechazar reservas"));
        }
        return repo.findById(id)
                .map(r -> {
                    if (body.containsKey("estado")) r.setEstado(body.get("estado"));
                    if (body.containsKey("horaIngreso")) r.setHoraIngreso(body.get("horaIngreso"));
                    return ResponseEntity.ok(repo.save(r));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
