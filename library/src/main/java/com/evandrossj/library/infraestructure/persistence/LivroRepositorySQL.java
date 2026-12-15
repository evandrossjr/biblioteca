package com.evandrossj.library.infraestructure.persistence;

import com.evandrossj.library.domain.livro.ILivroRepository;
import com.evandrossj.library.domain.livro.Livro;
import com.evandrossj.library.domain.livro.LivroId;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ser.impl.UnknownSerializer;

import java.awt.print.Book;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class LivroRepositorySQL implements ILivroRepository {

    private static final Map<String, Livro> database = new ConcurrentHashMap<>();

    @Override
    public Optional<Livro> encontrarLivroPeloId(LivroId id) {
        Livro livro = database.get(id.value().toString());
        return Optional.ofNullable(livro);
    }

    @Override
    public void salvarLivro(Livro livro) {
        database.put(livro.getId().value().toString(), livro);
    }

    @Override
    public void atualizarLivro(Livro livro) {
        database.put(livro.getId().value().toString(), livro);
    }

    @Override
    public List<Livro> listarTodosLivros() {
        return new java.util.ArrayList<>(database.values());
    }
}
