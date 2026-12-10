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

import co.ue.edu.entities.Tarea;
import co.ue.edu.service.TareaService;

@RestController
public class TareaController {
	@Autowired
	TareaService service;
	
	@GetMapping(value="tarea", produces = MediaType.APPLICATION_JSON_VALUE)
	//ResponseEntity mi cliente hace una petición  
	public ResponseEntity<List<Tarea>> allTarea(){
		List<Tarea> listTarea = service.getListTarea();
		HttpHeaders headers = new HttpHeaders();
		headers.add("size_tarea",String.valueOf(listTarea.size()));
		return new ResponseEntity<List<Tarea>>(service.getListTarea(), HttpStatus.OK);
	}
	
	//BUSCAR PR ID 
		@GetMapping(value="tarea-id", produces = MediaType.APPLICATION_JSON_VALUE)
		public ResponseEntity<Optional<Tarea>> getTareaById(@RequestParam("tareaId") long tareaId ){
		    return new ResponseEntity<Optional<Tarea>>(service.getTareaById(tareaId), HttpStatus.OK);
		}
		
		//crear
		@PostMapping(value="tarea", produces = MediaType.APPLICATION_JSON_VALUE,
		                consumes = MediaType.APPLICATION_JSON_VALUE )//endpoint
		public ResponseEntity<?> postTarea(@RequestBody Tarea tarea){ //respondiendo algo, recibe el cuerpo retorna una lista, guarda crea y pasa el status 201
		    return new ResponseEntity<Tarea>(service.saveTarea(tarea), HttpStatus.CREATED);
		}
		//actualiza la información de departamento en el sistema
		@PutMapping(value="tarea", produces = MediaType.APPLICATION_JSON_VALUE,consumes = MediaType.APPLICATION_JSON_VALUE)
		public ResponseEntity<Void> putTarea(@RequestBody Tarea tarea) {
		    if (service.updateTarea(tarea)!=null){
		        return new ResponseEntity<Void>(HttpStatus.ACCEPTED);
		    }else{
		        return new ResponseEntity<Void>(HttpStatus.CONFLICT);
		    }
		}
		//elimina un departamento del sistema según su id y retorna la lista actualizada
		
		@PutMapping(value="tarea-delete", produces = MediaType.APPLICATION_JSON_VALUE,
	            consumes = MediaType.APPLICATION_JSON_VALUE)
		public ResponseEntity<List<Tarea>>deleteTarea(@RequestParam("id") long id) {
			if (!service.removeById(id).equals(null)){
				return new ResponseEntity<List<Tarea>>(service.getListTarea(),HttpStatus.ACCEPTED);
			}else{
				 return new ResponseEntity<List<Tarea>>(service.getListTarea(),HttpStatus.CONFLICT);
			}
		}

}
