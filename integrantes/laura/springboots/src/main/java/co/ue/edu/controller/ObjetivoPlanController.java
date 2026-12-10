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

import co.ue.edu.entities.ObjetivoPlan;
import co.ue.edu.service.ObjetivoPlanService;

@RestController
public class ObjetivoPlanController {
	//inyección 
	@Autowired
	ObjetivoPlanService service;
	@GetMapping(value="objetivoPlan", produces = MediaType.APPLICATION_JSON_VALUE)
	//ResponseEntity mi cliente hace una petición  
	public ResponseEntity<List<ObjetivoPlan>> allObjetivoPlan(){
		List<ObjetivoPlan> listObjetivoPlan = service.getListObjetivoPlan();
		HttpHeaders headers = new HttpHeaders();
		headers.add("size_objetivoPlan",String.valueOf(listObjetivoPlan.size()));
		return new ResponseEntity<List<ObjetivoPlan>>(service.getListObjetivoPlan(), HttpStatus.OK);
	}
	//BUSCAR PR ID 
	@GetMapping(value="objetivoPlan-id", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Optional<ObjetivoPlan>> getObjetivoPlanById(@RequestParam("objetivoId") long objetivoId ){
	    return new ResponseEntity<Optional<ObjetivoPlan>>(service.getObjetivoPlanById(objetivoId), HttpStatus.OK);
	}
	//crear
	@PostMapping(value="objetivoPlan", produces = MediaType.APPLICATION_JSON_VALUE,
	                consumes = MediaType.APPLICATION_JSON_VALUE )//endpoint
	public ResponseEntity<?> postobjetivoPlan(@RequestBody ObjetivoPlan objetivoPlan){ //respondiendo algo, recibe el cuerpo retorna una lista, guarda crea y pasa el status 201
	    return new ResponseEntity<ObjetivoPlan>(service.saveObjetivoPlan(objetivoPlan), HttpStatus.CREATED);
	}


	//actualiza la información de departamento en el sistema
	@PutMapping(value="objetivoPlan", produces = MediaType.APPLICATION_JSON_VALUE,consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Void> putObjetivoPlan(@RequestBody ObjetivoPlan objetivoPlan) {
	    if (service.updateObjetivoPlan(objetivoPlan)!=null){
	        return new ResponseEntity<Void>(HttpStatus.ACCEPTED);
	    }else{
	        return new ResponseEntity<Void>(HttpStatus.CONFLICT);
	    }
	}
	//elimina un departamento del sistema según su id y retorna la lista actualizada
	@PutMapping(value="objetivoPlan-delete", produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<ObjetivoPlan>>deleteObjetivoPlan(@RequestParam("id") long id) {
		if (!service.removeById(id).equals(null)){
			return new ResponseEntity<List<ObjetivoPlan>>(service.getListObjetivoPlan(),HttpStatus.ACCEPTED);
		}else{
			 return new ResponseEntity<List<ObjetivoPlan>>(service.getListObjetivoPlan(),HttpStatus.CONFLICT);
		}
	}
}

