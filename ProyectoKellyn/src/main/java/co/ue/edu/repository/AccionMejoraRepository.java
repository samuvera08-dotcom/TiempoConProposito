package co.ue.edu.repository;

import co.ue.edu.interfaces.AccionMejoraI;
import co.ue.edu.jpa.AccionMejoraJpa;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import co.ue.edu.entities.AccionMejora;

@Repository
public class AccionMejoraRepository implements AccionMejoraI {

	
	//inyeccion
	@Autowired
    private AccionMejoraJpa jpa;

    
    //Trae todos los registros de la tabla accion_mejora.
    @Override
    public List<AccionMejora> getListEmployees() {
        return jpa.findAll();
    }

    // Guarda la accion y devuelve la lista completa actualizada. 
    @Override
    public List<AccionMejora> saveEmployee(AccionMejora employee) {
        jpa.save(employee);
        return getListEmployees();
    }

    // Actualiza (o crea si no existe) la accion y devuelve el objeto guardado. 
    @Override
    public AccionMejora updateEmployee(AccionMejora employee) {
        return jpa.save(employee);
    }

    // Busca una accion por su id; Optional vacio si no existe.
    @Override
    public Optional<AccionMejora> getEmployeeBycode(long code) {
        return jpa.findById(code);
    }

    //Baja logica: marca la accion como INACTIVA (no la borra) y devuelve la lista actualizada.
     
    @Override
    public List<AccionMejora> removeByCode(long code) {
        jpa.darDeBaja(code);
        return getListEmployees();
    }
}