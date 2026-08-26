package com.evandrossj.library.application.empresetarLivroUseCase;

import java.time.LocalDate;

public class EmprestarLivroOutputDto {

    private String emprestimoLivroId;
    private String livroId;
    private String usuarioId;
    private LocalDate dataVencimento;

    public EmprestarLivroOutputDto(String emprestimoLivroId, String livroId, String usuarioId, LocalDate dataVencimento) {
        this.emprestimoLivroId = emprestimoLivroId;
        this.livroId = livroId;
        this.usuarioId = usuarioId;
        this.dataVencimento = dataVencimento;
    }

    public String getEmprestimoLivroId() {
        return emprestimoLivroId;
    }

    public void setEmprestimoLivroId(String emprestimoLivroId) {
        this.emprestimoLivroId = emprestimoLivroId;
    }

    public String getLivroId() {
        return livroId;
    }

    public void setLivroId(String livroId) {
        this.livroId = livroId;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }
}
