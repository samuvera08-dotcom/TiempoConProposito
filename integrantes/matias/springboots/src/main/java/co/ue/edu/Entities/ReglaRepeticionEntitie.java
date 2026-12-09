package co.ue.edu.Entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "regla_repeticion")
public class ReglaRepeticionEntitie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "regla_id")
    private Long reglaId;

    @OneToOne(optional = false)
    @JoinColumn(name = "ev_id", nullable = false, unique = true)
    private EventoEntitie evento;

    @Column(name = "frecuencia", length = 12, nullable = false)
    private String frecuencia;

    @Column(name = "intervalo", nullable = false, columnDefinition = "INT UNSIGNED")
    private Long intervalo;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    public Long getReglaId() {
        return reglaId;
    }

    public Long getEvId() {
        return evento.getEvId();
    }

    public void setEvento(EventoEntitie evento) {
        this.evento = evento;
    }

    public String getFrecuencia() {
        return frecuencia;
    }

    public void setFrecuencia(String frecuencia) {
        this.frecuencia = frecuencia;
    }

    public Long getIntervalo() {
        return intervalo;
    }

    public void setIntervalo(Long intervalo) {
        this.intervalo = intervalo;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }
}
