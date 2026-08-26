package com.evandrossj.library.application.renovarEmprestimoLivroUseCase;

public class RenovarEmprestimoLivroInputDto {

    private String emprestimoId;

    public RenovarEmprestimoLivroInputDto() {
    }

    public RenovarEmprestimoLivroInputDto(String emprestimoId) {
        this.emprestimoId = emprestimoId;
    }

    public String getEmprestimoId() {
        return emprestimoId;
    }

    public void setEmprestimoId(String emprestimoId) {
        this.emprestimoId = emprestimoId;
    }
}
