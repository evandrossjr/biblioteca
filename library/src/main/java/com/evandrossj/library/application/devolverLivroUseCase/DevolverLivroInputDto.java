package com.evandrossj.library.application.devolverLivroUseCase;

public class DevolverLivroInputDto {

    private String emprestimoLivroId;

    public DevolverLivroInputDto() {
    }

    public DevolverLivroInputDto(String emprestimoLivroId) {
        this.emprestimoLivroId = emprestimoLivroId;
    }

    public String getEmprestimoLivroId() {
        return emprestimoLivroId;
    }

    public void setEmprestimoLivroId(String emprestimoLivroId) {
        this.emprestimoLivroId = emprestimoLivroId;
    }

}
