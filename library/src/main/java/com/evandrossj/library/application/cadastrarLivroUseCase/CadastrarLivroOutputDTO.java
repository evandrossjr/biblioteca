package com.evandrossj.library.application.cadastrarLivroUseCase;

public class CadastrarLivroOutputDTO {

    private String livroId;
    private String titulo;
    private String autor;
    private Integer estoqueDisponivel;
    private Integer estoqueTotal;


    public CadastrarLivroOutputDTO(String livroId, String titulo, String autor, Integer estoqueDisponivel, Integer estoqueTotal) {
        this.livroId = livroId;
        this.titulo = titulo;
        this.autor = autor;
        this.estoqueDisponivel = estoqueDisponivel;
        this.estoqueTotal = estoqueTotal;
    }


    public String getLivroId() {
        return livroId;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public Integer getEstoqueDisponivel() {
        return estoqueDisponivel;
    }

    public Integer getEstoqueTotal() {
        return estoqueTotal;
    }
}
