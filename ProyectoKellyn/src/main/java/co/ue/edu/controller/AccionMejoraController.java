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

import co.ue.edu.entities.AccionMejora;
import co.ue.edu.service.AccionMejoraService;


@RestController
public class AccionMejoraController {

    // Se inyecta el service 
    @Autowired
    AccionMejoraService service;

    //Lista todas las acciones. Devuelve el total en el header "size_acciones". 
    
    @GetMapping(value = "acciones", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<AccionMejora>> allAcciones() {
        List<AccionMejora> lista = service.getListEmployees();
        HttpHeaders headers = new HttpHeaders();
        headers.add("size_acciones", String.valueOf(lista.size()));
        return new ResponseEntity<List<AccionMejora>>(lista, headers, HttpStatus.OK);
    }

    //Busca una accion por codigo
    @GetMapping(value = "acciones-code", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Optional<AccionMejora>> getAccionByCode(@RequestParam("code") long code) {
        return new ResponseEntity<Optional<AccionMejora>>(service.getEmployeeBycode(code), HttpStatus.OK);
    }

    // Crea una accion. Si no cumple la regla del service, responde 400. *
    @PostMapping(value = "acciones", produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> postAccion(@RequestBody AccionMejora accion) {
        List<AccionMejora> lista = service.saveEmployee(accion);
        if (lista == null) {
            return new ResponseEntity<Void>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<List<AccionMejora>>(lista, HttpStatus.CREATED);
    }

    // Actualiza una accion. Si no existe, responde 409. 
    @PutMapping(value = "accion", produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> putAccion(@RequestBody AccionMejora accion) {
        if (service.updateEmployee(accion) != null) {
            return new ResponseEntity<Void>(HttpStatus.ACCEPTED);
        }
        return new ResponseEntity<Void>(HttpStatus.CONFLICT);
    }

    // Da de baja una accion: accion?code=1. Si no existe, responde 404. 
    @DeleteMapping(value = "accion", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<AccionMejora>> deleteAccion(@RequestParam("code") long code) {
        List<AccionMejora> lista = service.removeByCode(code);
        if (lista == null) {
            return new ResponseEntity<List<AccionMejora>>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<List<AccionMejora>>(lista, HttpStatus.OK);
    }
}