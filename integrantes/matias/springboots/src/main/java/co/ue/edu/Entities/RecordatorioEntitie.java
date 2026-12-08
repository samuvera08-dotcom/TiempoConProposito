package co.ue.edu.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "recordatorio")
public class RecordatorioEntitie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "recordatorio_id")
    private Long recordatorioId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ev_id")
    private EventoEntitie evento;

    @Column(name = "minutos_antes", nullable = false, columnDefinition = "INT UNSIGNED")
    private Long minutosAntes;

    public Long getRecordatorioId() {
        return recordatorioId;
    }

    public Long getEvId() {
        return evento.getEvId();
    }

    public void setEvento(EventoEntitie evento) {
        this.evento = evento;
    }

    public Long getMinutosAntes() {
        return minutosAntes;
    }

    public void setMinutosAntes(Long minutosAntes) {
        this.minutosAntes = minutosAntes;
    }
}
