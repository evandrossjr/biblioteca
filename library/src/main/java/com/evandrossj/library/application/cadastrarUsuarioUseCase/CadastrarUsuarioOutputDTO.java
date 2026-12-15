package com.evandrossj.library.application.cadastrarUsuarioUseCase;

public class CadastrarUsuarioOutputDTO {

    private String usuarioId;
    private String nome;
    private Boolean ativo;

    public CadastrarUsuarioOutputDTO(String usuarioId, String nome, Boolean ativo) {
        this.usuarioId = usuarioId;
        this.nome = nome;
        this.ativo = ativo;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public String getNome() {
        return nome;
    }

    public Boolean getAtivo() {
        return ativo;
    }
}
