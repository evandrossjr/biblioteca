package com.evandrossj.library.application.listarEmprestimoUseCase;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ListarEmprestimosOutputDTO {

    private String emprestimoLivroId;
    private String livroId;
    private String tituloLivro;
    private String usuarioId;
    private String nomeUsuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataVencimento;
    private LocalDate dataDevolucao;
    private String status;
    private boolean atrasado;
    private long diasAtrasado;
    private BigDecimal valorMulta;
    private Integer quantidadeRenovacoes;


    public ListarEmprestimosOutputDTO(String emprestimoLivroId, String livroId, String tituloLivro, String usuarioId, String nomeUsuario, LocalDate dataEmprestimo, LocalDate dataVencimento, LocalDate dataDevolucao, String status, boolean atrasado, long diasAtrasado, BigDecimal valorMulta, Integer quantidadeRenovacoes) {
        this.emprestimoLivroId = emprestimoLivroId;
        this.livroId = livroId;
        this.tituloLivro = tituloLivro;
        this.usuarioId = usuarioId;
        this.nomeUsuario = nomeUsuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataVencimento = dataVencimento;
        this.dataDevolucao = dataDevolucao;
        this.status = status;
        this.atrasado = atrasado;
        this.diasAtrasado = diasAtrasado;
        this.valorMulta = valorMulta;
        this.quantidadeRenovacoes = quantidadeRenovacoes;
    }

    public String getEmprestimoLivroId() {
        return emprestimoLivroId;
    }

    public String getLivroId() {
        return livroId;
    }

    public String getTituloLivro() {
        return tituloLivro;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public String getStatus() {
        return status;
    }

    public boolean isAtrasado() {
        return atrasado;
    }

    public long getDiasAtrasado() {
        return diasAtrasado;
    }

    public BigDecimal getValorMulta() {
        return valorMulta;
    }

    public Integer getQuantidadeRenovacoes() {
        return quantidadeRenovacoes;
    }
}
