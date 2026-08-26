package com.evandrossj.library.domain.livro;

import java.util.List;
import java.util.Optional;

public interface ILivroRepository {

    Optional<Livro> encontrarLivroPeloId(LivroId id);
    void salvarLivro(Livro livro);
    void atualizarLivro(Livro livro);
    List<Livro> listarTodosLivros();

}
