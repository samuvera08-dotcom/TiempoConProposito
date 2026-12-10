package co.ue.edu.presupuesto.Controller;

import java.net.URI;
import java.util.List;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.*;
import co.ue.edu.presupuesto.entities.AsignacionPorAreaEntitie;
import co.ue.edu.presupuesto.Service.AsignacionPorAreaService;

@RestController
@RequestMapping(value = "/api/asignacion-por-area", produces = MediaType.APPLICATION_JSON_VALUE)
public class AsignacionPorAreaController {
    private final AsignacionPorAreaService service;

    public AsignacionPorAreaController(AsignacionPorAreaService service) {
        this.service = service;
    }

    public record Entrada(@NotNull @Positive Long presupuestoId,
                          @NotNull @Positive Long areaId,
                          @NotNull @Min(0) @Max(10080) Integer minutosPrevistos) {
        AsignacionPorAreaEntitie entidad() {
            var datos = new AsignacionPorAreaEntitie();
            datos.setPresupuestoId(presupuestoId);
            datos.setAreaId(areaId);
            datos.setMinutosPrevistos(minutosPrevistos);
            return datos;
        }
    }

    @GetMapping
    public List<AsignacionPorAreaEntitie> listar(@RequestParam Long usId) {
        return service.listar(usId);
    }

    @GetMapping("/{id}")
    public AsignacionPorAreaEntitie buscar(@RequestParam Long usId, @PathVariable Long id) {
        return service.buscar(usId, id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AsignacionPorAreaEntitie> crear(@RequestParam Long usId, @Valid @RequestBody Entrada entrada) {
        var creado = service.crear(usId, entrada.entidad());
        var ubicacion = URI.create("/api/asignacion-por-area/" + creado.getAsignacionId() + "?usId=" + usId);
        return ResponseEntity.created(ubicacion).body(creado);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public AsignacionPorAreaEntitie actualizar(@RequestParam Long usId, @PathVariable Long id,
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
