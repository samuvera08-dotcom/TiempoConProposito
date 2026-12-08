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

import co.ue.edu.Entities.LugarEstudioEntitie;
import co.ue.edu.Service.LugarEstudioService;
import co.ue.edu.agenda.LugarEstudioEntrada;
import jakarta.validation.Valid;

@RestController
public class LugarEstudioController {

    private final LugarEstudioService service;

    public LugarEstudioController(LugarEstudioService service) {
        this.service = service;
    }

    @GetMapping("lugares-estudio")
    public ResponseEntity<List<LugarEstudioEntitie>> listar(@RequestParam("usId") Long usId) {
        List<LugarEstudioEntitie> lugares = service.listar(usId);
        HttpHeaders headers = new HttpHeaders();
        headers.add("size_lugares", String.valueOf(lugares.size()));
        return new ResponseEntity<>(lugares, headers, HttpStatus.OK);
    }

    @GetMapping("lugar-estudio-id")
    public ResponseEntity<LugarEstudioEntitie> buscar(@RequestParam("id") Long id,
            @RequestParam("usId") Long usId) {
        Optional<LugarEstudioEntitie> lugar = service.buscar(id, usId);
        if (lugar.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(lugar.get(), HttpStatus.OK);
    }

    @PostMapping("lugares-estudio")
    public ResponseEntity<LugarEstudioEntitie> crear(@RequestParam("usId") Long usId,
            @Valid @RequestBody LugarEstudioEntrada entrada) {
        LugarEstudioEntitie lugar = service.crear(usId, entrada);
        return new ResponseEntity<>(lugar, HttpStatus.CREATED);
    }

    @PutMapping("lugar-estudio")
    public ResponseEntity<Void> editar(@RequestParam("id") Long id,
            @RequestParam("usId") Long usId, @Valid @RequestBody LugarEstudioEntrada entrada) {
        service.editar(id, usId, entrada);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @DeleteMapping("lugar-estudio")
    public ResponseEntity<Void> eliminar(@RequestParam("id") Long id,
            @RequestParam("usId") Long usId) {
        service.eliminar(id, usId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
