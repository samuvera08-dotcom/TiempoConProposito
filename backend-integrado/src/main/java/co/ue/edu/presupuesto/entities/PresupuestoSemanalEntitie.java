package co.ue.edu.presupuesto.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.LocalDate;

@Entity
@Table(name = "presupuesto_semanal", uniqueConstraints = @UniqueConstraint(columnNames = {"us_id", "semana_inicio"}))
public class PresupuestoSemanalEntitie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "presupuesto_id", nullable = false)
    private Long presupuestoId;

    @Column(name = "us_id", nullable = false)
    private Long usId;

    @Column(name = "semana_inicio", nullable = false)
    private LocalDate semanaInicio;

    @Column(name = "minutos_disponibles", nullable = false, columnDefinition = "INT UNSIGNED")
    private Integer minutosDisponibles;

    public Long getPresupuestoId() {
        return presupuestoId;
    }

    @JsonIgnore
    public Long getUsId() {
        return usId;
    }

    public void setUsId(Long usId) {
        this.usId = usId;
    }

    public LocalDate getSemanaInicio() {
        return semanaInicio;
    }

    public void setSemanaInicio(LocalDate semanaInicio) {
        this.semanaInicio = semanaInicio;
    }

    public Integer getMinutosDisponibles() {
        return minutosDisponibles;
    }

    public void setMinutosDisponibles(Integer minutosDisponibles) {
        this.minutosDisponibles = minutosDisponibles;
    }
}

