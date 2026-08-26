package com.evandrossj.library.domain.livro;

import com.evandrossj.library.domain.multa.MultaId;

import java.util.UUID;

public record LivroId(UUID value) {

    public LivroId {
        if (value == null){
            throw new IllegalArgumentException("MultaId não pode ser nulo");
        }
    }

    public static LivroId generate(){
        return new LivroId(UUID.randomUUID());
    }
}
