package cl.duoc.reservaespaciosapi.controller;

import cl.duoc.reservaespaciosapi.model.EspacioEntity;
import cl.duoc.reservaespaciosapi.repository.EspacioJpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/espacios")
@CrossOrigin(origins = "*")
public class EspacioController {

    private final EspacioJpaRepository repo;

    public EspacioController(EspacioJpaRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<EspacioEntity> listar() {
        return repo.findAll();
    }

    @PostMapping
    public EspacioEntity crear(@RequestBody EspacioEntity espacio) {
        return repo.save(espacio);
    }

    @PutMapping("/{nombre}")
    public ResponseEntity<EspacioEntity> actualizar(@PathVariable String nombre, @RequestBody EspacioEntity espacio) {
        espacio.setNombre(nombre);
        return ResponseEntity.ok(repo.save(espacio));
    }

    @DeleteMapping("/{nombre}")
    public ResponseEntity<Void> eliminar(@PathVariable String nombre) {
        if (!repo.existsById(nombre)) return ResponseEntity.notFound().build();
        repo.deleteById(nombre);
        return ResponseEntity.noContent().build();
    }
}
