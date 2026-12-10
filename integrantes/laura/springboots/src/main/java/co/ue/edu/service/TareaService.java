package co.ue.edu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.ue.edu.entities.PlanEstudio;
import co.ue.edu.entities.Tarea;
import co.ue.edu.interfaces.TareaI;
import co.ue.edu.jpa.PlanEstudioJpa;
import co.ue.edu.repository.TareaRepository;

@Service
public class TareaService implements TareaI {
	
	//inyección de dependencias
	@Autowired
	private TareaRepository repository;
	//inyección por constructor
	@Autowired
	private PlanEstudioJpa PlanEstudioJpa;
	
	public TareaService(            TareaRepository repository,
            PlanEstudioJpa planEstudioJpa) {
        this.repository = repository;
        this.PlanEstudioJpa = planEstudioJpa;
    }


	@Override
	public List<Tarea> getListTarea() {
		// TODO Auto-generated method stub
		return repository.getListTarea();
	}

	

	@Override
	public Tarea saveTarea(Tarea tarea) {
		long pId = tarea.getPlanEstudio().getPId();

	    PlanEstudio plan = PlanEstudioJpa.findById(pId)
	        .orElseThrow(() -> new RuntimeException("No existe el plan " + pId));

	    tarea.setPlanEstudio(plan);
	    return repository.saveTarea(tarea);
	}

	@Override
	public Tarea updateTarea(Tarea tarea) {
		if(repository.getTareaById(tarea.getTareaId())!=null) {
			return repository.updateTarea(tarea);
		}
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<Tarea> getTareaById(long tareaId) {
		// TODO Auto-generated method stub
		return repository.getTareaById(tareaId);
	}

	@Override
	public List<Tarea> removeById(long tareaId) {
		if((repository.getTareaById(tareaId))!=null) {//condicion pa ver que si exista
			return repository.removeById(tareaId);
			
		}return null;
	}

}
