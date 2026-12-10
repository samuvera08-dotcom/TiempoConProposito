package co.ue.edu.interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.entities.SesionEstudio;


public interface SesionEstudioI {

    // Devuelve todas las sesiones de estudio registradas. 
    List<SesionEstudio> getListEmployees();

    // Guarda una nueva sesion y devuelve la lista actualizada. 
    List<SesionEstudio> saveEmployee(SesionEstudio employee);

    // Actualiza una sesion existente y devuelve el objeto guardado.
    SesionEstudio updateEmployee(SesionEstudio employee);

    //Busca una sesion por su codigo (id). 
    Optional<SesionEstudio> getEmployeeBycode(long code);

    // Da de baja (logica) una sesion y devuelve la lista actualizada. 
    List<SesionEstudio> removeByCode(long code);
}
