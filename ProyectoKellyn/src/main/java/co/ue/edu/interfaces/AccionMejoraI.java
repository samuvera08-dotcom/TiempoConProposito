package co.ue.edu.interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.entities.AccionMejora;


public interface AccionMejoraI {

	List<AccionMejora> getListEmployees();
    List<AccionMejora> saveEmployee(AccionMejora employee);
    AccionMejora updateEmployee(AccionMejora employee);
    Optional<AccionMejora> getEmployeeBycode(int code);
    List<AccionMejora> removeByCode(int code);

	
}
