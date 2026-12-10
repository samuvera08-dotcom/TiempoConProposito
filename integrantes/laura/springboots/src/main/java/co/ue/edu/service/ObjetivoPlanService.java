package co.ue.edu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.ue.edu.entities.ObjetivoPlan;
import co.ue.edu.entities.PlanEstudio;
import co.ue.edu.interfaces.ObjetivoPlanI;
import co.ue.edu.jpa.PlanEstudioJpa;


@Service
public class ObjetivoPlanService implements ObjetivoPlanI {
	//Inyeccion de dependencias
	@Autowired
	private ObjetivoPlanI repository ;
	
	@Autowired
	private PlanEstudioJpa PlanEstudioJpa;
			
	//inyeccion por constructor
	public ObjetivoPlanService(ObjetivoPlanI repository, co.ue.edu.jpa.PlanEstudioJpa planEstudioJpa) {
		
		this.repository = repository;
		PlanEstudioJpa = planEstudioJpa;
	}


	

	@Override
	public List<ObjetivoPlan> getListObjetivoPlan() {
		// TODO Auto-generated method stub
		return repository.getListObjetivoPlan();
	}






	@Override
	public ObjetivoPlan saveObjetivoPlan(ObjetivoPlan objetivoPlan) {
	    long pId = objetivoPlan.getPlanEstudio().getPId();
	    PlanEstudio plan = PlanEstudioJpa.findById(pId).orElseThrow(() -> new RuntimeException("No existe el plan " + pId));
	    objetivoPlan.setPlanEstudio(plan);
	    return repository.saveObjetivoPlan(objetivoPlan);
	}

	@Override
	public ObjetivoPlan updateObjetivoPlan(ObjetivoPlan objetivoPlan) {//logica de negocio, buscar que esxista para poderlo modifciar
		if(repository.getObjetivoPlanById(objetivoPlan.getObjetivoId())!=null) {
			return repository.updateObjetivoPlan(objetivoPlan);
		}
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<ObjetivoPlan> getObjetivoPlanById(long objetivoId) {//buscar por id
		// TODO Auto-generated method stub
		return repository.getObjetivoPlanById(objetivoId);
	}
	//eliminar- logica de negocio

	@Override
	public List<ObjetivoPlan> removeById(long objetivoId) {
		if((repository.getObjetivoPlanById(objetivoId))!=null) {//condicion pa ver que si exista
			return repository.removeById(objetivoId);
			
		}return null;
	}

}
