package co.ue.edu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import co.ue.edu.entities.AccionMejora;
import co.ue.edu.interfaces.AccionMejoraI;
import co.ue.edu.repository.AccionMejoraRepository;

//Logica de negocio de AccionMejora. Implementa la misma interfaz AccionMejoraI que usa el repository.
 
@Service
public class AccionMejoraService implements AccionMejoraI {

    //Se inyecta el repository con contrusctor por buena practica
    private final AccionMejoraRepository repository;

    public AccionMejoraService(AccionMejoraRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<AccionMejora> getListEmployees() {
        return repository.getListEmployees();
    }

    //Regla: no se permite guardar una accion sin descripcion.
    @Override
    public List<AccionMejora> saveEmployee(AccionMejora employee) {
        if (employee.getDescripcion() == null || employee.getDescripcion().isBlank()) {
            return null;
        }
        return repository.saveEmployee(employee);
    }

    //Regla de Solo actualiza si existe.
    @Override
    public AccionMejora updateEmployee(AccionMejora employee) {
        if (repository.getEmployeeBycode(employee.getAccionId()).isPresent()) {
            return repository.updateEmployee(employee);
        }
        return null;
    }

    @Override
    public Optional<AccionMejora> getEmployeeBycode(long code) {
        return repository.getEmployeeBycode(code);
    }

    //Regla: solo da de baja si existe. 
    @Override
    public List<AccionMejora> removeByCode(long code) {
        if (repository.getEmployeeBycode(code).isPresent()) {
            return repository.removeByCode(code);
        }
        return null;
    }
}
