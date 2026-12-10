package co.ue.edu.repository;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import co.ue.edu.entities.Subtarea;
import co.ue.edu.interfaces.SubtareaI;
import co.ue.edu.jpa.SubtareaJpa;

@Repository
public class SubtareaRepository implements SubtareaI {
	//inyección de dependencias
	@Autowired
	private SubtareaJpa jpa;
	
	//inyección por constructor
	public SubtareaRepository(SubtareaJpa jpa) {
				this.jpa = jpa;
	}
	

	@Override
	public List<Subtarea> getListSubtarea() {
		// TODO Auto-generated method stub
		return jpa.findAll();
	}

	

	@Override
	public Subtarea saveSubtarea(Subtarea subtarea) {
		// TODO Auto-generated method stub
		return jpa.save(subtarea);
	}

	@Override
	public Subtarea updateSubtarea(Subtarea subtarea) {
		// TODO Auto-generated method stub
		return jpa.save(subtarea);
	}

	@Override
	public Optional<Subtarea> getSubtareaById(long subtareaId) {
		// TODO Auto-generated method stub
		return jpa.findById(subtareaId);
	}

	@Override
	public List<Subtarea> removeById(long subtareaId) {
		jpa.darDeBaja(subtareaId);
		return getListSubtarea();
	}

}
