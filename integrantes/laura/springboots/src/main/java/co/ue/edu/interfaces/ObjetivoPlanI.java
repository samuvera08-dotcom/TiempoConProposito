package co.ue.edu.interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.entities.ObjetivoPlan;



public interface ObjetivoPlanI {
	//declarar los metodos para el repositorio
	
			//devuelve una lista de empleados, va a recuperar todos los empleados
			List<ObjetivoPlan> getListObjetivoPlan();
			//guardar un empleado
			ObjetivoPlan saveObjetivoPlan(ObjetivoPlan objetivoPlan );
			//para actualizar 
			ObjetivoPlan updateObjetivoPlan(ObjetivoPlan objetivoPlan);
			//para buscar por documento, opcional puede que lo encuentre como no
			Optional<ObjetivoPlan> getObjetivoPlanById(long objetivoId);
			//dar de baja a un empleado
			List<ObjetivoPlan> removeById(long objetivoId);

}
