package co.ue.edu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import co.ue.edu.entities.MetodoEstudio;
import co.ue.edu.interfaces.MetodoEstudioI;
import co.ue.edu.repository.MetodoEstudioRepository;



@Service
public class MetodoEstudioService implements MetodoEstudioI {

    //Se inyecta el repository POR CONSTRUCTOR . 
    private final MetodoEstudioRepository repository;

    public MetodoEstudioService(MetodoEstudioRepository repository) {
        this.repository = repository;
    }

    /** Lista todos los metodos (sin reglas, solo delega). */
    @Override
    public List<MetodoEstudio> getListEmployees() {
        return repository.getListEmployees();
    }

    
    @Override
    public List<MetodoEstudio> saveEmployee(MetodoEstudio employee) {
    	
        // 1. El nombre no puede estar vacio
        if (employee.getNombre() == null || employee.getNombre().isBlank()) {
            return null;
        }

        // 2. Revisa si ya hay un metodo con ese nombre (sin importar mayusculas)
        boolean repetido = repository.getListEmployees().stream()
                .anyMatch(m -> m.getNombre() != null
                        && m.getNombre().equalsIgnoreCase(employee.getNombre()));
        if (repetido) {
            return null;
        }

        return repository.saveEmployee(employee);
    }

    //Regla: solo actualiza si el metodo ya existe. 
    @Override
    public MetodoEstudio updateEmployee(MetodoEstudio employee) {
        if (repository.getEmployeeBycode(employee.getMetodoId()).isPresent()) {
            return repository.updateEmployee(employee);
        }
        return null;
    }

    // Busca por codigo 
    @Override
    public Optional<MetodoEstudio> getEmployeeBycode(long code) {
        return repository.getEmployeeBycode(code);
    }

    //Regla: solo elimina si el metodo existe.(El repository ya valida que no tenga sesiones asociadas.)
     
    @Override
    public List<MetodoEstudio> removeByCode(long code) {
        if (repository.getEmployeeBycode(code).isPresent()) {
            return repository.removeByCode(code);
        }
        return null;
    }
}
