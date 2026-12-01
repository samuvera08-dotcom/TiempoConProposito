package co.edu.ue.repository;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import co.edu.ue.entities.PlanEstudio;
import co.edu.ue.interfaces.PlanEstudioI;
import co.edu.ue.jpa.PlanEstudioJpa;

@Repository
public class PlanEstudioRepository implements PlanEstudioI{
	//Inyeccion de dependencias
	@Autowired
	private PlanEstudioJpa jpa;
	
//inyeccion por constructor
	public PlanEstudioRepository(PlanEstudioJpa jpa) {
		
		this.jpa = jpa;
	}

	@Override
	public List<PlanEstudio> getListPlanEstudio() {
		// TODO Auto-generated method stub
		return jpa.findAll();
	}

	@Override
	public PlanEstudio savePlanEstudio(PlanEstudio planEstudio) {
		// TODO Auto-generated method stub
		
		return jpa.save(planEstudio);
	}

	@Override
	public PlanEstudio updatePlanEstudio(PlanEstudio planEstudio) {
		// TODO Auto-generated method stub
		return jpa.save(planEstudio);
	}

	@Override
	public Optional<PlanEstudio> getPlanEstudioById(long pId) {
		// TODO Auto-generated method stub
		return jpa.findById(pId);
	}

	@Override
	public List<PlanEstudio> removeById(long pId) {
		// TODO Auto-generated method stub
		jpa.darDeBaja(pId); // Ejecuta la consulta personalizada de planEstuioJpa
		return getListPlanEstudio(); //Retorna la lista actualizada
	}

}
