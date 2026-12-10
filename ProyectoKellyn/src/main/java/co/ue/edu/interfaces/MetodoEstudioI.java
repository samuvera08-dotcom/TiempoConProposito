package co.ue.edu.interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.entities.MetodoEstudio;


public interface MetodoEstudioI {

    //Devuelve todos los metodos de estudio registrados. 
    List<MetodoEstudio> getListEmployees();

    // Guarda un nuevo metodo y devuelve la lista actualizada. 
    List<MetodoEstudio> saveEmployee(MetodoEstudio employee);

    // Actualiza un metodo existente y devuelve el objeto guardado. 
    MetodoEstudio updateEmployee(MetodoEstudio employee);

    // Busca un metodo por su codigo (id). 
    Optional<MetodoEstudio> getEmployeeBycode(long code);

    // Elimina un metodo solo si no tiene algun registro asociado con Sesionde estudio y devuelve la lista actualizada.
     
    List<MetodoEstudio> removeByCode(long code);
}