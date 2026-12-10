package co.ue.edu.controller;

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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.ue.edu.entities.Entregable;

import co.ue.edu.service.EntregableService;

@RestController
public class EntregableController {
	@Autowired
	EntregableService service;
	@GetMapping(value="entregable", produces = MediaType.APPLICATION_JSON_VALUE)
	//ResponseEntity mi cliente hace una petición  
	public ResponseEntity<List<Entregable>> allEntregable(){
		List<Entregable> listEntregable = service.getListEntregable();
		HttpHeaders headers = new HttpHeaders();
		headers.add("size_entregable",String.valueOf(listEntregable.size()));
		return new ResponseEntity<List<Entregable>>(service.getListEntregable(), HttpStatus.OK);
	}
	//BUSCAR PR ID 
	@GetMapping(value="entregable-id", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Optional<Entregable>> getEntregableById(@RequestParam("entregableId") long entregableId ){
	    return new ResponseEntity<Optional<Entregable>>(service.getEntregableById(entregableId), HttpStatus.OK);
	}
	//crear
	@PostMapping(value="entregable", produces = MediaType.APPLICATION_JSON_VALUE,
	                consumes = MediaType.APPLICATION_JSON_VALUE )//endpoint
	public ResponseEntity<?> postentregable(@RequestBody Entregable entregable){ //respondiendo algo, recibe el cuerpo retorna una lista, guarda crea y pasa el status 201
	    return new ResponseEntity<Entregable>(service.saveEntregable(entregable), HttpStatus.CREATED);
	}


	//actualiza la información de departamento en el sistema
	@PutMapping(value="entregable", produces = MediaType.APPLICATION_JSON_VALUE,consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Void> putEntregable(@RequestBody Entregable entregable) {
	    if (service.updateEntregable(entregable)!=null){
	        return new ResponseEntity<Void>(HttpStatus.ACCEPTED);
	    }else{
	        return new ResponseEntity<Void>(HttpStatus.CONFLICT);
	    }
	}
	//elimina un departamento del sistema según su id y retorna la lista actualizada
	@PutMapping(value="entregable-delete", produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Entregable>>deleteEntregable(@RequestParam("id") long id) {
		if (!service.removeById(id).equals(null)){
			return new ResponseEntity<List<Entregable>>(service.getListEntregable(),HttpStatus.ACCEPTED);
		}else{
			 return new ResponseEntity<List<Entregable>>(service.getListEntregable(),HttpStatus.CONFLICT);
		}
	}
}
