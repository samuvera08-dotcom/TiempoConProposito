package co.ue.edu.repository;

import co.ue.edu.interfaces.AccionMejoraI;
import co.ue.edu.jpa.AccionMejoraJpa;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import co.ue.edu.entities.AccionMejora;

public class AccionMejoraRepository implements AccionMejoraI {

	
	//inyeccion de dependencias por constructor
	@Autowired
	private AccionMejoraJpa jpa;
	
	
	//traer registros tabla empleado
	@Override
	public List<AccionMejora> getListEmployees() {
		
		return jpa.findAll();
	}

	@Override
	public List<AccionMejora> saveEmployee(AccionMejora employee) {
		// TODO Auto-generated method stub
		return null;
	}

	//actualizar el objeto
	@Override
	public AccionMejora updateEmployee(AccionMejora employee) {
		
		return jpa.save(employee);
	}

	@Override
	public Optional<AccionMejora> getEmployeeBycode(int code) {
		// TODO Auto-generated method stub
		return jpa.findById(code);
	}

	@Override
	public List<AccionMejora> removeByCode(int code) {
		// TODO Auto-generated method stub
		return null;
	}

}
