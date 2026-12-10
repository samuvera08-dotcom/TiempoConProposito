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

import co.ue.edu.entities.SesionEstudio;
import co.ue.edu.service.SesionEstudioService;


@RestController
public class SesionEstudioController {

    // Se inyecta el service (la clase, no la interfaz). 
    @Autowired
    SesionEstudioService service;

    // Lista todas las sesiones. 
    @GetMapping(value = "sesiones", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<SesionEstudio>> allSesiones() {
        List<SesionEstudio> lista = service.getListEmployees();
        HttpHeaders headers = new HttpHeaders();
        headers.add("size_sesiones", String.valueOf(lista.size()));
        return new ResponseEntity<List<SesionEstudio>>(lista, headers, HttpStatus.OK);
    }

    // Busca una sesion por codigo
    @GetMapping(value = "sesiones-code", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Optional<SesionEstudio>> getSesionByCode(@RequestParam("code") long code) {
        return new ResponseEntity<Optional<SesionEstudio>>(service.getEmployeeBycode(code), HttpStatus.OK);
    }

    // Crea una sesion. Si el tema esta vacio, responde 400. 
    @PostMapping(value = "sesiones", produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> postSesion(@RequestBody SesionEstudio sesion) {
        List<SesionEstudio> lista = service.saveEmployee(sesion);
        if (lista == null) {
            return new ResponseEntity<Void>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<List<SesionEstudio>>(lista, HttpStatus.CREATED);
    }

    // Actualiza una sesion. Si no existe, responde 409.
    @PutMapping(value = "sesion", produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> putSesion(@RequestBody SesionEstudio sesion) {
        if (service.updateEmployee(sesion) != null) {
            return new ResponseEntity<Void>(HttpStatus.ACCEPTED);
        }
        return new ResponseEntity<Void>(HttpStatus.CONFLICT);
    }

    // Da de baja una sesion. Si no existe, responde 404.
    @DeleteMapping(value = "sesion", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<SesionEstudio>> deleteSesion(@RequestParam("code") long code) {
        List<SesionEstudio> lista = service.removeByCode(code);
        if (lista == null) {
            return new ResponseEntity<List<SesionEstudio>>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<List<SesionEstudio>>(lista, HttpStatus.OK);
    }
}