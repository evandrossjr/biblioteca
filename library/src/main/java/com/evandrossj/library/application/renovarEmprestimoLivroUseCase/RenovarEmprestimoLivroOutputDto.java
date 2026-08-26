package com.evandrossj.library.application.renovarEmprestimoLivroUseCase;

import java.time.LocalDate;

public class RenovarEmprestimoLivroOutputDto {

    private String emprestimoId;
    private LocalDate novaDataVencimento;
    private Integer quantidadeRenovacoes;

    public RenovarEmprestimoLivroOutputDto(String emprestimoId, LocalDate novaDataVencimento, Integer quantidadeRenovacoes) {
        this.emprestimoId = emprestimoId;
        this.novaDataVencimento = novaDataVencimento;
        this.quantidadeRenovacoes = quantidadeRenovacoes;
    }

    public String getEmprestimoId() {
        return emprestimoId;
    }

    public void setEmprestimoId(String emprestimoId) {
        this.emprestimoId = emprestimoId;
    }

    public LocalDate getNovaDataVencimento() {
        return novaDataVencimento;
    }

    public void setNovaDataVencimento(LocalDate novaDataVencimento) {
        this.novaDataVencimento = novaDataVencimento;
    }

    public Integer getQuantidadeRenovacoes() {
        return quantidadeRenovacoes;
    }

    public void setQuantidadeRenovacoes(Integer quantidadeRenovacoes) {
        this.quantidadeRenovacoes = quantidadeRenovacoes;
    }
}


