package com.evandrossj.library.domain.multa;

import com.evandrossj.library.domain.usuario.UsuarioId;

import java.util.List;
import java.util.Optional;

public interface IMultaRepository {

    Optional<Multa> MultaById(MultaId multaId);
    void salvarMulta(Multa multa);
    List<Multa> encontrarMultaPeloIdUsuario(UsuarioId usuarioId);
}
