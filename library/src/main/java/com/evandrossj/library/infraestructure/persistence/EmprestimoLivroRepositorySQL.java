package com.evandrossj.library.infraestructure.persistence;

import com.evandrossj.library.domain.emprestimoLivro.EmprestimoLivro;
import com.evandrossj.library.domain.emprestimoLivro.EmprestimoLivroId;
import com.evandrossj.library.domain.emprestimoLivro.IEmprestimoLivroRepository;
import com.evandrossj.library.domain.usuario.Usuario;
import com.evandrossj.library.domain.usuario.UsuarioId;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
@Repository
public class EmprestimoLivroRepositorySQL implements IEmprestimoLivroRepository{

    private static final Map<String, EmprestimoLivro> database = new ConcurrentHashMap<>();


    @Override
    public List<EmprestimoLivro> listarEmprestimosLivrosUsuarioId(UsuarioId usuarioId) {
        return database.values().stream()
                .filter(emprestimoLivro -> emprestimoLivro.getUsuario().getId().equals(usuarioId))
                .collect(Collectors.toList());
    }

    @Override
    public List<EmprestimoLivro> listarTodosEmprestimosLivros() {
        return new ArrayList<>(database.values());
    }

    @Override
    public void atualizarEmprestimoLivro(EmprestimoLivro emprestimoLivro) {
        database.put(emprestimoLivro.getId().value().toString(), emprestimoLivro);
    }

    @Override
    public void salvarEmprestimoLivro(EmprestimoLivro emprestimoLivro) {
        database.put(emprestimoLivro.getId().value().toString(), emprestimoLivro);
    }

    @Override
    public Optional<EmprestimoLivro> encontrarEmprestimoLivroPeloId(EmprestimoLivroId id) {
        EmprestimoLivro emprestimoLivro = database.get(id.value().toString());
        return Optional.ofNullable(emprestimoLivro);
    }
}



