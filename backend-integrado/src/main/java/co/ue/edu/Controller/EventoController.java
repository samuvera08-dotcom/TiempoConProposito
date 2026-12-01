package co.ue.edu.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.ue.edu.Entities.EventoEntitie;
import co.ue.edu.Service.EventoService;
import co.ue.edu.agenda.EventoEntrada;

// Indicamos que esta clase se encarga de recibir las peticiones HTTP
@RestController
public class EventoController {

    // Inyectamos el service para poder utilizar sus metodos
    @Autowired
    EventoService service;

    // Peticion GET para consultar todos los eventos de un usuario
    @GetMapping(value = "eventos",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<EventoEntitie>> allEventos(
            @RequestParam("usId") Long usId) {

        // Obtenemos la lista de eventos del usuario
        List<EventoEntitie> lista = service.listar(usId);

        // Agregamos la cantidad de eventos a la cabecera
        HttpHeaders headers = new HttpHeaders();
        headers.add("size_eventos", String.valueOf(lista.size()));

        // Retornamos la lista con un estado 200
        return new ResponseEntity<List<EventoEntitie>>(
                lista, headers, HttpStatus.OK);
    }

    // Peticion GET para buscar un evento por su id
    @GetMapping(value = "evento-id",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Optional<EventoEntitie>> getEventoById(
            @RequestParam("id") Long id,
            @RequestParam("usId") Long usId) {

        // Recibimos los identificadores desde la URL
        // y buscamos el evento mediante el service
        Optional<EventoEntitie> evento = service.buscar(id, usId);

        // Verificamos si el evento existe
        if (evento.isPresent()) {

            return new ResponseEntity<Optional<EventoEntitie>>(
                    evento, HttpStatus.OK);

        } else {

            // Retornamos un error 404 si no encontramos el evento
            return new ResponseEntity<Optional<EventoEntitie>>(
                    HttpStatus.NOT_FOUND);
        }
    }

    // Peticion POST para crear un nuevo evento
    @PostMapping(value = "eventos",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> postEvento(
            @RequestParam("usId") Long usId,
            @RequestBody EventoEntrada entrada) {

        // Recibimos los datos en formato JSON
        // y los enviamos al service para crear el evento
        EventoEntitie resultado = service.crear(usId, entrada);

        // Comprobamos que el resultado no sea nulo
        if (resultado != null) {

            // Retornamos un estado 201 si se creo correctamente
            return new ResponseEntity<>(resultado,
                    HttpStatus.CREATED);

        } else {

            // Retornamos un error 409 si el resultado es nulo
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    // Peticion PUT para actualizar un evento existente
    @PutMapping(value = "evento",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> putEvento(
            @RequestParam("id") Long id,
            @RequestParam("usId") Long usId,
            @RequestBody EventoEntrada entrada) {

        // Enviamos los identificadores y los nuevos datos al service
        if (service.editar(id, usId, entrada) != null) {

            // Retornamos un estado 202 si se realizo la actualizacion
            return new ResponseEntity<Void>(
                    HttpStatus.ACCEPTED);

        } else {

            // Retornamos un error 409 si el resultado es nulo
            return new ResponseEntity<Void>(
                    HttpStatus.CONFLICT);
        }
    }

    // Peticion DELETE para eliminar un evento
    @DeleteMapping(value = "evento")
    public ResponseEntity<Void> deleteEvento(
            @RequestParam("id") Long id,
            @RequestParam("usId") Long usId) {

        // Llamamos al metodo eliminar del service
        service.eliminar(id, usId);

        // Retornamos un estado 204 si se elimino correctamente
        return new ResponseEntity<Void>(
                HttpStatus.NO_CONTENT);
    }
}
