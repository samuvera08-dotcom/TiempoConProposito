package co.ue.edu.evaluaciones;

import co.ue.edu.materias.MateriaEntitie;
import co.ue.edu.materias.MateriaJpa;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class EvaluacionServiceTest {
    private EvaluacionRepository repository;
    private MateriaJpa materiaJpa;
    private EvaluacionService service;

    @BeforeEach
    void preparar() {
        repository = mock(EvaluacionRepository.class);
        materiaJpa = mock(MateriaJpa.class);
        service = new EvaluacionService(repository, materiaJpa);
    }

    private EvaluacionEntitie datoValido() {
        EvaluacionEntitie dato = new EvaluacionEntitie();
        dato.setTitulo("Parcial"); dato.setFecha(java.time.LocalDate.of(2027, 2, 15));
        return dato;
    }

    @Test
    void guardarAsignaLaMateriaDeLaRuta() {
        when(materiaJpa.findByIdAndUsuarioId(3L, 1L))
            .thenReturn(Optional.of(new MateriaEntitie()));
        when(repository.guardar(any())).thenAnswer(invocacion -> invocacion.getArgument(0));
        EvaluacionEntitie dato = datoValido();
        dato.setMateriaId(999L);

        EvaluacionEntitie guardado = service.guardar(1L, 3L, dato);

        assertEquals(3L, guardado.getMateriaId());
        verify(repository).guardar(guardado);
    }

    @Test
    void rechazaUnaMateriaQueNoEsDelUsuario() {
        when(materiaJpa.findByIdAndUsuarioId(3L, 2L)).thenReturn(Optional.empty());
        ResponseStatusException error = assertThrows(ResponseStatusException.class,
            () -> service.listar(2L, 3L));
        assertEquals(404, error.getStatusCode().value());
        verifyNoInteractions(repository);
    }

    @Test
    void rechazaTituloVacio() {
        EvaluacionEntitie dato = datoValido();
        dato.setTitulo("   ");
        assertThrows(IllegalArgumentException.class,
            () -> service.guardar(1L, 3L, dato));
        verifyNoInteractions(repository, materiaJpa);
    }

    @Test
    void listarFiltraPorLaMateria() {
        when(materiaJpa.findByIdAndUsuarioId(3L, 1L))
            .thenReturn(Optional.of(new MateriaEntitie()));
        when(repository.listar(3L)).thenReturn(List.of(datoValido()));
        assertEquals(1, service.listar(1L, 3L).size());
        verify(repository).listar(3L);
    }

    @Test
    void eliminarDevuelveFalsoSiNoSeEncuentra() {
        when(materiaJpa.findByIdAndUsuarioId(3L, 1L))
            .thenReturn(Optional.of(new MateriaEntitie()));
        when(repository.eliminar(3L, 8L)).thenReturn(false);
        assertFalse(service.eliminar(1L, 3L, 8L));
        verify(repository).eliminar(3L, 8L);
    }
}
