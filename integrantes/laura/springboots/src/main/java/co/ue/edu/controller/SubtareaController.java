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

import co.ue.edu.entities.Subtarea;
import co.ue.edu.service.SubtareaService;

@RestController
public class SubtareaController {
	@Autowired
	SubtareaService service;
	
	
    @GetMapping(value = "subtarea", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Subtarea>> allSubtarea(){
		List<Subtarea> listSubtarea = service.getListSubtarea();
		HttpHeaders headers = new HttpHeaders();
		headers.add("size_subtarea",String.valueOf(listSubtarea.size()));
		return new ResponseEntity<List<Subtarea>>(service.getListSubtarea(), HttpStatus.OK);
	}
	
    @GetMapping(value = "subtarea-id", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Optional<Subtarea>> getSubtareaById(@RequestParam("subtareaId") long subtareaId) {
        return new ResponseEntity<Optional<Subtarea>>(service.getSubtareaById(subtareaId),HttpStatus.OK);
    }
    
  //crear
  	@PostMapping(value="subtarea", produces = MediaType.APPLICATION_JSON_VALUE,
  	                consumes = MediaType.APPLICATION_JSON_VALUE )//endpoint
  	public ResponseEntity<?> postsubtarea(@RequestBody Subtarea subtarea){ //respondiendo algo, recibe el cuerpo retorna una lista, guarda crea y pasa el status 201
  	    return new ResponseEntity<Subtarea>(service.saveSubtarea(subtarea), HttpStatus.CREATED);
  	}
  //actualiza la información de departamento en el sistema
  	@PutMapping(value="subtarea", produces = MediaType.APPLICATION_JSON_VALUE,consumes = MediaType.APPLICATION_JSON_VALUE)
  	public ResponseEntity<Void> putSubtarea(@RequestBody Subtarea subtarea) {
  	    if (service.updateSubtarea(subtarea)!=null){
  	        return new ResponseEntity<Void>(HttpStatus.ACCEPTED);
  	    }else{
  	        return new ResponseEntity<Void>(HttpStatus.CONFLICT);
  	    }
  	}
  	//elimina un departamento del sistema según su id y retorna la lista actualizada
  	@PutMapping(value="subtarea-delete", produces = MediaType.APPLICATION_JSON_VALUE,
              consumes = MediaType.APPLICATION_JSON_VALUE)
  	public ResponseEntity<List<Subtarea>>deleteSubtarea(@RequestParam("id") long id) {
  		if (!service.removeById(id).equals(null)){
  			return new ResponseEntity<List<Subtarea>>(service.getListSubtarea(),HttpStatus.ACCEPTED);
  		}else{
  			 return new ResponseEntity<List<Subtarea>>(service.getListSubtarea(),HttpStatus.CONFLICT);
  		}
  	}


}
