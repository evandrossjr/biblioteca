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

    public static UsuarioId fromString(String valor){
        if (valor == null || valor.isBlank()){
            throw new IllegalArgumentException("O UsuarioId é obrigatório");
        }
        try {
            return new UsuarioId(UUID.fromString(valor.trim()));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("UsuarioId inválido: " + valor);
        }
    }
}


