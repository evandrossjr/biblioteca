package com.evandrossj.library.application.listarUsuariosUseCase;

import com.evandrossj.library.domain.usuario.IUsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ListarUsuarioUseCase {

    private final IUsuarioRepository usuarioRepository;

    public ListarUsuarioUseCase(IUsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<ListarUsuariosOutputDTO> executar(){
        return usuarioRepository.listarUsuarios().stream()
                .map(usuario -> new ListarUsuariosOutputDTO(
                        usuario.getId().value().toString(),
                        usuario.getNome(),
                        usuario.getAtivo()))
                .toList();
    }
}
