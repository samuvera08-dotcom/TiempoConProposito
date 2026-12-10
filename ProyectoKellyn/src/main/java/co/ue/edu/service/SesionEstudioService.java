package co.ue.edu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import co.ue.edu.entities.SesionEstudio;
import co.ue.edu.interfaces.SesionEstudioI;
import co.ue.edu.repository.SesionEstudioRepository;


@Service
public class SesionEstudioService implements SesionEstudioI {

    // Se inyecta el repository por constructor
    private final SesionEstudioRepository repository;

    public SesionEstudioService(SesionEstudioRepository repository) {
        this.repository = repository;
    }

    //Lista todas las sesiones 
    @Override
    public List<SesionEstudio> getListEmployees() {
        return repository.getListEmployees();
    }

    // Regla: el tema de la sesion no puede estar vacio.
    @Override
    public List<SesionEstudio> saveEmployee(SesionEstudio employee) {
        if (employee.getSesTema() == null || employee.getSesTema().isBlank()) {
            return null;
        }
        return repository.saveEmployee(employee);
    }

    // Regla: solo actualiza si la sesion ya existe. 
    @Override
    public SesionEstudio updateEmployee(SesionEstudio employee) {
        if (repository.getEmployeeBycode(employee.getSesId()).isPresent()) {
            return repository.updateEmployee(employee);
        }
        return null;
    }

    //Busca por codigo 
    @Override
    public Optional<SesionEstudio> getEmployeeBycode(long code) {
        return repository.getEmployeeBycode(code);
    }

    // Regla: solo da de baja si la sesion existe. 
    @Override
    public List<SesionEstudio> removeByCode(long code) {
        if (repository.getEmployeeBycode(code).isPresent()) {
            return repository.removeByCode(code);
        }
        return null;
    }
}