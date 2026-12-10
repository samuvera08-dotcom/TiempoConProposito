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

import co.ue.edu.entities.RevisionSemanal;
import co.ue.edu.service.RevisionSemanalService;


@RestController
public class RevisionSemanalController {

    // Se inyecta el service  
    @Autowired
    RevisionSemanalService service;

    // Lista todas las revisiones. Devuelve el total en el header "size_revisiones". 
    @GetMapping(value = "revisiones", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<RevisionSemanal>> allRevisiones() {
        List<RevisionSemanal> lista = service.getListEmployees();
        HttpHeaders headers = new HttpHeaders();
        headers.add("size_revisiones", String.valueOf(lista.size()));
        return new ResponseEntity<List<RevisionSemanal>>(lista, headers, HttpStatus.OK);
    }

    // Busca una revision por codigo: revisiones-code?code=1 
    @GetMapping(value = "revisiones-code", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Optional<RevisionSemanal>> getRevisionByCode(@RequestParam("code") long code) {
        return new ResponseEntity<Optional<RevisionSemanal>>(service.getEmployeeBycode(code), HttpStatus.OK);
    }

    // Crea una revision. Si semanaInicio es nula, responde 400. 
    @PostMapping(value = "revisiones", produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> postRevision(@RequestBody RevisionSemanal revision) {
        List<RevisionSemanal> lista = service.saveEmployee(revision);
        if (lista == null) {
            return new ResponseEntity<Void>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<List<RevisionSemanal>>(lista, HttpStatus.CREATED);
    }

    // Actualiza una revision. Si no existe, responde 409. 
    @PutMapping(value = "revision", produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> putRevision(@RequestBody RevisionSemanal revision) {
        if (service.updateEmployee(revision) != null) {
            return new ResponseEntity<Void>(HttpStatus.ACCEPTED);
        }
        return new ResponseEntity<Void>(HttpStatus.CONFLICT);
    }

    // Elimina una revision solo si no tiene acciones. Si no existe, responde 404. 
    @DeleteMapping(value = "revision", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<RevisionSemanal>> deleteRevision(@RequestParam("code") long code) {
        List<RevisionSemanal> lista = service.removeByCode(code);
        if (lista == null) {
            return new ResponseEntity<List<RevisionSemanal>>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<List<RevisionSemanal>>(lista, HttpStatus.OK);
    }
}