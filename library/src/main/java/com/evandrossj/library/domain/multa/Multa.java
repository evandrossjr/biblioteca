package com.evandrossj.library.domain.multa;

import com.evandrossj.library.domain.emprestimoLivro.EmprestimoLivro;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public class Multa {

    private final MultaId id;
    private EmprestimoLivro emprestimo;
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    private MultaStatus status;
    private LocalDateTime emitidoEm;
    private LocalDateTime pagoEm;


    public Multa(MultaId id, EmprestimoLivro emprestimo, BigDecimal valor) {
        this.id = id;
        this.emprestimo = emprestimo;
        this.valor = valor;
        this.status = status.PENDENTE;
        this.emitidoEm = LocalDateTime.now();
    }

    private void validate(){
        if (emprestimo == null){
            throw new IllegalArgumentException("Empréstimo é obrigatórtio");
        }
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Valor deve ser positivo");
        }
    }

    public void pagar(){
        if (status.PAGO.equals(this.status)){
            throw new RuntimeException("A multa já foi paga");
        }
        this.status = status.PAGO;
        this.pagoEm = LocalDateTime.now();
    }

    public boolean estaPago(){
        return status.PAGO.equals(this.status);
    }

    public MultaId getId() {
        return id;
    }

    public EmprestimoLivro getEmprestimo() {
        return emprestimo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public MultaStatus getStatus() {
        return status;
    }

    public LocalDateTime getEmitidoEm() {
        return emitidoEm;
    }

    public LocalDateTime getPagoEm() {
        return pagoEm;
    }
}
