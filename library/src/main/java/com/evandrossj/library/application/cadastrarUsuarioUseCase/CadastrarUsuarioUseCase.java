package com.evandrossj.library.application.cadastrarUsuarioUseCase;

import com.evandrossj.library.domain.usuario.IUsuarioRepository;
import com.evandrossj.library.domain.usuario.Usuario;
import com.evandrossj.library.domain.usuario.UsuarioId;
import org.springframework.stereotype.Service;

@Service
public class CadastrarUsuarioUseCase {

    private final IUsuarioRepository usuarioRepository;

    public CadastrarUsuarioUseCase(IUsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public CadastrarUsuarioOutputDTO executar(CadastrarUsuarioInputDTO input){

        Boolean ativo = input.getAtivo() == null ? Boolean.TRUE : input.getAtivo();

        Usuario usuario = new Usuario(
                UsuarioId.generate(),
                input.getNome(),
                ativo);

        usuarioRepository.salvarUsuario(usuario);

        return new CadastrarUsuarioOutputDTO(
                usuario.getId().value().toString(),
                usuario.getNome(),
                usuario.getAtivo()
        );
    }


}
