package co.ue.edu.interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.entities.RevisionSemanal;


public interface RevisionSemanalI {

    // Devuelve todas las revisiones semanales registradas. 
    List<RevisionSemanal> getListEmployees();

    // Guarda una nueva revision y devuelve la lista actualizada. 
    List<RevisionSemanal> saveEmployee(RevisionSemanal employee);

    // Actualiza una revision existente y devuelve el objeto guardado. 
    RevisionSemanal updateEmployee(RevisionSemanal employee);

    //Busca una revision por su codigo (id). 
    Optional<RevisionSemanal> getEmployeeBycode(long code);

    //Elimina una revision solo si no tiene ningun registro asociado en AccionMejora y devuelve la lista actualizada.
     
    List<RevisionSemanal> removeByCode(long code);
}
