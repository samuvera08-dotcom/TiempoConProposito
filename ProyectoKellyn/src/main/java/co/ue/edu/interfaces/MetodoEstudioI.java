package co.ue.edu.interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.entities.MetodoEstudio;


public interface MetodoEstudioI {

	List<MetodoEstudio> getListEmployees();
    List<MetodoEstudio> saveEmployee(MetodoEstudio employee);
    MetodoEstudio updateEmployee(MetodoEstudio employee);
    Optional<MetodoEstudio> getEmployeeBycode(int code);
    List<MetodoEstudio> removeByCode(int code);

	
}