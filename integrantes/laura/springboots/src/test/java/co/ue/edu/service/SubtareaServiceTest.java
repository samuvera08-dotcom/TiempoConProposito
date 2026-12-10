package co.ue.edu.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import co.ue.edu.entities.Subtarea;
import co.ue.edu.entities.Tarea;
import co.ue.edu.interfaces.SubtareaI;
import co.ue.edu.jpa.TareaJpa;

@ExtendWith(MockitoExtension.class)
class SubtareaServiceTest {

    @Mock
    private SubtareaI repository;

    @Mock
    private TareaJpa tareaJpa;

    @InjectMocks
    private SubtareaService service;

    @Test
    void getListSubtarea_devuelveLaListaDelRepositorio() {
        List<Subtarea> esperadas = List.of(new Subtarea());
        when(repository.getListSubtarea()).thenReturn(esperadas);

        List<Subtarea> resultado = service.getListSubtarea();

        assertEquals(esperadas, resultado);
        verify(repository).getListSubtarea();
    }

    @Test
    void getSubtareaById_devuelveLaSubtareaEncontrada() {
        Subtarea subtarea = new Subtarea();
        when(repository.getSubtareaById(1L))
                .thenReturn(Optional.of(subtarea));

        Optional<Subtarea> resultado = service.getSubtareaById(1L);

        assertTrue(resultado.isPresent());
        assertSame(subtarea, resultado.get());
    }

    @Test
    void saveSubtarea_guardaLaSubtareaConUnaTareaExistente() {
        Tarea tarea = new Tarea();
        tarea.setTareaId(1L);

        Subtarea subtarea = new Subtarea();
        subtarea.setTarea(tarea);

        when(tareaJpa.findById(1L)).thenReturn(Optional.of(tarea));
        when(repository.saveSubtarea(subtarea)).thenReturn(subtarea);

        Subtarea resultado = service.saveSubtarea(subtarea);

        assertSame(subtarea, resultado);
        verify(repository).saveSubtarea(subtarea);
    }

    @Test
    void updateSubtarea_actualizaLaSubtareaExistente() {
        Subtarea subtarea = new Subtarea();
        subtarea.setSubtareaId(1L);

        when(repository.getSubtareaById(1L))
                .thenReturn(Optional.of(subtarea));
        when(repository.updateSubtarea(subtarea)).thenReturn(subtarea);

        Subtarea resultado = service.updateSubtarea(subtarea);

        assertSame(subtarea, resultado);
        verify(repository).updateSubtarea(subtarea);
    }

    @Test
    void removeById_eliminaLaSubtareaExistente() {
        Subtarea subtarea = new Subtarea();
        when(repository.getSubtareaById(1L))
                .thenReturn(Optional.of(subtarea));
        when(repository.removeById(1L)).thenReturn(List.of());

        List<Subtarea> resultado = service.removeById(1L);

        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());
        verify(repository).removeById(1L);
    }
}
