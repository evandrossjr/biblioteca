package com.evandrossj.library.application.cadastrarLivroUseCase;

public class CadastrarLivroInputDTO {

    private String titulo;
    private String autor;
    private Integer estoqueTotal;
    private Integer estoqueDisponivel;


    public CadastrarLivroInputDTO() {
    }

    public CadastrarLivroInputDTO(String titulo, String autor, Integer estoqueTotal, Integer estoqueDisponivel) {
        this.titulo = titulo;
        this.autor = autor;
        this.estoqueTotal = estoqueTotal;
        this.estoqueDisponivel = estoqueDisponivel;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Integer getEstoqueTotal() {
        return estoqueTotal;
    }

    public void setEstoqueTotal(Integer estoqueTotal) {
        this.estoqueTotal = estoqueTotal;
    }

    public Integer getEstoqueDisponivel() {
        return estoqueDisponivel;
    }

    public void setEstoqueDisponivel(Integer estoqueDisponivel) {
        this.estoqueDisponivel = estoqueDisponivel;
    }
}
