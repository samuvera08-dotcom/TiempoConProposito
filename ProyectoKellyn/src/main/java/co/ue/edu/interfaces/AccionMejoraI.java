package co.ue.edu.interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.entities.AccionMejora;


public interface AccionMejoraI {

	//Devuelve todas las acciones de mejora registradas.
    List<AccionMejora> getListEmployees();

    //Guarda una nueva accion y devuelve la lista actualizada. 
    List<AccionMejora> saveEmployee(AccionMejora employee);

    // Actualiza una accion existente y devuelve el objeto guardado.
    AccionMejora updateEmployee(AccionMejora employee);

    /** Busca una accion por su codigo (id). */
    Optional<AccionMejora> getEmployeeBycode(long code);

    // Da de baja (logica) una accion y devuelve la lista actualizada. 
    List<AccionMejora> removeByCode(long code);
}
