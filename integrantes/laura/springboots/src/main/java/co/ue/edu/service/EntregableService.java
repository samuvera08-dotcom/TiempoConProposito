package co.ue.edu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.ue.edu.entities.Entregable;
import co.ue.edu.entities.PlanEstudio;
import co.ue.edu.interfaces.EntregableI;
import co.ue.edu.jpa.PlanEstudioJpa;

@Service
public class EntregableService implements EntregableI {
	@Autowired
	//inyeccion de dependencias
	private EntregableI repository;
	
	@Autowired
	private PlanEstudioJpa PlanEstudioJpa;
	
	//inyeccion por constructor

	public EntregableService(EntregableI repository, co.ue.edu.jpa.PlanEstudioJpa planEstudioJpa) {
		
		this.repository = repository;
		PlanEstudioJpa = planEstudioJpa;
	}

	@Override
	public List<Entregable> getListEntregable() {
		// TODO Auto-generated method stub
		return repository.getListEntregable();
	}

	@Override
	public Entregable saveEntregable(Entregable entregable) {
		long pId = entregable.getPlanEstudio().getPId();
	    PlanEstudio plan = PlanEstudioJpa.findById(pId).orElseThrow(() -> new RuntimeException("No existe el plan " + pId));
	    entregable.setPlanEstudio(plan);
	    return repository.saveEntregable(entregable);
	}

	@Override
	public Entregable updateEntregable(Entregable entregable) {//logica de negocio, buscar que esxista para poderlo modifciar
		if(repository.getEntregableById(entregable.getEntregableId())!=null) {
			return repository.updateEntregable(entregable);
		}
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<Entregable> getEntregableById(long entregableId) {
		// TODO Auto-generated method stub
		return repository.getEntregableById(entregableId);
	}
	//eliminar- logica de negocio
	@Override
	public List<Entregable> removeById(long entregableId) {
		if((repository.getEntregableById(entregableId))!=null) {//condicion pa ver que si exista
			return repository.removeById(entregableId);
			
		}return null;
	}
}
