package com.evandrossj.library.application.devolverLivroUseCase;

import java.time.LocalDate;

public class DevolverLivroUseCaseOutputDto {

    private String EmprestimolivroId;
    private LocalDate dataDevolucao;
    private String status;
    private String menssagemMulta;

    public DevolverLivroUseCaseOutputDto(String emprestimolivroId, LocalDate dataDevolucao, String status, String menssagemMulta) {
        EmprestimolivroId = emprestimolivroId;
        this.dataDevolucao = dataDevolucao;
        this.status = status;
        this.menssagemMulta = menssagemMulta;
    }

    public String getEmprestimolivroId() {
        return EmprestimolivroId;
    }

    public void setEmprestimolivroId(String emprestimolivroId) {
        EmprestimolivroId = emprestimolivroId;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMenssagemMulta() {
        return menssagemMulta;
    }

    public void setMenssagemMulta(String menssagemMulta) {
        this.menssagemMulta = menssagemMulta;
    }
}
