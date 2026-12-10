package co.ue.edu.interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.entities.SesionEstudio;

public interface SesionEstudioI {

	List<SesionEstudio> getListEmployees();
    List<SesionEstudio> saveEmployee(SesionEstudio employee);
    SesionEstudio updateEmployee(SesionEstudio employee);
    Optional<SesionEstudio> getEmployeeBycode(int code);
    List<SesionEstudio> removeByCode(int code);

	
}
