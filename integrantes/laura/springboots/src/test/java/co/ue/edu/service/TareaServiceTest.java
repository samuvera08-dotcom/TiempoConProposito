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

import co.ue.edu.entities.PlanEstudio;
import co.ue.edu.entities.Tarea;

import co.ue.edu.jpa.PlanEstudioJpa;
import co.ue.edu.repository.TareaRepository;

@ExtendWith(MockitoExtension.class)
class TareaServiceTest {

    @Mock
    private TareaRepository repository;

    @Mock
    private PlanEstudioJpa planEstudioJpa;

    @InjectMocks
    private TareaService service;

    @Test
    void getListTarea_devuelveLaListaDelRepositorio() {
        List<Tarea> esperadas = List.of(new Tarea());
        when(repository.getListTarea()).thenReturn(esperadas);

        List<Tarea> resultado = service.getListTarea();

        assertEquals(esperadas, resultado);
        verify(repository).getListTarea();
    }

    @Test
    void getTareaById_devuelveLaTareaEncontrada() {
        Tarea tarea = new Tarea();
        when(repository.getTareaById(1L)).thenReturn(Optional.of(tarea));

        Optional<Tarea> resultado = service.getTareaById(1L);

        assertTrue(resultado.isPresent());
        assertSame(tarea, resultado.get());
    }

    @Test
    void saveTarea_guardaLaTareaConUnPlanExistente() {
        PlanEstudio plan = new PlanEstudio();
        plan.setPId(1L);

        Tarea tarea = new Tarea();
        tarea.setPlanEstudio(plan);

        when(planEstudioJpa.findById(1L)).thenReturn(Optional.of(plan));
        when(repository.saveTarea(tarea)).thenReturn(tarea);

        Tarea resultado = service.saveTarea(tarea);

        assertSame(tarea, resultado);
        verify(repository).saveTarea(tarea);
    }

    @Test
    void updateTarea_actualizaLaTareaExistente() {
        Tarea tarea = new Tarea();
        tarea.setTareaId(1L);

        when(repository.getTareaById(1L)).thenReturn(Optional.of(tarea));
        when(repository.updateTarea(tarea)).thenReturn(tarea);

        Tarea resultado = service.updateTarea(tarea);

        assertSame(tarea, resultado);
        verify(repository).updateTarea(tarea);
    }

    @Test
    void removeById_eliminaLaTareaExistente() {
        Tarea tarea = new Tarea();

        when(repository.getTareaById(1L)).thenReturn(Optional.of(tarea));
        when(repository.removeById(1L)).thenReturn(List.of());

        List<Tarea> resultado = service.removeById(1L);

        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());
        verify(repository).removeById(1L);
    }
}