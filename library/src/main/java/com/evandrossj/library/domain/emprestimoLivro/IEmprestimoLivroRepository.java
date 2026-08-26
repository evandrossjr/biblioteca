package com.evandrossj.library.domain.emprestimoLivro;

import java.util.List;
import java.util.Optional;

public interface IEmprestimoLivroRepository {

    Optional<EmprestimoLivro> encontrarEmprestimoLivroPeloId(EmprestimoLivroId id);
    void salvarEmprestimoLivro(EmprestimoLivro emprestimoLivro);
    void atualizarEmprestimoLivro(EmprestimoLivro emprestimoLivro);
    List<EmprestimoLivro> listarEmprestimosLivros();
}
