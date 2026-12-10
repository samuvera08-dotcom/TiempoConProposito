package co.ue.edu.presupuesto.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "asignacion_area", uniqueConstraints = @UniqueConstraint(columnNames = {"presupuesto_id", "area_id"}))
public class AsignacionPorAreaEntitie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "asignacion_id", nullable = false)
    private Long asignacionId;

    @Column(name = "presupuesto_id", nullable = false)
    private Long presupuestoId;

    @Column(name = "area_id", nullable = false)
    private Long areaId;

    @Column(name = "minutos_previstos", nullable = false, columnDefinition = "INT UNSIGNED")
    private Integer minutosPrevistos;

    public Long getAsignacionId() {
        return asignacionId;
    }

    public Long getPresupuestoId() {
        return presupuestoId;
    }

    public void setPresupuestoId(Long presupuestoId) {
        this.presupuestoId = presupuestoId;
    }

    public Long getAreaId() {
        return areaId;
    }

    public void setAreaId(Long areaId) {
        this.areaId = areaId;
    }

    public Integer getMinutosPrevistos() {
        return minutosPrevistos;
    }

    public void setMinutosPrevistos(Integer minutosPrevistos) {
        this.minutosPrevistos = minutosPrevistos;
    }
}
