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

import co.ue.edu.Entities.CategoriaEventoEntitie;
import co.ue.edu.Service.CategoriaEventoService;
import co.ue.edu.agenda.CategoriaEventoEntrada;
import jakarta.validation.Valid;

@RestController
public class CategoriaEventoController {

    private final CategoriaEventoService service;

    public CategoriaEventoController(CategoriaEventoService service) {
        this.service = service;
    }

    @GetMapping("categorias-evento")
    public ResponseEntity<List<CategoriaEventoEntitie>> listar(@RequestParam("usId") Long usId) {
        List<CategoriaEventoEntitie> categorias = service.listar(usId);
        HttpHeaders headers = new HttpHeaders();
        headers.add("size_categorias", String.valueOf(categorias.size()));
        return new ResponseEntity<>(categorias, headers, HttpStatus.OK);
    }

    @GetMapping("categoria-evento-id")
    public ResponseEntity<CategoriaEventoEntitie> buscar(@RequestParam("id") Long id,
            @RequestParam("usId") Long usId) {
        Optional<CategoriaEventoEntitie> categoria = service.buscar(id, usId);
        if (categoria.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(categoria.get(), HttpStatus.OK);
    }

    @PostMapping("categorias-evento")
    public ResponseEntity<CategoriaEventoEntitie> crear(@RequestParam("usId") Long usId,
            @Valid @RequestBody CategoriaEventoEntrada entrada) {
        CategoriaEventoEntitie categoria = service.crear(usId, entrada);
        return new ResponseEntity<>(categoria, HttpStatus.CREATED);
    }

    @PutMapping("categoria-evento")
    public ResponseEntity<Void> editar(@RequestParam("id") Long id,
            @RequestParam("usId") Long usId, @Valid @RequestBody CategoriaEventoEntrada entrada) {
        service.editar(id, usId, entrada);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @DeleteMapping("categoria-evento")
    public ResponseEntity<Void> eliminar(@RequestParam("id") Long id,
            @RequestParam("usId") Long usId) {
        service.eliminar(id, usId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
