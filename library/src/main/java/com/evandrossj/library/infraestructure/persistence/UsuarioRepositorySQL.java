package com.evandrossj.library.infraestructure.persistence;

import com.evandrossj.library.domain.usuario.IUsuarioRepository;
import com.evandrossj.library.domain.usuario.Usuario;
import com.evandrossj.library.domain.usuario.UsuarioId;
import org.springframework.stereotype.Repository;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UsuarioRepositorySQL implements IUsuarioRepository {

    private static final Map<String, Usuario> database = new ConcurrentHashMap<>();

    @Override
    public Optional<Usuario> encontrarUsuarioPeloId(UsuarioId id) {
        Usuario usuario = database.get(id.value().toString());
        return Optional.ofNullable(usuario);
    }

    @Override
    public void salvarUsuario(Usuario usuario) {
        database.put(usuario.getId().value().toString(), usuario);
    }

    @Override
    public List<Usuario> listarUsuarios() {
        return new java.util.ArrayList<>(database.values());
    }
}
