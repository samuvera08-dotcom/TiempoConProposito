package co.ue.edu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import co.ue.edu.entities.Entregable;
import co.ue.edu.interfaces.EntregableI;
import co.ue.edu.jpa.EntregableJpa;

@Repository
public class EntregableRepository implements EntregableI {
	
	//inyeccion de dependencias
	@Autowired
	private EntregableJpa jpa;
	
	//inyeccion por constructor 
	
	public EntregableRepository(EntregableJpa jpa) {
		
		this.jpa = jpa;
	}


	@Override
	public List<Entregable> getListEntregable() {
		// TODO Auto-generated method stub
		return jpa.findAll();
	}


	@Override
	public Entregable saveEntregable(Entregable entregable) {
		// TODO Auto-generated method stub
		return jpa.save(entregable);
	}

	@Override
	public Entregable updateEntregable(Entregable entregable) {
		// TODO Auto-generated method stub
		return jpa.save(entregable);
	}

	@Override
	public Optional<Entregable> getEntregableById(long entregableId) {
		// TODO Auto-generated method stub
		return jpa.findById(entregableId);
	}

	@Override
	public List<Entregable> removeById(long entregableId) {
		jpa.darDeBaja(entregableId);
		return getListEntregable();
	}

}
