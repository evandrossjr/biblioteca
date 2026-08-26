package com.evandrossj.library.domain.emprestimoLivro;

import java.util.UUID;

public record EmprestimoLivroId(UUID value) {

    public EmprestimoLivroId {
        if (value == null){
            throw new IllegalArgumentException("O EmprestarLivroId não pode ser nulo");
        }
    }


    public static EmprestimoLivroId generate(){
        return new EmprestimoLivroId(UUID.randomUUID());
    }

}
