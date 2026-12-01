package co.ue.edu.presupuesto.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "area_tiempo", uniqueConstraints = @UniqueConstraint(columnNames = {"us_id", "nombre"}))
public class AreaTiempoEntitie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "area_id", nullable = false)
    private Long areaId;

    @Column(name = "us_id", nullable = false)
    private Long usId;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    public Long getAreaId() {
        return areaId;
    }

    @JsonIgnore
    public Long getUsId() {
        return usId;
    }

    public void setUsId(Long usId) {
        this.usId = usId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

