package com.evandrossj.library.application.devolverLivroUseCase;

public class DevolverLivroUseCaseInputDto {

    private String emprestimoLivroId;

    public DevolverLivroUseCaseInputDto() {
    }

    public DevolverLivroUseCaseInputDto(String emprestimoLivroId) {
        this.emprestimoLivroId = emprestimoLivroId;
    }

    public String getEmprestimoLivroId() {
        return emprestimoLivroId;
    }

    public void setEmprestimoLivroId(String emprestimoLivroId) {
        this.emprestimoLivroId = emprestimoLivroId;
    }

}
