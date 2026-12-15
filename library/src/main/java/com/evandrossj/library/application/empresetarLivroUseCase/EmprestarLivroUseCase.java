package com.evandrossj.library.application.empresetarLivroUseCase;

import com.evandrossj.library.domain.emprestimoLivro.EmprestimoLivro;
import com.evandrossj.library.domain.emprestimoLivro.EmprestimoLivroId;
import com.evandrossj.library.domain.emprestimoLivro.IEmprestimoLivroRepository;
import com.evandrossj.library.domain.livro.ILivroRepository;
import com.evandrossj.library.domain.livro.Livro;
import com.evandrossj.library.domain.livro.LivroId;
import com.evandrossj.library.domain.usuario.IUsuarioRepository;
import com.evandrossj.library.domain.usuario.Usuario;
import com.evandrossj.library.domain.usuario.UsuarioId;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class EmprestarLivroUseCase {

    private final ILivroRepository livroRepository;
    private final IUsuarioRepository usuarioRepository;
    private final IEmprestimoLivroRepository emprestimoLivroRepository;

    public EmprestarLivroUseCase(ILivroRepository livroRepository,
                                 IUsuarioRepository usuarioRepository,
                                 IEmprestimoLivroRepository emprestimoLivroRepository) {
        this.livroRepository = livroRepository;
        this.usuarioRepository = usuarioRepository;
        this.emprestimoLivroRepository = emprestimoLivroRepository;
    }

    public EmprestarLivroOutputDto executar (EmprestarLivroInputDto input){

        try {
            Livro livro = livroRepository.encontrarLivroPeloId(new LivroId(UUID.fromString(input.getLivroId())))
                    .orElseThrow(()-> new RuntimeException("Livro não encontrado"));

            Usuario usuario = usuarioRepository.encontrarUsuarioPeloId(new UsuarioId(UUID.fromString(input.getUsuarioId())))
                    .orElseThrow(()-> new RuntimeException("Usuário não encontrado"));

            if (!livro.estaDisponivel()){
                throw new RuntimeException("O livro não está disponível");
            }

            if (!usuario.estaAtivo()){
                throw new RuntimeException("Usuário Inativo não pode realizar empréstimos");
            }

            EmprestimoLivro emprestimo = new EmprestimoLivro(
                    EmprestimoLivroId.generate(),
                    livro,
                    usuario
            );

            livro.reduceStock();

            livroRepository.atualizarLivro(livro);
            emprestimoLivroRepository.salvarEmprestimoLivro(emprestimo);

            return new EmprestarLivroOutputDto(
                    emprestimo.getId().toString(),
                    emprestimo.getLivro().getId().toString(),
                    emprestimo.getUsuario().getId().toString(),
                    emprestimo.getDataVencimento()

            );


        } catch (RuntimeException e){
            throw e;
        }

    }


}
