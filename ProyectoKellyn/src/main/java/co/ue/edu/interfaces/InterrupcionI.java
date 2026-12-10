package co.ue.edu.interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.entities.Interrupcion;

public interface InterrupcionI {

    // Devuelve todas las interrupciones registradas. 
    List<Interrupcion> getListEmployees();

    // Guarda una nueva interrupcion y devuelve la lista actualizada.
    List<Interrupcion> saveEmployee(Interrupcion employee);

    //Actualiza una interrupcion existente y devuelve el objeto guardado.
    Interrupcion updateEmployee(Interrupcion employee);

    // Busca una interrupcion por su codigo (id). 
    Optional<Interrupcion> getEmployeeBycode(long code);

    // Elimina una interrupcion y devuelve la lista actualizada. 
    List<Interrupcion> removeByCode(long code);
}
