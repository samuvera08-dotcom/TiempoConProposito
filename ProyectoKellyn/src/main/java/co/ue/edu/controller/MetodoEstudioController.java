package co.ue.edu.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.ue.edu.entities.MetodoEstudio;
import co.ue.edu.service.MetodoEstudioService;


@RestController
public class MetodoEstudioController {

    // Se inyecta el service (la clase, no la interfaz). 
    @Autowired
    MetodoEstudioService service;

    // Lista todos los metodos. Devuelve el total en el header "size_metodos".
    @GetMapping(value = "metodos", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<MetodoEstudio>> allMetodos() {
        List<MetodoEstudio> lista = service.getListEmployees();
        HttpHeaders headers = new HttpHeaders();
        headers.add("size_metodos", String.valueOf(lista.size()));
        return new ResponseEntity<List<MetodoEstudio>>(lista, headers, HttpStatus.OK);
    }

    // Busca un metodo por codigo: metodos-code?code=1 
    @GetMapping(value = "metodos-code", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Optional<MetodoEstudio>> getMetodoByCode(@RequestParam("code") long code) {
        return new ResponseEntity<Optional<MetodoEstudio>>(service.getEmployeeBycode(code), HttpStatus.OK);
    }

    // Crea un metodo. Si el nombre esta vacio o repetido, responde 400. 
    @PostMapping(value = "metodos", produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> postMetodo(@RequestBody MetodoEstudio metodo) {
        List<MetodoEstudio> lista = service.saveEmployee(metodo);
        if (lista == null) {
            return new ResponseEntity<Void>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<List<MetodoEstudio>>(lista, HttpStatus.CREATED);
    }

    // Actualiza un metodo. Si no existe, responde 409.
    @PutMapping(value = "metodo", produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> putMetodo(@RequestBody MetodoEstudio metodo) {
        if (service.updateEmployee(metodo) != null) {
            return new ResponseEntity<Void>(HttpStatus.ACCEPTED);
        }
        return new ResponseEntity<Void>(HttpStatus.CONFLICT);
    }

    // Elimina un metodo, Si no existe, responde 404. 
    @DeleteMapping(value = "metodo", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<MetodoEstudio>> deleteMetodo(@RequestParam("code") long code) {
        List<MetodoEstudio> lista = service.removeByCode(code);
        if (lista == null) {
            return new ResponseEntity<List<MetodoEstudio>>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<List<MetodoEstudio>>(lista, HttpStatus.OK);
    }
}