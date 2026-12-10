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

import co.ue.edu.entities.Interrupcion;
import co.ue.edu.service.InterrupcionService;


@RestController
public class InterrupcionController {

    //Se inyecta la clase service
    @Autowired
    InterrupcionService service;

    // Lista todas las interrupciones. Devuelve el total en el header "size_interrupciones".
    @GetMapping(value = "interrupciones", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Interrupcion>> allInterrupciones() {
        List<Interrupcion> lista = service.getListEmployees();
        HttpHeaders headers = new HttpHeaders();
        headers.add("size_interrupciones", String.valueOf(lista.size()));
        return new ResponseEntity<List<Interrupcion>>(lista, headers, HttpStatus.OK);
    }

    // Busca una interrupcion por codigo: interrupciones-code?code=1 
    @GetMapping(value = "interrupciones-code", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Optional<Interrupcion>> getInterrupcionByCode(@RequestParam("code") long code) {
        return new ResponseEntity<Optional<Interrupcion>>(service.getEmployeeBycode(code), HttpStatus.OK);
    }

    // Crea una interrupcion. Si no cumple la regla del service minutos > 0, responde 400. 
    @PostMapping(value = "interrupciones", produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> postInterrupcion(@RequestBody Interrupcion interrupcion) {
        List<Interrupcion> lista = service.saveEmployee(interrupcion);
        if (lista == null) {
            return new ResponseEntity<Void>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<List<Interrupcion>>(lista, HttpStatus.CREATED);
    }

    // Actualiza una interrupcion. Si no existe, responde 409. 
    @PutMapping(value = "interrupcion", produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> putInterrupcion(@RequestBody Interrupcion interrupcion) {
        if (service.updateEmployee(interrupcion) != null) {
            return new ResponseEntity<Void>(HttpStatus.ACCEPTED);
        }
        return new ResponseEntity<Void>(HttpStatus.CONFLICT);
    }

    // Elimina una interrupcion, Si no existe, responde 404. 
    @DeleteMapping(value = "interrupcion", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Interrupcion>> deleteInterrupcion(@RequestParam("code") long code) {
        List<Interrupcion> lista = service.removeByCode(code);
        if (lista == null) {
            return new ResponseEntity<List<Interrupcion>>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<List<Interrupcion>>(lista, HttpStatus.OK);
    }
}