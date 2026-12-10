package co.ue.edu.evaluaciones;

import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios/{usuarioId}/materias/{materiaId}/evaluaciones")
public class EvaluacionController {
    private final EvaluacionService service;

    public EvaluacionController(EvaluacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<EvaluacionEntitie> listar(@PathVariable("usuarioId") Long usuarioId,
            @PathVariable("materiaId") Long materiaId) {
        return service.listar(usuarioId, materiaId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EvaluacionEntitie> buscar(@PathVariable("usuarioId") Long usuarioId,
            @PathVariable("materiaId") Long materiaId, @PathVariable("id") Long id) {
        return ResponseEntity.of(service.buscar(usuarioId, materiaId, id));
    }

    @PostMapping
    public ResponseEntity<EvaluacionEntitie> crear(@PathVariable("usuarioId") Long usuarioId,
            @PathVariable("materiaId") Long materiaId, @RequestBody EvaluacionEntitie dato) {
        EvaluacionEntitie creado = service.guardar(usuarioId, materiaId, dato);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EvaluacionEntitie> actualizar(@PathVariable("usuarioId") Long usuarioId,
            @PathVariable("materiaId") Long materiaId, @PathVariable("id") Long id,
            @RequestBody EvaluacionEntitie dato) {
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
