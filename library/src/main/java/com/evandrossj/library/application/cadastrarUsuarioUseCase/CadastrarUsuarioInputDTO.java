package com.evandrossj.library.application.cadastrarUsuarioUseCase;

public class CadastrarUsuarioInputDTO {

    private String nome;
    private Boolean ativo;

    public CadastrarUsuarioInputDTO(){
    }

    public CadastrarUsuarioInputDTO(String nome, Boolean ativo) {
        this.nome = nome;
        this.ativo = ativo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }
}
