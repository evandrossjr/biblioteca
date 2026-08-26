package com.evandrossj.library.domain.usuario;


import lombok.Getter;
import lombok.ToString;


public class Usuario {

    private Long id;
    private String nome;
    private Boolean ativo;

    public Usuario(Long id, String nome, Boolean ativo) {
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

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Boolean getAtivo() {
        return ativo;
    }
}
