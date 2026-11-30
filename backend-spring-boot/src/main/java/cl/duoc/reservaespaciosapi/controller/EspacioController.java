package cl.duoc.reservaespaciosapi.controller;

import cl.duoc.reservaespaciosapi.model.EspacioEntity;
import cl.duoc.reservaespaciosapi.repository.EspacioJpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/espacios")
@CrossOrigin(origins = "*")
public class EspacioController {

    private final EspacioJpaRepository repo;

    public EspacioController(EspacioJpaRepository repo) {
        this.repo = repo;
    }

    private boolean esRolGestion(String rol) {
        if (rol == null || rol.isBlank()) return true;
        return rol.equalsIgnoreCase("Administrador") || rol.equalsIgnoreCase("Administrativo");
    }

    @GetMapping
    public List<EspacioEntity> listar() {
        return repo.findAll();
    }

    @PostMapping
    public ResponseEntity<?> crear(
            @RequestHeader(value = "X-User-Rol", required = false) String rol,
            @RequestBody EspacioEntity espacio
    ) {
        if (!esRolGestion(rol)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Solo Administrativo o Administrador pueden crear espacios"));
        }
        return ResponseEntity.ok(repo.save(espacio));
    }

    @PutMapping("/{nombre}")
    public ResponseEntity<?> actualizar(
            @PathVariable String nombre,
            @RequestHeader(value = "X-User-Rol", required = false) String rol,
            @RequestBody EspacioEntity espacio
    ) {
        if (!esRolGestion(rol)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Permiso denegado"));
        }
        espacio.setNombre(nombre);
        return ResponseEntity.ok(repo.save(espacio));
    }

    @DeleteMapping("/{nombre}")
    public ResponseEntity<?> eliminar(
            @PathVariable String nombre,
            @RequestHeader(value = "X-User-Rol", required = false) String rol
    ) {
        if (!esRolGestion(rol)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Permiso denegado"));
        }
        if (!repo.existsById(nombre)) return ResponseEntity.notFound().build();
        repo.deleteById(nombre);
        return ResponseEntity.noContent().build();
    }
}
