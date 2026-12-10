package co.ue.edu.repository;

import java.util.List;
import java.util.Optional;

import co.ue.edu.entities.MetodoEstudio;
import co.ue.edu.interfaces.MetodoEstudioI;
import co.ue.edu.jpa.MetodoEstudioJpa;

public class MetodoEstudioRepository implements MetodoEstudioI{
	
	//Inyeccion de dependencias por constructor. 
    private final MetodoEstudioJpa jpa;

    public MetodoEstudioRepository(MetodoEstudioJpa jpa) {
        this.jpa = jpa;
    }

    //Trae todos los registros de la tabla metodo_estudio.
    @Override
    public List<MetodoEstudio> getListEmployees() {
        return jpa.findAll();
    }

    //Guarda el metodo y devuelve la lista completa actualizada.
    @Override
    public List<MetodoEstudio> saveEmployee(MetodoEstudio employee) {
        jpa.save(employee);
        return getListEmployees();
    }

    //Actualiza o crea si no existe y devuelve el objeto guardado.
    @Override
    public MetodoEstudio updateEmployee(MetodoEstudio employee) {
        return jpa.save(employee);
    }

    //Busca un metodo por su id; Optional vacio si no existe.
    @Override
    public Optional<MetodoEstudio> getEmployeeBycode(long code) {
        return jpa.findById(code);
    }

    
    //Elimina el metodo por su id, pero solo si existe y no tiene sesiones de estudio asociadas (evita el error de llave foranea) y tmb Devuelve la lista actualizada.
    
    @Override
    public List<MetodoEstudio> removeByCode(long code) {
        Optional<MetodoEstudio> metodo = jpa.findById(code);

        if (metodo.isPresent() && metodo.get().getSesionEstudios().isEmpty()) {
            jpa.deleteById(code);
        }

        return getListEmployees();
    }

}
