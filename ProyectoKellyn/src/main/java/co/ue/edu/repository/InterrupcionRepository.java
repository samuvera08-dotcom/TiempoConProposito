package co.ue.edu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import co.ue.edu.entities.Interrupcion;
import co.ue.edu.interfaces.InterrupcionI;
import co.ue.edu.jpa.InterrupcionJpa;

 
@Repository
public class InterrupcionRepository implements InterrupcionI {

    //Inyeccion de dependencias por constructor, esta no necesita Autowired. 
    private final InterrupcionJpa jpa;

    public InterrupcionRepository(InterrupcionJpa jpa) {
        this.jpa = jpa;
    }

    // Trae todos los registros de la tabla interrupcion. 
    @Override
    public List<Interrupcion> getListEmployees() {
        return jpa.findAll();
    }

    //Guarda la interrupcion y devuelve la lista completa actualizada.
    @Override
    public List<Interrupcion> saveEmployee(Interrupcion employee) {
        jpa.save(employee);
        return getListEmployees();
    }

    // Actualiza (o crea si no existe) la interrupcion y devuelve el objeto guardado. 
    @Override
    public Interrupcion updateEmployee(Interrupcion employee) {
        return jpa.save(employee);
    }

    // Busca una interrupcion por su id; Optional vacio si no existe.
    @Override
    public Optional<Interrupcion> getEmployeeBycode(long code) {
        return jpa.findById(code);
    }

    // Elimina la interrupcion por su id y devuelve la lista actualizada. 
    @Override
    public List<Interrupcion> removeByCode(long code) {
        jpa.deleteById(code);
        return getListEmployees();
    }
}
