package com.evandrossj.library.domain.usuario;

import java.util.List;
import java.util.Optional;

public interface IUsuarioRepository {

    Optional<Usuario> encontrarUsuarioPeloId(UsuarioId id);
    void salvarUsuario(Usuario usuario);
    List<Usuario> listarUsuarios();

}


