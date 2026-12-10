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

import co.ue.edu.entities.ObjetivoPlan;
import co.ue.edu.entities.PlanEstudio;
import co.ue.edu.interfaces.ObjetivoPlanI;
import co.ue.edu.jpa.PlanEstudioJpa;

@ExtendWith(MockitoExtension.class)
class ObjetivoPlanServiceTest {

    @Mock
    private ObjetivoPlanI repository;

    @Mock
    private PlanEstudioJpa planEstudioJpa;

    @InjectMocks
    private ObjetivoPlanService service;

    @Test
    void getListObjetivoPlan_devuelveLaListaDelRepositorio() {
        List<ObjetivoPlan> esperados = List.of(new ObjetivoPlan());
        when(repository.getListObjetivoPlan()).thenReturn(esperados);

        List<ObjetivoPlan> resultado = service.getListObjetivoPlan();

        assertEquals(esperados, resultado);
        verify(repository).getListObjetivoPlan();
    }

    @Test
    void getObjetivoPlanById_devuelveElObjetivoEncontrado() {
        ObjetivoPlan objetivo = new ObjetivoPlan();
        when(repository.getObjetivoPlanById(1L))
                .thenReturn(Optional.of(objetivo));

        Optional<ObjetivoPlan> resultado = service.getObjetivoPlanById(1L);

        assertTrue(resultado.isPresent());
        assertSame(objetivo, resultado.get());
    }

    @Test
    void saveObjetivoPlan_guardaElObjetivoConUnPlanExistente() {
        PlanEstudio plan = new PlanEstudio();
        plan.setPId(1L);

        ObjetivoPlan objetivoPlan = new ObjetivoPlan();
        objetivoPlan.setPlanEstudio(plan);

        when(planEstudioJpa.findById(1L)).thenReturn(Optional.of(plan));
        when(repository.saveObjetivoPlan(objetivoPlan)).thenReturn(objetivoPlan);

        ObjetivoPlan resultado = service.saveObjetivoPlan(objetivoPlan);

        assertSame(objetivoPlan, resultado);
        verify(repository).saveObjetivoPlan(objetivoPlan);
    }

    @Test
    void updateObjetivoPlan_actualizaElObjetivoExistente() {
        ObjetivoPlan objetivo = new ObjetivoPlan();
        objetivo.setObjetivoId(1L);

        when(repository.getObjetivoPlanById(1L))
                .thenReturn(Optional.of(objetivo));
        when(repository.updateObjetivoPlan(objetivo)).thenReturn(objetivo);

        ObjetivoPlan resultado = service.updateObjetivoPlan(objetivo);

        assertSame(objetivo, resultado);
        verify(repository).updateObjetivoPlan(objetivo);
    }

    @Test
    void removeById_eliminaElObjetivoExistente() {
        ObjetivoPlan objetivo = new ObjetivoPlan();

        when(repository.getObjetivoPlanById(1L))
                .thenReturn(Optional.of(objetivo));
        when(repository.removeById(1L)).thenReturn(List.of());

        List<ObjetivoPlan> resultado = service.removeById(1L);

        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());
        verify(repository).removeById(1L);
    }
}
