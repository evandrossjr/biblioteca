package com.evandrossj.library.domain.usuario;

import java.util.UUID;

public record UsuarioId(UUID value) {

    public UsuarioId {
        if (value == null){
            throw new IllegalArgumentException("O UsuarioId não pode se nulo");
        }
    }

    public static UsuarioId generate() {
        return new UsuarioId(UUID.randomUUID());
    }
}
