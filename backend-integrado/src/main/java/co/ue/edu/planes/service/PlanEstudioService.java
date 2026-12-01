package co.ue.edu.planes.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.ue.edu.planes.entities.PlanEstudio;
import co.ue.edu.planes.interfaces.PlanEstudioI;
import co.ue.edu.planes.repository.PlanEstudioRepository;

@Service

public class PlanEstudioService implements PlanEstudioI {
	//inyeccion del repository por constructor 
	@Autowired
	private PlanEstudioRepository repository;
	

	public PlanEstudioService(PlanEstudioRepository repository) {
		this.repository = repository;
	}

	//listar
	@Override
	public List<PlanEstudio> getListPlanEstudio() {
		// TODO Auto-generated method stub
		return repository.getListPlanEstudio();
	}

	@Override
	public PlanEstudio savePlanEstudio(PlanEstudio planEstudio) {
		//logica de negocio, buscar que el plan de estudio no este registrado o si esta nulo
		try {
			if(repository.getPlanEstudioById(planEstudio.getPId()).isEmpty() || (repository.getPlanEstudioById(planEstudio.getPId())==null)) {
				return repository.savePlanEstudio(planEstudio);
			}return null;
			
		}catch(Exception e) {
			
		}
		return null;
	}

	@Override
	public PlanEstudio updatePlanEstudio(PlanEstudio planEstudio) {
		
		if(repository.getPlanEstudioById(planEstudio.getPId())!=null) { //buscar que el empleado si exista para poder actualizarlo
			return repository.updatePlanEstudio(planEstudio);
		}
		// TODO Auto-generated method stub
		return null;
	}
	
	//busqueda por id
	@Override
	public Optional<PlanEstudio> getPlanEstudioById(long pId) {
		// TODO Auto-generated method stub
		return repository.getPlanEstudioById(pId);
	}
	//dar de baja 

	@Override
	public List<PlanEstudio> removeById(long pId) {
		if((repository.getPlanEstudioById(pId))!=null) {//condicion pa ver que si exista
			return repository.removeById(pId);
			
		}return null;
	}

}

