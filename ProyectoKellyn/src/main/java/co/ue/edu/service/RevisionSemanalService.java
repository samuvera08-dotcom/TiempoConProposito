package co.ue.edu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import co.ue.edu.entities.RevisionSemanal;
import co.ue.edu.interfaces.RevisionSemanalI;
import co.ue.edu.repository.RevisionSemanalRepository;


@Service
public class RevisionSemanalService implements RevisionSemanalI {

    // Se inyecta el repository por constructor
    private final RevisionSemanalRepository repository;

    public RevisionSemanalService(RevisionSemanalRepository repository) {
        this.repository = repository;
    }

    //Lista todas las revisiones 
    @Override
    public List<RevisionSemanal> getListEmployees() {
        return repository.getListEmployees();
    }

    //Regla: la fecha de inicio de la semana es obligatoria. 
    @Override
    public List<RevisionSemanal> saveEmployee(RevisionSemanal employee) {
        if (employee.getSemanaInicio() == null) {
            return null;
        }
        return repository.saveEmployee(employee);
    }

    // Regla: solo actualiza si la revision ya existe. 
    @Override
    public RevisionSemanal updateEmployee(RevisionSemanal employee) {
        if (repository.getEmployeeBycode(employee.getRevisionId()).isPresent()) {
            return repository.updateEmployee(employee);
        }
        return null;
    }

    //Busca por codigo
    @Override
    public Optional<RevisionSemanal> getEmployeeBycode(long code) {
        return repository.getEmployeeBycode(code);
    }

    //Regla: solo elimina si la revision existe. (El repository ya valida que no tenga acciones de mejora asociadas.)
     
    @Override
    public List<RevisionSemanal> removeByCode(long code) {
        if (repository.getEmployeeBycode(code).isPresent()) {
            return repository.removeByCode(code);
        }
        return null;
    }
}
