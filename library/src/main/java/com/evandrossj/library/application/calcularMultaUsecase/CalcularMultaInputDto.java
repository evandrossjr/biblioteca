package com.evandrossj.library.application.calcularMultaUsecase;

import java.time.LocalDate;

public class CalcularMultaInputDto {

    private String emprestimoLivroId;

    public CalcularMultaInputDto() {
    }

    public CalcularMultaInputDto(String emprestimoLivroId) {
        this.emprestimoLivroId = emprestimoLivroId;
    }

    public String getEmprestimoLivroId() {
        return emprestimoLivroId;
    }

    public void setEmprestimoLivroId(String emprestimoLivroId) {
        this.emprestimoLivroId = emprestimoLivroId;
    }
}
