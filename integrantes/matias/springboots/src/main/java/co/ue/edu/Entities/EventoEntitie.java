package co.ue.edu.Entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

// Indicamos que esta clase es una entidad de la base de datos
@Entity

// Relacionamos la clase con la tabla evento
@Table(name = "evento")
public class EventoEntitie {

    // Llave primaria que se genera automaticamente
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ev_id")
    private Long evId;

    // Titulo del evento, es obligatorio
    @Column(name = "ev_titulo", length = 150, nullable = false)
    private String evTitulo;

    // Descripcion del evento, es opcional
    @Column(name = "ev_descripcion", length = 255)
    private String evDescripcion;

    // Hora en la que comienza el evento
    @Column(name = "ev_hora_inicio", nullable = false)
    private LocalTime evHoraInicio;

    // Hora en la que termina el evento
    @Column(name = "ev_hora_fin", nullable = false)
    private LocalTime evHoraFin;

    // Fecha en la que se realizara el evento
    @Column(name = "ev_fecha", nullable = false)
    private LocalDate evFecha;

    // Id del usuario al que pertenece el evento
    // Este atributo corresponde a la llave foranea
    @Column(name = "us_id", nullable = false)
    private Long usId;

    @Column(name = "categoria_id")
    private Long categoriaId;

    @Column(name = "lugar_id")
    private Long lugarId;

    // Constructor vacio
    public EventoEntitie() {
        super();
    }

    // Constructor con parametros para inicializar los atributos
    public EventoEntitie(Long evId, String evTitulo,
            String evDescripcion, LocalTime evHoraInicio,
            LocalTime evHoraFin, LocalDate evFecha,
            Long usId) {

        super();
        this.evId = evId;
        this.evTitulo = evTitulo;
        this.evDescripcion = evDescripcion;
        this.evHoraInicio = evHoraInicio;
        this.evHoraFin = evHoraFin;
        this.evFecha = evFecha;
        this.usId = usId;
    }

    // Getters y setters para obtener y modificar los atributos

    public Long getEvId() {
        return evId;
    }

    public void setEvId(Long evId) {
        this.evId = evId;
    }

    public String getEvTitulo() {
        return evTitulo;
    }

    public void setEvTitulo(String evTitulo) {
        this.evTitulo = evTitulo;
    }

    public String getEvDescripcion() {
        return evDescripcion;
    }

    public void setEvDescripcion(String evDescripcion) {
        this.evDescripcion = evDescripcion;
    }

    public LocalTime getEvHoraInicio() {
        return evHoraInicio;
    }

    public void setEvHoraInicio(LocalTime evHoraInicio) {
        this.evHoraInicio = evHoraInicio;
    }

    public LocalTime getEvHoraFin() {
        return evHoraFin;
    }

    public void setEvHoraFin(LocalTime evHoraFin) {
        this.evHoraFin = evHoraFin;
    }

    public LocalDate getEvFecha() {
        return evFecha;
    }

    public void setEvFecha(LocalDate evFecha) {
        this.evFecha = evFecha;
    }

    public Long getUsId() {
        return usId;
    }

    public Long getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(Long categoriaId) {
        this.categoriaId = categoriaId;
    }

    public Long getLugarId() {
        return lugarId;
    }

    public void setLugarId(Long lugarId) {
        this.lugarId = lugarId;
    }

    public void setUsId(Long usId) {
        this.usId = usId;
    }
}
