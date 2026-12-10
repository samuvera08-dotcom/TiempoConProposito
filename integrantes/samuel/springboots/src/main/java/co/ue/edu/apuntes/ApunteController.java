package co.ue.edu.apuntes;

import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios/{usuarioId}/materias/{materiaId}/apuntes")
public class ApunteController {
    private final ApunteService service;

    public ApunteController(ApunteService service) {
        this.service = service;
    }

    @GetMapping
    public List<ApunteEntitie> listar(@PathVariable("usuarioId") Long usuarioId,
            @PathVariable("materiaId") Long materiaId) {
        return service.listar(usuarioId, materiaId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApunteEntitie> buscar(@PathVariable("usuarioId") Long usuarioId,
            @PathVariable("materiaId") Long materiaId, @PathVariable("id") Long id) {
        return ResponseEntity.of(service.buscar(usuarioId, materiaId, id));
    }

    @PostMapping
    public ResponseEntity<ApunteEntitie> crear(@PathVariable("usuarioId") Long usuarioId,
            @PathVariable("materiaId") Long materiaId, @RequestBody ApunteEntitie dato) {
        ApunteEntitie creado = service.guardar(usuarioId, materiaId, dato);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApunteEntitie> actualizar(@PathVariable("usuarioId") Long usuarioId,
            @PathVariable("materiaId") Long materiaId, @PathVariable("id") Long id,
            @RequestBody ApunteEntitie dato) {
        return ResponseEntity.of(service.actualizar(usuarioId, materiaId, id, dato));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable("usuarioId") Long usuarioId,
            @PathVariable("materiaId") Long materiaId, @PathVariable("id") Long id) {
        if (service.eliminar(usuarioId, materiaId, id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> datosInvalidos(IllegalArgumentException error) {
        return ResponseEntity.badRequest().body(error.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> conflicto() {
        return ResponseEntity.status(HttpStatus.CONFLICT).body("Revisa los datos relacionados");
    }
}
