package co.ue.edu.sesiones;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// @RestController: esta clase recibe peticiones del cliente
//@RequestMapping: la direccion base del Controller. 
@RestController

@RequestMapping("/api/sesion-estudio")
public class SesionEstudioController {

    // El Controller le pide todo al Service
    // private final: es del Controller y siempre sera el mismo Service
    private final SesionEstudioService service;

    // La inyeccion por Constructor
    public SesionEstudioController(SesionEstudioService service) {
        this.service = service;
    }

    
    // Devuelve todas las sesiones com lista
    @GetMapping
    public List<SesionEstudioEntitie> listar() {
        return service.listar();
    }

    
    // @PathVariable toma el numero de la direccion y lo guarda en la variable id
    //Pa verla
    @GetMapping("/{id}")
    public SesionEstudioEntitie ver(@PathVariable("id") Long id) {
        return service.ver(id);
    }

    
    // @RequestBody toma lo q se envio y lo convierte en un objeto SesionEstudioEntitie
    //Aca es pa crear una nueva sesion
    @PostMapping
    public ResponseEntity<SesionEstudioEntitie> crear(@RequestBody SesionEstudioEntitie s) {
       
        SesionEstudioEntitie creada = service.guardar(s);

        return ResponseEntity.created(URI.create("/api/sesion-estudio/" + creada.getSesId()))
                             .body(creada);
    }

    
    // Editar Una sesion existente
    @PutMapping("/{id}")
    public SesionEstudioEntitie editar(@PathVariable("id") Long id,
                                       @RequestBody SesionEstudioEntitie s) {
        s.setSesId(id);
        return service.actualizar(s);
    }

    // ELIMINAR con @DeleteMapping y @responseStatus nos dice si se pudo
    
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable("id") Long id) {
        service.eliminar(id);
    }
}
