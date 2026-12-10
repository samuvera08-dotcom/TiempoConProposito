package co.ue.edu.interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.entities.Interrupcion;


public interface InterrupcionI {

	List<Interrupcion> getListEmployees();
    List<Interrupcion> saveEmployee(Interrupcion employee);
    Interrupcion updateEmployee(Interrupcion employee);
    Optional<Interrupcion> getEmployeeBycode(int code);
    List<Interrupcion> removeByCode(int code);

	
}
