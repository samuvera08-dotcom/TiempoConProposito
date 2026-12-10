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

import co.ue.edu.entities.Entregable;
import co.ue.edu.entities.PlanEstudio;
import co.ue.edu.interfaces.EntregableI;
import co.ue.edu.jpa.PlanEstudioJpa;

@ExtendWith(MockitoExtension.class)
class EntregableServiceTest {

    @Mock
    private EntregableI repository;

    @Mock
    private PlanEstudioJpa planEstudioJpa;

    @InjectMocks
    private EntregableService service;

    @Test
    void getListEntregable_devuelveLaListaDelRepositorio() {
        List<Entregable> esperados = List.of(new Entregable());
        when(repository.getListEntregable()).thenReturn(esperados);

        List<Entregable> resultado = service.getListEntregable();

        assertEquals(esperados, resultado);
        verify(repository).getListEntregable();
    }

    @Test
    void getEntregableById_devuelveElEntregableEncontrado() {
        Entregable entregable = new Entregable();
        when(repository.getEntregableById(1L))
                .thenReturn(Optional.of(entregable));

        Optional<Entregable> resultado = service.getEntregableById(1L);

        assertTrue(resultado.isPresent());
        assertSame(entregable, resultado.get());
    }

    @Test
    void saveEntregable_guardaElEntregableConUnPlanExistente() {
        PlanEstudio plan = new PlanEstudio();
        plan.setPId(1L);

        Entregable entregable = new Entregable();
        entregable.setPlanEstudio(plan);

        when(planEstudioJpa.findById(1L)).thenReturn(Optional.of(plan));
        when(repository.saveEntregable(entregable)).thenReturn(entregable);

        Entregable resultado = service.saveEntregable(entregable);

        assertSame(entregable, resultado);
        verify(repository).saveEntregable(entregable);
    }

    @Test
    void updateEntregable_actualizaElEntregableExistente() {
        Entregable entregable = new Entregable();
        entregable.setEntregableId(1L);

        when(repository.getEntregableById(1L))
                .thenReturn(Optional.of(entregable));
        when(repository.updateEntregable(entregable))
                .thenReturn(entregable);

        Entregable resultado = service.updateEntregable(entregable);

        assertSame(entregable, resultado);
        verify(repository).updateEntregable(entregable);
    }

    @Test
    void removeById_eliminaElEntregableExistente() {
        Entregable entregable = new Entregable();
        when(repository.getEntregableById(1L))
                .thenReturn(Optional.of(entregable));
        when(repository.removeById(1L)).thenReturn(List.of());

        List<Entregable> resultado = service.removeById(1L);

        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());
        verify(repository).removeById(1L);
    }
}