package co.ue.edu.agenda;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class RecordatorioEntrada {

    @NotNull
    @Positive
    private Long evId;

    @NotNull
    @PositiveOrZero
    @Max(4294967295L)
    private Long minutosAntes;

    public Long getEvId() {
        return evId;
    }

    public void setEvId(Long evId) {
        this.evId = evId;
    }

    public Long getMinutosAntes() {
        return minutosAntes;
    }

    public void setMinutosAntes(Long minutosAntes) {
        this.minutosAntes = minutosAntes;
    }
}
