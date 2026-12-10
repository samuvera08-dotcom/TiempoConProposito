package co.ue.edu.interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.entities.Tarea;



public interface TareaI {
	//declarar los metodos para el repositorio
	
	//devuelve una lista delas tareas
	List<Tarea> getListTarea();
	//guardar tarea
	Tarea saveTarea(Tarea tarea );
	//para actualizar 
	Tarea updateTarea(Tarea tarea);
	//para buscar por documento, opcional puede que lo encuentre como no
	Optional<Tarea> getTareaById(long tareaId);
	//dar de baja 
	List<Tarea> removeById(long tareaId);
}
