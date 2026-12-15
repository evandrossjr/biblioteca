package com.evandrossj.library.infraestructure.persistence;

import com.evandrossj.library.domain.multa.IMultaRepository;
import com.evandrossj.library.domain.multa.Multa;
import com.evandrossj.library.domain.multa.MultaId;
import com.evandrossj.library.domain.usuario.UsuarioId;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class MultaRepositorySQL implements IMultaRepository {


    private static final Map<String, Multa> database = new ConcurrentHashMap<>();


    @Override
    public List<Multa> encontrarMultaPeloIdUsuario(UsuarioId usuarioId) {
        return database.values().stream()
                .filter(multa -> multa.getEmprestimo().getUsuario().getId().equals(usuarioId))
                .collect(Collectors.toList());
    }

    @Override
    public void salvarMulta(Multa multa) {
        database.put(multa.getId().value().toString(), multa);
    }

    @Override
    public Optional<Multa> MultaById(MultaId id) {
        Multa multa = database.get(id.value().toString());
        return Optional.ofNullable(multa);
    }
}
