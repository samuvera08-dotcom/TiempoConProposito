package co.ue.edu.interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.entities.RevisionSemanal;


public interface RevisionSemanalI {

	List<RevisionSemanal> getListEmployees();
    List<RevisionSemanal> saveEmployee(RevisionSemanal employee);
    RevisionSemanal updateEmployee(RevisionSemanal employee);
    Optional<RevisionSemanal> getEmployeeBycode(int code);
    List<RevisionSemanal> removeByCode(int code);

	
}
