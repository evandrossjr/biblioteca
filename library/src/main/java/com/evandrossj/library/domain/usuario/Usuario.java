package com.evandrossj.library.domain.usuario;


import com.evandrossj.library.domain.multa.MultaId;

public class Usuario {

    private UsuarioId id;
    private String nome;
    private Boolean ativo;

    public Usuario(UsuarioId id, String nome, Boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.ativo = ativo;
    }

    public void validar(){
        if (nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome é obrigatório");
        }
    }
    public boolean estaAtivo(){
        return this.ativo;
    }

    public UsuarioId getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Boolean getAtivo() {
        return ativo;
    }
}
