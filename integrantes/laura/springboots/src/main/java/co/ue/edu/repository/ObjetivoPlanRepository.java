package co.ue.edu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import co.ue.edu.entities.ObjetivoPlan;
import co.ue.edu.interfaces.ObjetivoPlanI;
import co.ue.edu.jpa.ObjetivoPlanJpa;

@Repository
public class ObjetivoPlanRepository implements ObjetivoPlanI{
	//Inyeccion de dependencias
		@Autowired
		private ObjetivoPlanJpa jpa;
		
	//inyeccion por constructor
	public ObjetivoPlanRepository(ObjetivoPlanJpa jpa) {
			
		this.jpa = jpa;
	}

	@Override
	public List<ObjetivoPlan> getListObjetivoPlan() {
		// TODO Auto-generated method stub
		return jpa.findAll();
	}


	@Override
	public ObjetivoPlan saveObjetivoPlan(ObjetivoPlan objetivoPlan) {
		// TODO Auto-generated method stub
		return jpa.save(objetivoPlan);
	}

	@Override
	public ObjetivoPlan updateObjetivoPlan(ObjetivoPlan objetivoPlan) {
		// TODO Auto-generated method stub
		return jpa.save(objetivoPlan);
	}

	@Override
	public Optional<ObjetivoPlan> getObjetivoPlanById(long objetivoId) {
		// TODO Auto-generated method stub
		return jpa.findById(objetivoId);
	}

	@Override
	public List<ObjetivoPlan> removeById(long objetivoId) {
		// TODO Auto-generated method stub
		jpa.darDeBaja(objetivoId); // Ejecuta la consulta personalizada de ObjetivoplanJpa
		return getListObjetivoPlan(); //Retorna la lista actualizada
	}

}
