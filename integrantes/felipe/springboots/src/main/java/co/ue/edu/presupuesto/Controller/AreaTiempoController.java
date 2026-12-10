package co.ue.edu.presupuesto.Controller;

import java.net.URI;
import java.util.List;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.*;
import co.ue.edu.presupuesto.entities.AreaTiempoEntitie;
import co.ue.edu.presupuesto.Service.AreaTiempoService;

@RestController
@RequestMapping(value = "/api/area-tiempo", produces = MediaType.APPLICATION_JSON_VALUE)
public class AreaTiempoController {
    private final AreaTiempoService service;

    public AreaTiempoController(AreaTiempoService service) {
        this.service = service;
    }

    public record Entrada(@NotBlank @Size(max = 100) String nombre) {
        AreaTiempoEntitie entidad() {
            var datos = new AreaTiempoEntitie();
            datos.setNombre(nombre);
            return datos;
        }
    }

    @GetMapping
    public List<AreaTiempoEntitie> listar(@RequestParam Long usId) {
        return service.listar(usId);
    }

    @GetMapping("/{id}")
    public AreaTiempoEntitie buscar(@RequestParam Long usId, @PathVariable Long id) {
        return service.buscar(usId, id);
    }
    

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AreaTiempoEntitie> crear(@RequestParam Long usId, @Valid @RequestBody Entrada entrada) {
        var creado = service.crear(usId, entrada.entidad());
        var ubicacion = URI.create("/api/area-tiempo/" + creado.getAreaId() + "?usId=" + usId);
        return ResponseEntity.created(ubicacion).body(creado);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public AreaTiempoEntitie actualizar(@RequestParam Long usId, @PathVariable Long id,
            @Valid @RequestBody Entrada entrada) {
        return service.actualizar(usId, id, entrada.entidad());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@RequestParam Long usId, @PathVariable Long id) {
        service.eliminar(usId, id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail conflicto() {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                "El registro está duplicado o tiene datos relacionados.");
    }
}
