package com.evandrossj.library.domain.livro;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.ToString;

public class Livro {

    private final LivroId id;
    private String titulo;
    private String autor;
    private Integer estoqueDisponivel;
    private Integer estoqueTotal;


    public Livro(LivroId id, String titulo, String autor, Integer estoqueDisponivel, Integer estoqueTotal) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.estoqueDisponivel = estoqueDisponivel;
        this.estoqueTotal = estoqueTotal;
    }

    public void validar() {
        if (titulo == null || titulo.isBlank()){
            throw new IllegalArgumentException("O título é obrigatório");
        }
        if (autor == null || autor.isBlank()){
            throw new IllegalArgumentException("O autor é obrigatório");
        }
        if (estoqueTotal <= 0){
            throw new IllegalArgumentException("O estoque deve ser positivo");
        }
    }

    public boolean estaDisponivel(){
        return this.estoqueDisponivel > 0;
    }

    public void reduceStock() {
        if (estaDisponivel()){
            throw new RuntimeException("Livro indisponível para empréstimo");
        }
        this.estoqueDisponivel--;
    }

    public void restoreStock() {
        this.estoqueDisponivel++;
    }

    public LivroId getId() {
        return id;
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
