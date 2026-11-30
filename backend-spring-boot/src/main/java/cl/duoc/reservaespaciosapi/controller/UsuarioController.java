package cl.duoc.reservaespaciosapi.controller;

import cl.duoc.reservaespaciosapi.model.UsuarioEntity;
import cl.duoc.reservaespaciosapi.repository.UsuarioJpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioJpaRepository repo;

    public UsuarioController(UsuarioJpaRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/ping")
    public Map<String, String> ping() {
        return Map.of("status", "OK", "servicio", "reserva-espacios-api");
    }

    @GetMapping
    public List<UsuarioEntity> listar() {
        return repo.findAll();
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String correo = body.getOrDefault("correo", "").trim().toLowerCase();
        String password = body.getOrDefault("password", "");
        Optional<UsuarioEntity> encontrado = repo.findById(correo);
        if (encontrado.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Usuario no registrado"));
        }
        UsuarioEntity usuario = encontrado.get();
        if (!usuario.getPassword().equals(password)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Contraseña incorrecta"));
        }
        return ResponseEntity.ok(usuario);
    }

    @PutMapping("/{correo}/foto")
    public ResponseEntity<UsuarioEntity> actualizarFoto(@PathVariable String correo, @RequestBody Map<String, String> body) {
        return repo.findById(correo.trim().toLowerCase())
                .map(u -> {
                    u.setFoto(body.getOrDefault("foto", ""));
                    return ResponseEntity.ok(repo.save(u));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
