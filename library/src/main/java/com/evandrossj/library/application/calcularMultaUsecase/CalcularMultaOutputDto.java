package com.evandrossj.library.application.calcularMultaUsecase;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CalcularMultaOutputDto {

    private String multaId;
    private BigDecimal valor;
    private String status;


    public CalcularMultaOutputDto(String multaId, BigDecimal valor, String status) {
        this.multaId = multaId;
        this.valor = valor;
        this.status = status;
    }

    public String getMultaId() {
        return multaId;
    }

    public void setMultaId(String multaId) {
        this.multaId = multaId;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
