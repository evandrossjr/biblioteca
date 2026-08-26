package com.evandrossj.library.domain.multa;

import java.util.UUID;

public record MultaId (UUID value){

    public MultaId {
        if (value == null){
            throw new IllegalArgumentException("MultaId não pode ser nulo");
        }
    }

    public static MultaId generate(){
        return new MultaId(UUID.randomUUID());
    }
}
