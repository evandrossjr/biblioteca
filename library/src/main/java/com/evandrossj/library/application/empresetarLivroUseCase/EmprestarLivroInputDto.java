package com.evandrossj.library.application.empresetarLivroUseCase;

public class EmprestarLivroInputDto {

    private String livroId;
    private String usuarioId;


    public EmprestarLivroInputDto(String usuarioId, String livroId) {
        this.usuarioId = usuarioId;
        this.livroId = livroId;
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
}



