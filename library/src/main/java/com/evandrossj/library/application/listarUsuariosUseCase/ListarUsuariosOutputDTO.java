package com.evandrossj.library.application.listarUsuariosUseCase;

public class ListarUsuariosOutputDTO {

    private String usuarioId;
    private String nome;
    private Boolean ativo;

    public ListarUsuariosOutputDTO(String usuarioId, String nome, Boolean ativo) {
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
