package co.edu.ue.interfaces;

import java.util.List;
import java.util.Optional;

import co.edu.ue.entities.PlanEstudio;



public interface PlanEstudioI {
	//declarar los metodos para el repositorio
	
		//devuelve una lista de empleados, va a recuperar todos los empleados
		List<PlanEstudio> getListPlanEstudio();
		//guardar un empleado
		PlanEstudio savePlanEstudio(PlanEstudio planEstudio );
		//para actualizar 
		PlanEstudio updatePlanEstudio(PlanEstudio planEstudio);
		//para buscar por documento, opcional puede que lo encuentre como no
		Optional<PlanEstudio> getPlanEstudioById(long pId);
		//dar de baja a un empleado
		List<PlanEstudio> removeById(long pId);

}
