package co.ue.edu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import co.ue.edu.entities.Tarea;
import co.ue.edu.interfaces.TareaI;
import co.ue.edu.jpa.TareaJpa;
@Repository
public class TareaRepository implements TareaI {
	
	//inyeccion de las dependecnias
	@Autowired
	private TareaJpa jpa;
	
	//inyeccion por constructor 
	public TareaRepository(TareaJpa jpa) {
		
		this.jpa = jpa;
	}

	@Override
	public List<Tarea> getListTarea() {
		// TODO Auto-generated method stub
		return jpa.findAll();
	}



	@Override
	public Tarea saveTarea(Tarea tarea) {
		// TODO Auto-generated method stub
		return jpa.save(tarea);
	}

	@Override
	public Tarea updateTarea(Tarea tarea) {
		// TODO Auto-generated method stub
		return jpa.save(tarea);
	}

	@Override
	public Optional<Tarea> getTareaById(long tareaId) {
		// TODO Auto-generated method stub
		return jpa.findById(tareaId);
	}

	@Override
	public List<Tarea> removeById(long tareaId) {
		// TODO Auto-generated method stub
		//llamamos el Jpa dar ade baja 
		jpa.darDeBaja(tareaId);
		return getListTarea();
	}

}
