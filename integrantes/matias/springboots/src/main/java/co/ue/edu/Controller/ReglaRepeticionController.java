package co.ue.edu.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.ue.edu.Entities.ReglaRepeticionEntitie;
import co.ue.edu.Service.ReglaRepeticionService;
import co.ue.edu.agenda.ReglaRepeticionEntrada;
import jakarta.validation.Valid;

@RestController
public class ReglaRepeticionController {

    private final ReglaRepeticionService service;

    public ReglaRepeticionController(ReglaRepeticionService service) {
        this.service = service;
    }

    @GetMapping("reglas-repeticion")
    public ResponseEntity<List<ReglaRepeticionEntitie>> listar(@RequestParam("usId") Long usId) {
        List<ReglaRepeticionEntitie> reglas = service.listar(usId);
        HttpHeaders headers = new HttpHeaders();
        headers.add("size_reglas", String.valueOf(reglas.size()));
        return new ResponseEntity<>(reglas, headers, HttpStatus.OK);
    }

    @GetMapping("regla-repeticion-id")
    public ResponseEntity<ReglaRepeticionEntitie> buscar(@RequestParam("id") Long id,
            @RequestParam("usId") Long usId) {
        Optional<ReglaRepeticionEntitie> regla = service.buscar(id, usId);
        return ResponseEntity.of(regla);
    }

    @PostMapping("reglas-repeticion")
    public ResponseEntity<ReglaRepeticionEntitie> crear(@RequestParam("usId") Long usId,
            @Valid @RequestBody ReglaRepeticionEntrada entrada) {
        ReglaRepeticionEntitie regla = service.crear(usId, entrada);
        return new ResponseEntity<>(regla, HttpStatus.CREATED);
    }

    @PutMapping("regla-repeticion")
    public ResponseEntity<Void> editar(@RequestParam("id") Long id,
            @RequestParam("usId") Long usId, @Valid @RequestBody ReglaRepeticionEntrada entrada) {
        service.editar(id, usId, entrada);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @DeleteMapping("regla-repeticion")
    public ResponseEntity<Void> eliminar(@RequestParam("id") Long id, @RequestParam("usId") Long usId) {
        service.eliminar(id, usId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
