package cl.duoc.reservaespaciosapi.controller;

import cl.duoc.reservaespaciosapi.model.ReservaEntity;
import cl.duoc.reservaespaciosapi.repository.ReservaJpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reservas")
@CrossOrigin(origins = "*")
public class ReservaController {

    private final ReservaJpaRepository repo;

    public ReservaController(ReservaJpaRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<ReservaEntity> listar() {
        return repo.findAll();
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
    public ResponseEntity<ReservaEntity> cambiarEstado(@PathVariable Integer id, @RequestBody Map<String, String> body) {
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
