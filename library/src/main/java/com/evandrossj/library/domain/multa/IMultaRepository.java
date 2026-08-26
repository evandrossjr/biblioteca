package com.evandrossj.library.domain.multa;

import com.evandrossj.library.domain.usuario.Usuario;

import java.lang.module.FindException;
import java.util.List;
import java.util.Optional;

public interface IMultaRepository {

    Optional<Multa> MultaById(Multa id);
    void salvar(Multa multa);
    List<Multa> encontrarMultaPeloIdUsuario(Usuario id);
}
