package co.ue.edu.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import co.ue.edu.entities.PlanEstudio;
import co.ue.edu.interfaces.PlanEstudioI;


@ExtendWith(MockitoExtension.class)
class PlanEstudioServiceTest {

    @Mock
    private PlanEstudioI repository;

    @InjectMocks
    private PlanEstudioService service;

    @Test
    void getListPlanEstudio_devuelveLaListaDelRepositorio() {
        // Preparar
        List<PlanEstudio> planesEsperados = List.of(new PlanEstudio());
        when(repository.getListPlanEstudio()).thenReturn(planesEsperados);

        // Ejecutar
        List<PlanEstudio> resultado = service.getListPlanEstudio();

        // Comprobar
        assertEquals(1, resultado.size());
        assertEquals(planesEsperados, resultado);
        verify(repository).getListPlanEstudio();
    }
    @Test
    void savePlanEstudio_guardaYDevuelveElPlan() {
        // Preparar
        PlanEstudio plan = new PlanEstudio();
        plan.setPId(1L);

        when(repository.savePlanEstudio(plan)).thenReturn(plan);

        // Ejecutar
        PlanEstudio resultado = service.savePlanEstudio(plan);

        // Comprobar
        assertNotNull(resultado);
        assertEquals(1L, resultado.getPId());
        verify(repository).savePlanEstudio(plan);
    }
    
    @Test
    void getPlanEstudioById_devuelveElPlanEncontrado() {
        // Preparar
        PlanEstudio plan = new PlanEstudio();
        plan.setPId(1L);

        when(repository.getPlanEstudioById(1L))
                .thenReturn(Optional.of(plan));

        // Ejecutar
        Optional<PlanEstudio> resultado =
                service.getPlanEstudioById(1L);

        // Comprobar
        assertTrue(resultado.isPresent());
        assertEquals(1L, resultado.get().getPId());
        verify(repository).getPlanEstudioById(1L);
    }

    @Test
    void updatePlanEstudio_actualizaUnPlanExistente() {
        // Preparar
        PlanEstudio plan = new PlanEstudio();
        plan.setPId(1L);
        plan.setPPrioridad("Alta");

        when(repository.getPlanEstudioById(1L))
                .thenReturn(Optional.of(plan));
        when(repository.updatePlanEstudio(plan)).thenReturn(plan);

        // Ejecutar
        PlanEstudio resultado = service.updatePlanEstudio(plan);

        // Comprobar
        assertNotNull(resultado);
        assertEquals("Alta", resultado.getPPrioridad());
        verify(repository).updatePlanEstudio(plan);
    }

    @Test
    void removeById_eliminaElPlanExistente() {
        // Preparar
        PlanEstudio plan = new PlanEstudio();
        plan.setPId(1L);

        when(repository.getPlanEstudioById(1L))
                .thenReturn(Optional.of(plan));
        when(repository.removeById(1L))
                .thenReturn(List.of());

        // Ejecutar
        List<PlanEstudio> resultado = service.removeById(1L);

        // Comprobar
        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());
        verify(repository).removeById(1L);
    }
    
    
}