package co.ue.edu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import co.ue.edu.entities.Interrupcion;
import co.ue.edu.interfaces.InterrupcionI;
import co.ue.edu.repository.InterrupcionRepository;


@Service
public class InterrupcionService implements InterrupcionI {

    // Se inyecta el repository concreto por constructor
    private final InterrupcionRepository repository;

    public InterrupcionService(InterrupcionRepository repository) {
        this.repository = repository;
    }

    //Lista de todas las interrupciones 
    @Override
    public List<Interrupcion> getListEmployees() {
        return repository.getListEmployees();
    }

    //Regla: los minutos de la interrupcion deben ser mayores que 0.
    @Override
    public List<Interrupcion> saveEmployee(Interrupcion employee) {
        if (employee.getMinutos() <= 0) {
            return null;
        }
        return repository.saveEmployee(employee);
    }

    // Regla: solo actualiza si la interrupcion ya existe. 
    @Override
    public Interrupcion updateEmployee(Interrupcion employee) {
        if (repository.getEmployeeBycode(employee.getInterrupcionId()).isPresent()) {
            return repository.updateEmployee(employee);
        }
        return null;
    }

    // Busca por codigo . 
    @Override
    public Optional<Interrupcion> getEmployeeBycode(long code) {
        return repository.getEmployeeBycode(code);
    }

    // Regla: solo elimina si la interrupcion existe. 
    @Override
    public List<Interrupcion> removeByCode(long code) {
        if (repository.getEmployeeBycode(code).isPresent()) {
            return repository.removeByCode(code);
        }
        return null;
    }
}
