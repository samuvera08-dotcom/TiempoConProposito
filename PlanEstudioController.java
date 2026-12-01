package co.edu.ue.controller;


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

import co.edu.ue.entities.PlanEstudio;
import co.edu.ue.service.PlanEstudioService;

@RestController
public class PlanEstudioController {
	//inyeccion
	@Autowired
	PlanEstudioService service;
	
	@GetMapping(value="planEstudio", produces = MediaType.APPLICATION_JSON_VALUE)
	//ResponseEntity mi cliente hace una petición  y m
	public ResponseEntity<List<PlanEstudio>> allPlanEstudio(){
		List<PlanEstudio> listPlanEstudio = service.getListPlanEstudio();
		HttpHeaders headers = new HttpHeaders();
		headers.add("size_planEstudio",String.valueOf(listPlanEstudio.size()));
		return new ResponseEntity<List<PlanEstudio>>(service.getListPlanEstudio(), HttpStatus.OK);
	}
	//buscar por id
	@GetMapping(value="planEstudio-id", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Optional<PlanEstudio>> getPlanEstudioById(@RequestParam("pId") long pId ){
	    return new ResponseEntity<Optional<PlanEstudio>>(service.getPlanEstudioById(pId), HttpStatus.OK);
	}
	//crear
	@PostMapping(value="planEstudio", produces = MediaType.APPLICATION_JSON_VALUE,
	                consumes = MediaType.APPLICATION_JSON_VALUE )//endpoint
	public ResponseEntity<?> postplanEstudio(@RequestBody PlanEstudio planEstudio){ //respondiendo algo, recibe el cuerpo retorna una lista, guarda crea y pasa el status 201
	    return new ResponseEntity<PlanEstudio>(service.savePlanEstudio(planEstudio), HttpStatus.CREATED);
	}


	//actualiza la información de departamento en el sistema
	@PutMapping(value="planEstudio", produces = MediaType.APPLICATION_JSON_VALUE,consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Void> putPlanEstudio(@RequestBody PlanEstudio planEstudio) {
	    if (service.updatePlanEstudio(planEstudio)!=null){
	        return new ResponseEntity<Void>(HttpStatus.ACCEPTED);
	    }else{
	        return new ResponseEntity<Void>(HttpStatus.CONFLICT);
	    }
	}
	//elimina un departamento del sistema según su id y retorna la lista actualizada
	@PutMapping(value="planEstudio-delete", produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<PlanEstudio>>deletePlanEstudio(@RequestParam("id") long id) {
		if (!service.removeById(id).equals(null)){
			return new ResponseEntity<List<PlanEstudio>>(service.getListPlanEstudio(),HttpStatus.ACCEPTED);
		}else{
			 return new ResponseEntity<List<PlanEstudio>>(service.getListPlanEstudio(),HttpStatus.CONFLICT);
	}
}
	
}
