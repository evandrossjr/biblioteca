package com.evandrossj.library.application.cadastrarLivroUseCase;


import com.evandrossj.library.domain.livro.ILivroRepository;
import com.evandrossj.library.domain.livro.Livro;
import com.evandrossj.library.domain.livro.LivroId;
import org.springframework.stereotype.Service;

@Service
public class CadastrarLivroUseCase {

    private final ILivroRepository livroRepository;


    public CadastrarLivroUseCase(ILivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public CadastrarLivroOutputDTO executar(CadastrarLivroInputDTO input){
        Livro livro = new Livro(
                LivroId.generate(),
                input.getTitulo(),
                input.getAutor(),
                input.getEstoqueDisponivel(),
                input.getEstoqueTotal()
        );

        livroRepository.salvarLivro(livro);

        return new CadastrarLivroOutputDTO(
                livro.getId().value().toString(),
                livro.getTitulo(),
                livro.getAutor(),
                livro.getEstoqueDisponivel(),
                livro.getEstoqueTotal()
        );
    }
}
