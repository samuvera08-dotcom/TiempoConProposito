package co.ue.edu.recursos;

import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios/{usuarioId}/materias/{materiaId}/recursos")
public class RecursoEstudioController {
    private final RecursoEstudioService service;

    public RecursoEstudioController(RecursoEstudioService service) {
        this.service = service;
    }

    @GetMapping
    public List<RecursoEstudioEntitie> listar(@PathVariable("usuarioId") Long usuarioId,
            @PathVariable("materiaId") Long materiaId) {
        return service.listar(usuarioId, materiaId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecursoEstudioEntitie> buscar(@PathVariable("usuarioId") Long usuarioId,
            @PathVariable("materiaId") Long materiaId, @PathVariable("id") Long id) {
        return ResponseEntity.of(service.buscar(usuarioId, materiaId, id));
    }

    @PostMapping
    public ResponseEntity<RecursoEstudioEntitie> crear(@PathVariable("usuarioId") Long usuarioId,
            @PathVariable("materiaId") Long materiaId, @RequestBody RecursoEstudioEntitie dato) {
        RecursoEstudioEntitie creado = service.guardar(usuarioId, materiaId, dato);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RecursoEstudioEntitie> actualizar(@PathVariable("usuarioId") Long usuarioId,
            @PathVariable("materiaId") Long materiaId, @PathVariable("id") Long id,
            @RequestBody RecursoEstudioEntitie dato) {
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
