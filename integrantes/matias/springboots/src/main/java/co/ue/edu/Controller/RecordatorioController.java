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

import co.ue.edu.Entities.RecordatorioEntitie;
import co.ue.edu.Service.RecordatorioService;
import co.ue.edu.agenda.RecordatorioEntrada;
import jakarta.validation.Valid;

@RestController
public class RecordatorioController {

    private final RecordatorioService service;

    public RecordatorioController(RecordatorioService service) {
        this.service = service;
    }

    @GetMapping("recordatorios")
    public ResponseEntity<List<RecordatorioEntitie>> listar(@RequestParam("usId") Long usId) {
        List<RecordatorioEntitie> recordatorios = service.listar(usId);
        HttpHeaders headers = new HttpHeaders();
        headers.add("size_recordatorios", String.valueOf(recordatorios.size()));
        return new ResponseEntity<>(recordatorios, headers, HttpStatus.OK);
    }

    @GetMapping("recordatorio-id")
    public ResponseEntity<RecordatorioEntitie> buscar(@RequestParam("id") Long id,
            @RequestParam("usId") Long usId) {
        Optional<RecordatorioEntitie> recordatorio = service.buscar(id, usId);
        if (recordatorio.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(recordatorio.get(), HttpStatus.OK);
    }

    @PostMapping("recordatorios")
    public ResponseEntity<RecordatorioEntitie> crear(@RequestParam("usId") Long usId,
            @Valid @RequestBody RecordatorioEntrada entrada) {
        RecordatorioEntitie recordatorio = service.crear(usId, entrada);
        return new ResponseEntity<>(recordatorio, HttpStatus.CREATED);
    }

    @PutMapping("recordatorio")
    public ResponseEntity<Void> editar(@RequestParam("id") Long id,
            @RequestParam("usId") Long usId, @Valid @RequestBody RecordatorioEntrada entrada) {
        service.editar(id, usId, entrada);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @DeleteMapping("recordatorio")
    public ResponseEntity<Void> eliminar(@RequestParam("id") Long id,
            @RequestParam("usId") Long usId) {
        service.eliminar(id, usId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
