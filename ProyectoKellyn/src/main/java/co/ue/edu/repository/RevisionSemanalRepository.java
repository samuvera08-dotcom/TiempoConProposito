package co.ue.edu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import co.ue.edu.entities.RevisionSemanal;
import co.ue.edu.interfaces.RevisionSemanalI;
import co.ue.edu.jpa.RevisionSemanalJpa;


@Repository
public class RevisionSemanalRepository implements RevisionSemanalI {

    // Inyeccion de dependencias por constructor. 
    private final RevisionSemanalJpa jpa;

    public RevisionSemanalRepository(RevisionSemanalJpa jpa) {
        this.jpa = jpa;
    }

    //Trae todos los registros de la tabla revision_semanal. 
    @Override
    public List<RevisionSemanal> getListEmployees() {
        return jpa.findAll();
    }

    // Guarda la revision y devuelve la lista completa actualizada. 
    @Override
    public List<RevisionSemanal> saveEmployee(RevisionSemanal employee) {
        jpa.save(employee);
        return getListEmployees();
    }

    // Actualiza o crea si no existe y devuelve el objeto guardado. 
    @Override
    public RevisionSemanal updateEmployee(RevisionSemanal employee) {
        return jpa.save(employee);
    }

    //Busca una revision por su id; Optional vacio si no existe. 
    @Override
    public Optional<RevisionSemanal> getEmployeeBycode(long code) {
        return jpa.findById(code);
    }

    
    @Override
    @Transactional
    public List<RevisionSemanal> removeByCode(long code) {
        Optional<RevisionSemanal> revision = jpa.findById(code);

        if (revision.isPresent() && revision.get().getAccionMejoras().isEmpty()) {
            jpa.deleteById(code);
        }

        return getListEmployees();
    }
}