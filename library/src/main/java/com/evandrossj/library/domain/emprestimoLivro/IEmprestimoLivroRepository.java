package com.evandrossj.library.domain.emprestimoLivro;

import com.evandrossj.library.domain.usuario.UsuarioId;

import java.util.List;
import java.util.Optional;

public interface IEmprestimoLivroRepository {

    Optional<EmprestimoLivro> encontrarEmprestimoLivroPeloId(EmprestimoLivroId id);
    void salvarEmprestimoLivro(EmprestimoLivro emprestimoLivro);
    void atualizarEmprestimoLivro(EmprestimoLivro emprestimoLivro);
    List<EmprestimoLivro> listarEmprestimosLivrosUsuarioId(UsuarioId usuarioId);
    List<EmprestimoLivro> listarTodosEmprestimosLivros();
}
