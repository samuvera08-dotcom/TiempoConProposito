package co.ue.edu.presupuesto.Controller;

import java.net.URI;
import java.util.List;
import java.time.LocalDate;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.*;
import co.ue.edu.presupuesto.entities.PresupuestoSemanalEntitie;
import co.ue.edu.presupuesto.Service.PresupuestoSemanalService;

@RestController
@RequestMapping(value = "/api/presupuesto-semanal", produces = MediaType.APPLICATION_JSON_VALUE)
public class PresupuestoSemanalController {
    private final PresupuestoSemanalService service;

    public PresupuestoSemanalController(PresupuestoSemanalService service) {
        this.service = service;
    }

    public record Entrada(@NotNull LocalDate semanaInicio,
                          @NotNull @Min(0) @Max(10080) Integer minutosDisponibles) {
        PresupuestoSemanalEntitie entidad() {
            var datos = new PresupuestoSemanalEntitie();
            datos.setSemanaInicio(semanaInicio);
            datos.setMinutosDisponibles(minutosDisponibles);
            return datos;
        }
    }

    @GetMapping
    public List<PresupuestoSemanalEntitie> listar(@RequestParam Long usId) {
        return service.listar(usId);
    }

    @GetMapping("/{id}")
    public PresupuestoSemanalEntitie buscar(@RequestParam Long usId, @PathVariable Long id) {
        return service.buscar(usId, id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PresupuestoSemanalEntitie> crear(@RequestParam Long usId, @Valid @RequestBody Entrada entrada) {
        var creado = service.crear(usId, entrada.entidad());
        var ubicacion = URI.create("/api/presupuesto-semanal/" + creado.getPresupuestoId() + "?usId=" + usId);
        return ResponseEntity.created(ubicacion).body(creado);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public PresupuestoSemanalEntitie actualizar(@RequestParam Long usId, @PathVariable Long id,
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
