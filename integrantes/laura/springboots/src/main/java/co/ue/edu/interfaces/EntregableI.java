package co.ue.edu.interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.entities.Entregable;



public interface EntregableI {
	List<Entregable> getListEntregable();
	//guardar tarea
	Entregable saveEntregable(Entregable entregable );
	//para actualizar 
	Entregable updateEntregable(Entregable entregable);
	//para buscar por documento, opcional puede que lo encuentre como no
	Optional<Entregable> getEntregableById(long entregableId);
	//dar de baja 
	List<Entregable> removeById(long entregableId);

}
