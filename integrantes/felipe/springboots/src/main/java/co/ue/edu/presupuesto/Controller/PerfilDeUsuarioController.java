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
import co.ue.edu.presupuesto.entities.PerfilDeUsuarioEntitie;
import co.ue.edu.presupuesto.Service.PerfilDeUsuarioService;

@RestController
@RequestMapping(value = "/api/perfil-de-usuario", produces = MediaType.APPLICATION_JSON_VALUE)
public class PerfilDeUsuarioController {
    private final PerfilDeUsuarioService service;

    public PerfilDeUsuarioController(PerfilDeUsuarioService service) {
        this.service = service;
    }

    public record Entrada(@NotBlank @Size(max = 100) String nombre,
                          @NotBlank @Size(max = 100) String apellido) {
        PerfilDeUsuarioEntitie entidad() {
            var datos = new PerfilDeUsuarioEntitie();
            datos.setNombre(nombre.strip());
            datos.setApellido(apellido.strip());
            return datos;
        }
    }

    @GetMapping
    public List<PerfilDeUsuarioEntitie> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public PerfilDeUsuarioEntitie buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PerfilDeUsuarioEntitie> crear(@Valid @RequestBody Entrada entrada) {
        var creado = service.crear(entrada.entidad());
        var ubicacion = URI.create("/api/perfil-de-usuario/" + creado.getUsId());
        return ResponseEntity.created(ubicacion).body(creado);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public PerfilDeUsuarioEntitie actualizar(@PathVariable Long id,
            @Valid @RequestBody Entrada entrada) {
        return service.actualizar(id, entrada.entidad());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail conflicto() {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                "El registro está duplicado o tiene datos relacionados.");
    }
}
