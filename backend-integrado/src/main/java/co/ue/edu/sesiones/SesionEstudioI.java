package co.ue.edu.sesiones;

import java.util.List;
import java.util.Optional;

// Lista de operaciones que Repository y Service deben tener
public interface SesionEstudioI {
    List<SesionEstudioEntitie> listar();
    Optional<SesionEstudioEntitie> buscar(Long id);
    SesionEstudioEntitie guardar(SesionEstudioEntitie s);
    SesionEstudioEntitie actualizar(SesionEstudioEntitie s);
    void eliminar(Long id);
}

