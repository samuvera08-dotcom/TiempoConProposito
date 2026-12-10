package co.ue.edu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.ue.edu.entities.Subtarea;
import co.ue.edu.entities.Tarea;
import co.ue.edu.interfaces.SubtareaI;
import co.ue.edu.jpa.TareaJpa;

@Service

public class SubtareaService implements SubtareaI {
	//Inyeccion de dependencias
		@Autowired
		private SubtareaI repository ;
		
		@Autowired
		private TareaJpa tareaJpa;
				
		//inyeccion por constructor
		public SubtareaService(SubtareaI repository, TareaJpa tareaJpa) {
			
			this.repository = repository;
			this.tareaJpa = tareaJpa;
		}



	@Override
	public List<Subtarea> getListSubtarea() {
		// TODO Auto-generated method stub
		return repository.getListSubtarea();
	}

	
	@Override
	public Subtarea saveSubtarea(Subtarea subtarea) {//mirar que exista la tarea para crear una subtarea
		if (subtarea.getTarea() == null) {
            throw new IllegalArgumentException("Debe indicar la tarea de esta subtarea");
        }

        long tareaId = subtarea.getTarea().getTareaId();

        Tarea tarea = tareaJpa.findById(tareaId)
            .orElseThrow(() -> new RuntimeException("No existe la tarea " + tareaId));

        subtarea.setTarea(tarea);
        return repository.saveSubtarea(subtarea);
	}

	@Override
	public Subtarea updateSubtarea(Subtarea subtarea) {//mirar si existe para actualizarla
		Optional<Subtarea> existente =
	            repository.getSubtareaById(subtarea.getSubtareaId());

	        if (existente.isPresent()) {
	            return repository.updateSubtarea(subtarea);
	        }
	        return null;
	}

	@Override
	public Optional<Subtarea> getSubtareaById(long subtareaId) {//buscar por
		// TODO Auto-generated method stub
		return repository.getSubtareaById(subtareaId);
	}

	@Override
	public List<Subtarea> removeById(long subtareaId) {//condicion de que exista pa poderla eliminar o dar de baja 
		// TODO Auto-generated method stub
		if (repository.getSubtareaById(subtareaId).isPresent()) {
            return repository.removeById(subtareaId);
        }
        return null;
	}

}
