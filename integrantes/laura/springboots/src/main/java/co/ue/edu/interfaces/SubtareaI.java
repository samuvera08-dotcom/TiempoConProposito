package co.ue.edu.interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.entities.Subtarea;



public interface SubtareaI  {
	//devuelve una lista delas tareas
		List<Subtarea> getListSubtarea();
		//guardar tarea
		Subtarea saveSubtarea(Subtarea subtarea );
		//para actualizar 
		Subtarea updateSubtarea(Subtarea subtarea);
		//para buscar por documento, opcional puede que lo encuentre como no
		Optional<Subtarea> getSubtareaById(long subtareaId);
		//dar de baja 
		List<Subtarea> removeById(long subtareaId);

}
