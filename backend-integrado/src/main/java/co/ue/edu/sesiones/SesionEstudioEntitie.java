package co.ue.edu.sesiones;

import jakarta.persistence.*;

@Entity                           // Esta clase representa una tabla
@Table(name = "sesion_estudio")   // Nombre real de la tabla en MySQL
public class SesionEstudioEntitie {

    @Id                                                  // P
    @GeneratedValue(strategy = GenerationType.IDENTITY)  
    @Column(name = "ses_id")
    private Long sesId;

    @Column(name = "ses_tema", nullable = false, length = 150)
    private String sesTema;

    @Column(name = "ses_estado", nullable = false, length = 30)
    private String sesEstado;

    @Column(name = "p_id", nullable = false)    // FK al plan de estudio
    private Long pId;

    @Column(name = "ev_id", nullable = false)   // FK al evento
    private Long evId;

    public SesionEstudioEntitie() {}            // JPA necesita un constructor vacio

    public Long getSesId() { return sesId; }
    public void setSesId(Long sesId) { this.sesId = sesId; }

    public String getSesTema() { return sesTema; }
    public void setSesTema(String sesTema) { this.sesTema = sesTema; }

    public String getSesEstado() { return sesEstado; }
    public void setSesEstado(String sesEstado) { this.sesEstado = sesEstado; }

    public Long getpId() { return pId; }
    public void setpId(Long pId) { this.pId = pId; }

    public Long getEvId() { return evId; }
    public void setEvId(Long evId) { this.evId = evId; }
}
