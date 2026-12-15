package com.evandrossj.library.domain.emprestimoLivro;

import com.evandrossj.library.domain.livro.Livro;
import com.evandrossj.library.domain.usuario.Usuario;
import jakarta.persistence.*;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class EmprestimoLivro
{

    private EmprestimoLivroId id;
    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataVencimento;
    private LocalDate dataDevolucao;

    @Enumerated(EnumType.STRING)
    private EmprestimoLivroStatus status;
    private Integer quantidadeRenovacoes;
    private static final Integer DIAS_DE_EMPRESTIMO = 14;
    private static final Integer MAXIMO_RENOVACAO = 3;
    private static final BigDecimal MULTA_DIARIA = new BigDecimal("5.00");


    public EmprestimoLivro(EmprestimoLivroId id, Livro livro, Usuario usuario) {
        this(id, livro, usuario, LocalDate.now());
    }

    public EmprestimoLivro(EmprestimoLivroId id, Livro livro, Usuario usuario, LocalDate dataEmprestimo ) {
        this.id = id;
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataVencimento = dataEmprestimo.plusDays(DIAS_DE_EMPRESTIMO);
        this.status = status.ATIVO;
        this.quantidadeRenovacoes = 0;
        validar();
    }

    private void validar(){
        if (livro == null){
            throw new IllegalArgumentException("Livro é obrigatório");
        }
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário é obrigatório");
        }
        if (!livro.estaDisponivel()){
            throw new RuntimeException("Livro indisponível");
        }
        if (!usuario.estaAtivo()) {
            throw new RuntimeException("Usuário inativo");
        }
    }

    public void devolverLivro(){
        if(status.DEVOLVIDO.equals(this.status)){
            throw new RuntimeException("O livro já foi devolvido");
        }
    }

    public boolean estaAtrasado(){
        return LocalDate.now().isAfter(this.dataVencimento) && status.ATIVO.equals(this.status);
    }

    public long obterDiasAtrasado() {
        if (!estaAtrasado()) return 0;
        LocalDate fim = (dataDevolucao != null) ? dataDevolucao : LocalDate.now();
        return ChronoUnit.DAYS.between(dataVencimento, fim);   // não dataEmprestimo
    }

    public void renovar(){
        if (!status.ATIVO.equals(this.status)){
            throw new RuntimeException("Apenas empréstimos ativos podem ser renovados");
        }
        if (this.quantidadeRenovacoes >= MAXIMO_RENOVACAO){
            throw new RuntimeException("Número máximo de renovações alcançado");
        }
        this.dataVencimento = this.dataDevolucao.plusDays(DIAS_DE_EMPRESTIMO);
        this.quantidadeRenovacoes++;
    }

    public void marcarComaAtrasado(){
        if(estaAtrasado()){
            this.status = status.ATRASADO;
        }
    }

    public BigDecimal calcularValorMulta(){
        return MULTA_DIARIA.multiply(BigDecimal.valueOf(obterDiasAtrasado()));
    }
    public EmprestimoLivroId getId() {
        return id;
    }

    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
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

    public EmprestimoLivroStatus getStatus() {
        return status;
    }

    public Integer getQuantidadeRenovacoes() {
        return quantidadeRenovacoes;
    }


}
