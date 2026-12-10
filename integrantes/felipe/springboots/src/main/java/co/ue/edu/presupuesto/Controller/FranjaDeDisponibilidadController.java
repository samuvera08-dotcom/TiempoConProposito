package co.ue.edu.presupuesto.Controller;

import java.net.URI;
import java.util.List;
import java.time.LocalTime;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.*;
import co.ue.edu.presupuesto.entities.FranjaDeDisponibilidadEntitie;
import co.ue.edu.presupuesto.Service.FranjaDeDisponibilidadService;

@RestController
@RequestMapping(value = "/api/franja-de-disponibilidad", produces = MediaType.APPLICATION_JSON_VALUE)
public class FranjaDeDisponibilidadController {
    private final FranjaDeDisponibilidadService service;

    public FranjaDeDisponibilidadController(FranjaDeDisponibilidadService service) {
        this.service = service;
    }

    public record Entrada(@NotNull @Min(1) @Max(7) Integer diaSemana,
                          @NotNull LocalTime horaInicio,
                          @NotNull LocalTime horaFin) {
        FranjaDeDisponibilidadEntitie entidad() {
            var datos = new FranjaDeDisponibilidadEntitie();
            datos.setDiaSemana(diaSemana);
            datos.setHoraInicio(horaInicio);
            datos.setHoraFin(horaFin);
            return datos;
        }
    }

    @GetMapping
    public List<FranjaDeDisponibilidadEntitie> listar(@RequestParam Long usId) {
        return service.listar(usId);
    }

    @GetMapping("/{id}")
    public FranjaDeDisponibilidadEntitie buscar(@RequestParam Long usId, @PathVariable Long id) {
        return service.buscar(usId, id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<FranjaDeDisponibilidadEntitie> crear(@RequestParam Long usId, @Valid @RequestBody Entrada entrada) {
        var creado = service.crear(usId, entrada.entidad());
        var ubicacion = URI.create("/api/franja-de-disponibilidad/" + creado.getFranjaId() + "?usId=" + usId);
        return ResponseEntity.created(ubicacion).body(creado);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public FranjaDeDisponibilidadEntitie actualizar(@RequestParam Long usId, @PathVariable Long id,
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
