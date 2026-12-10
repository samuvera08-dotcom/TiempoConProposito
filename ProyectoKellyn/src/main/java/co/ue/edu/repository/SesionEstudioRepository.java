package co.ue.edu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import co.ue.edu.entities.SesionEstudio;
import co.ue.edu.interfaces.SesionEstudioI;
import co.ue.edu.jpa.SesionEstudioJpa;


@Repository
public class SesionEstudioRepository implements SesionEstudioI {

    //Inyeccion de dependencias por constructor. */
    private final SesionEstudioJpa jpa;

    public SesionEstudioRepository(SesionEstudioJpa jpa) {
        this.jpa = jpa;
    }

    //Trae todos los registros de la tabla sesion_estudio. 
    @Override
    public List<SesionEstudio> getListEmployees() {
        return jpa.findAll();
    }

    // Guarda la sesion y devuelve la lista completa actualizada.
    @Override
    public List<SesionEstudio> saveEmployee(SesionEstudio employee) {
        jpa.save(employee);
        return getListEmployees();
    }

    // Actualiza o crea si no existe y devuelve el objeto guardado. 
    public SesionEstudio updateEmployee(SesionEstudio employee) {
        return jpa.save(employee);
    }

    // Busca una sesion por su id; Optional vacio si no existe. 
    @Override
    public Optional<SesionEstudio> getEmployeeBycode(long code) {
        return jpa.findById(code);
    }

    //marca la sesion como INACTIVO osea no la borra y devuelve la lista actualizada.
     
    @Override
    public List<SesionEstudio> removeByCode(long code) {
        jpa.darDeBaja(code);
        return getListEmployees();
    }
}